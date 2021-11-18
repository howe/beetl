package org.beetl.core.util;

import org.beetl.core.annotation.ThreadSafety;

import java.util.LinkedList;

/**
 * 临时缓存池
 *
 * @author z8g
 * @since 2021-11-13
 *
 * <pre>{@code
 *      byte[] buf = TmpBufPool.obtain(readSize); // 获取缓存，用完需要放回到缓存池
 *      try {
 *          use(buf);
 *      } finally {
 *          TmpBufPool.recycle(buf); // 放回到缓存池
 *      }
 * }</pre>
 */
@ThreadSafety
public class TmpBufPool {

    /** Log TAG */
    private static final String TAG = "TmpBufPool";

    /** KiB */
    public static final int K = 1024;

    /** 临时 byte[] 的最大长度(相对值，2K(113ms)，4K(90ms), 8K(72ms), 16K(60ms)，32K(57ms)，64K(退化到70ms以上) */
    public static final int TMP_BYTES_MAX_LENGTH = 16 * K;
    /** 临时 byte[] 缓存池的最大容量：可以考虑动态设置 */
    private static final int TMP_BYTES_POOL_CAPACITY = 16;
    /** 临时 byte[] 缓存池，元素按照byte[]的长度从小到大排列（并发场景下，才会增加内部元素的数组长度） */
    private static final LinkedList<byte[]> TMP_BYTES_POOL = new LinkedList<>();

    /** 临时 char[] 的最大长度 */
    public static final int TMP_CHARS_MAX_LENGTH = 8 * K;
    /** 临时 char[] 缓存池的最大容量：可以考虑动态设置 */
    private static final int TMP_CHARS_POOL_CAPACITY = 8;
    /** 临时 char[] 缓存池，元素按照char[]的长度从小到大排列（并发场景下，才会增加内部元素的数组长度） */
    private static final LinkedList<char[]> TMP_CHARS_POOL = new LinkedList<>();

    /** 是否已初始化 */
    private static volatile boolean sInitialized = false;

    /*
     * 静态方法被调用时，触发类的初始化，进而触发 init() 方法的调用
     */
    static {
        init();
    }

    /**
     * 不可实例化
     */
    private TmpBufPool() {
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("chars=[");
        String sep = "";
        for (char[] item : TMP_CHARS_POOL) {
            sb.append(sep).append(item.length);
            sep = ",";
        }
        sb.append("]bytes=[");
        sep = "";
        for (byte[] item : TMP_BYTES_POOL) {
            sb.append(sep).append(item.length);
            sep = ",";
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * 初始化缓冲池
     */
    public static void init() {
        if (sInitialized) { // 确保大部分场景的性能
            return;
        }
        synchronized (TmpBufPool.class) {
            // 初始化 byte[] 池
            TMP_BYTES_POOL.clear();
            for (int i = 1, size = TMP_BYTES_MAX_LENGTH / TMP_BYTES_POOL_CAPACITY; i <= TMP_BYTES_POOL_CAPACITY; i++) {
                TMP_BYTES_POOL.add(new byte[size * i]);
            }

            // 初始化 char[] 池
            TMP_CHARS_POOL.clear();
            for (int i = 1, size = TMP_CHARS_MAX_LENGTH / TMP_CHARS_POOL_CAPACITY; i <= TMP_CHARS_POOL_CAPACITY; i++) {
                TMP_CHARS_POOL.add(new char[size * i]);
            }

            sInitialized = true; // 初始化完成标记
        }
    }

    /**
     * 释放缓存池中元素
     */
    public static void release() {
        if (!sInitialized) { // 未初始化，则退出
            return;
        }
        synchronized (TmpBufPool.class) {
            // 清理缓存池
            TMP_BYTES_POOL.clear();
            TMP_CHARS_POOL.clear();

            sInitialized = false; // 重置初始化标记
        }
    }

    /**
     * 获取第一个(最小的)字节数组
     *
     * @return 非空字节数组
     */
    public static byte[] obtainBytes() {
        return obtainBytes(K);
    }

    /**
     * 获取临时字节数组
     *
     * @param len 需要申请的长度
     * @return 返回的数组可能大于需要申请的长度，使用时，需要明确指定下标范围
     * @see #recycle(byte[]) 用完后需要调用recycle方法放回缓存池
     * @see #TMP_BYTES_MAX_LENGTH 返回的临时数组长度不会超过此长度
     */
    public static byte[] obtainBytes(int len) {
        if (len <= 0) {
            return new byte[0];
        }
        byte[] buf = null;
        synchronized (TMP_BYTES_POOL) {
            LinkedList<byte[]> list = TMP_BYTES_POOL;

            int index = -1;
            for (int i = 0; i < TMP_BYTES_POOL.size(); i++) {
                if (list.get(i).length >= len) {
                    index = i;
                    break;
                }
            }
            if (index >= 0) {
                buf = list.remove(index);
            }
        }

        if (buf == null || buf.length < len) {
            buf = new byte[len];
        }
        return buf;
    }

    /**
     * 回收字节数组
     *
     * @param temp 待回收的字节数组
     * @see #TMP_BYTES_MAX_LENGTH 如果长度超过此长度，则不会回收
     */
    public static void recycle(byte[] temp) {
        if (temp == null || temp.length > TMP_BYTES_MAX_LENGTH) {
            return;
        }
        int len = temp.length;

        synchronized (TMP_BYTES_POOL) {
            LinkedList<byte[]> list = TMP_BYTES_POOL;
            if (list.isEmpty()) {
                list.add(temp);
                return;
            }

            int index = -1;
            for (int i = list.size() - 1; i >= 0; i--) {
                byte[] item = list.get(i);
                if (item == temp) { // 不重复回收
                    return;
                }
                if (item.length < len) {
                    index = i;
                    break;
                }
            }
            if (index >= 0) {
                list.add(index + 1, temp);
            } else {
                list.addFirst(temp);
            }
            if (list.size() > TMP_BYTES_POOL_CAPACITY) {
                list.removeFirst();
            }
        }
    }

    /**
     * 获取第一个(最小的)字符数组
     *
     * @return 非空字符数组
     */
    public static char[] obtainChars() {
        return obtainChars(K);
    }

    /**
     * 获取临时字符数组
     *
     * @param len 需要申请的长度
     * @return 返回的数组可能大于需要申请的长度，使用时，需要明确指定下标范围
     * @see #recycle(char[]) 用完后需要调用recycle方法放回缓存池
     * @see #TMP_BYTES_MAX_LENGTH 返回的临时数组长度不会超过此长度
     */
    public static char[] obtainChars(int len) {
        if (len <= 0) {
            return new char[0];
        }
        char[] buf = null;
        synchronized (TMP_CHARS_POOL) {
            LinkedList<char[]> list = TMP_CHARS_POOL;

            int index = -1;
            for (int i = 0; i < TMP_CHARS_POOL.size(); i++) {
                if (list.get(i).length >= len) {
                    index = i;
                    break;
                }
            }
            if (index >= 0) {
                buf = list.remove(index);
            }
        }

        if (buf == null || buf.length < len) {
            buf = new char[len];
        }
        return buf;
    }

    /**
     * 回收字符数组
     *
     * @param temp 待回收的字节数组
     * @see #TMP_CHARS_MAX_LENGTH 如果长度超过此长度，则不会回收
     */
    public static void recycle(char[] temp) {
        if (temp == null || temp.length > TMP_CHARS_MAX_LENGTH) {
            return;
        }
        int len = temp.length;

        synchronized (TMP_CHARS_POOL) {
            LinkedList<char[]> list = TMP_CHARS_POOL;
            if (list.isEmpty()) {
                list.add(temp);
                return;
            }

            int index = -1;
            for (int i = list.size() - 1; i >= 0; i--) {
                char[] item = list.get(i);
                if (item == temp) { // 不重复回收
                    return;
                }
                if (item.length < len) {
                    index = i;
                    break;
                }
            }
            if (index >= 0) {
                list.add(index + 1, temp);
            } else {
                list.addFirst(temp);
            }
            if (list.size() > TMP_CHARS_POOL_CAPACITY) {
                list.removeFirst();
            }
        }
    }
}
