package org.beetl.core;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * 按指定Key，生成锁，如果锁不再引用，由系统GC自动回收，也可手动回收(调用clear方法)不再使用的锁
 *
 * @param <Key>
 * @author butnet
 */
public class KeyLock<Key> {
    private final WeakHashMap<Key, WeakReference<ReentrantLock>> keys = new WeakHashMap<Key, WeakReference<ReentrantLock>>();
    private final ReentrantReadWriteLock readWriteLock = new ReentrantReadWriteLock();
    private final ReentrantReadWriteLock.ReadLock readLock = readWriteLock.readLock();
    private final ReentrantReadWriteLock.WriteLock writeLock = readWriteLock.writeLock();

    /**
     * 获取指定Key的锁对象，如果不存在，创建一个
     *
     * @param key
     * @return
     */
    public ReentrantLock lockFor(Key key) {
        readLock.lock();
        try {
            WeakReference<ReentrantLock> reference = keys.get(key);
            if (reference != null) {
                ReentrantLock lock = reference.get();
                if (lock != null) {
                    return lock;
                }
            }
        } finally {
            readLock.unlock();
        }

        return createLock(key);
    }

    /**
     * 判断锁是否存在
     *
     * @param key
     * @return
     */
    public boolean hasLock(Key key) {
        readLock.lock();
        try {
            WeakReference<ReentrantLock> reference = keys.get(key);
            if (reference == null) {
                return false;
            }
            return reference.get() != null;
        } finally {
            readLock.unlock();
        }
    }

    /**
     * 手动清理
     *
     * @param key
     * @return 清理成功返回true, 失败返回false, 如果key对应的锁存在引用，则返回false
     */
    public boolean remove(Key key) {
        writeLock.lock();
        try {
            WeakReference<ReentrantLock> reference = keys.get(key);
            if (reference == null) {
                return false;
            }
            if (reference.get() == null || reference.isEnqueued()) {
                keys.remove(key);
                return true;
            }
        } finally {
            writeLock.unlock();
        }
        return false;
    }

    /**
     * 清理所有未使用的锁
     */
    public void clearAll() {
        writeLock.lock();
        try {
            for (Iterator<Map.Entry<Key, WeakReference<ReentrantLock>>> it = keys.entrySet().iterator(); it.hasNext(); ) {
                Map.Entry<Key, WeakReference<ReentrantLock>> entry = it.next();
                WeakReference<ReentrantLock> reference = entry.getValue();
                if (reference == null) {
                    continue;
                }
                if (reference.get() == null || reference.isEnqueued()) {
                    it.remove();
                }
            }
        } finally {
            writeLock.unlock();
        }
    }

    private ReentrantLock createLock(Key key) {
        writeLock.lock();
        try {
            WeakReference<ReentrantLock> reference = keys.get(key);
            if (reference != null) {
                ReentrantLock lock = reference.get();
                if (lock != null) {
                    return lock;
                }
            }

            ReentrantLock lock = new ReentrantLock();
            reference = new WeakReference<ReentrantLock>(lock);
            keys.put(key, reference);
            return lock;
        } finally {
            writeLock.unlock();
        }
    }

}
