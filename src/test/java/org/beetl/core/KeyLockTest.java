package org.beetl.core;

import junit.framework.TestCase;

import java.util.concurrent.locks.ReentrantLock;

public class KeyLockTest extends TestCase {

    public void testLockFor() {
        final KeyLock<Integer> keyLock = new KeyLock<Integer>();
        for (int key = 0; key < 10; key++) {
            final int threadKey = key;
            final int[] value = new int[]{
                    0
            };
            final int count = 10;
            final Thread[] threads = new Thread[count];
            for (int i = 0; i < count; i++) {
                threads[i] = new Thread() {
                    @Override
                    public void run() {
                        ReentrantLock lock = keyLock.lockFor(threadKey);
                        for (int j = 0; j < count; j++) {
                            lock.lock();
                            try {
                                value[0]++;
                            } finally {
                                lock.unlock();
                            }
                        }
                    }
                };
                threads[i].start();
            }

            new Thread() {
                @Override
                public void run() {
                    for (Thread thread : threads) {
                        try {
                            thread.join();
                        } catch (Exception e) {
                        }
                    }
                    System.out.println(value[0]);
                    assert value[0] == count * count;
                }
            }.start();
        }

        try {
            Thread.sleep(10000L);
        } catch (Exception e) {
        }
    }

    public void testClear() {
        final KeyLock<Integer> keyLock = new KeyLock<Integer>();
        ReentrantLock lock = keyLock.lockFor(1);
        ReentrantLock lock2 = keyLock.lockFor(2);
        lock2.lock();
        try {
            System.out.println(lock2);
            System.out.println(keyLock.hasLock(2));
        } finally {
            lock2.unlock();
        }
        lock2 = null;

        try {
            Thread.sleep(5000L);
            System.gc();
            Thread.sleep(10000L);
        } catch (Exception e) {
        }
        System.out.println(keyLock.hasLock(2));
        assert keyLock.hasLock(2) == false;

        assert keyLock.hasLock(1) == true;
        lock = null;

        assert keyLock.remove(1) == true;
        assert keyLock.hasLock(1) == false;
    }
}