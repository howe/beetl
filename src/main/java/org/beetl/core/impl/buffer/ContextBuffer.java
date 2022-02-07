package org.beetl.core.impl.buffer;

import org.beetl.core.runtime.IContextBuffer;

/**
 * 一个缓存的字节和字符数组，用于减少beetl渲染各个过程中渲染字符数组
 *
 * @author xiandafu
 */
final class ContextBuffer implements IContextBuffer {

    /** 空字符数组 */
    private static final char[] EMPTY_CHAR_ARRAY = new char[0];
    /** 空字节数组 */
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    /** 扩容倍数 */
    private static final float RESIZE_FACTOR = 1.2F;
    /** 初始容量 */
    private static final int DEFAULT_CAPACITY = 256;

    /** 每个buffer的最大长度 */
    private final int mCapacity;
    /** 是否是个临时buffer，如果是，不能保存在ContextLocalBuffers */
    private final boolean mInner;

    /** 字符数组缓存 */
    private char[] mCharBuffer = new char[DEFAULT_CAPACITY];
    /** 字节数组缓存 */
    private byte[] mByteBuffer = new byte[DEFAULT_CAPACITY];

    /**
     * 构造方法
     *
     * @param capacity 最大容量
     * @param inner    是否为临时 buffer
     */
    public ContextBuffer(int capacity, boolean inner) {
        if (capacity < DEFAULT_CAPACITY) {
            // TODO: DEBUG 环境才抛出异常，非DEBUG环境，设置为默认值
            throw new IllegalArgumentException("buffer期望设置需要大于 " + DEFAULT_CAPACITY);
        }
        mCapacity = capacity;
        mInner = inner;
    }

    @Override
    public char[] getCharBuffer() {
        return mCharBuffer;
    }

    @Override
    public byte[] getByteBuffer() {
        return this.mByteBuffer;
    }

    @Override
    public char[] getCharBuffer(int expected) {
        if (mCharBuffer.length >= expected) {
            return mCharBuffer;
        } else if (expected < mCapacity) {
            mCharBuffer = new char[(int) (expected * RESIZE_FACTOR)]; // 预先设置多一点
            return mCharBuffer;
        }
        return EMPTY_CHAR_ARRAY;
    }

    @Override
    public byte[] getByteBuffer(int expected) {
        if (mByteBuffer.length >= expected) {
            return mByteBuffer;
        } else if (expected < mCapacity) {
            mByteBuffer = new byte[(int) (expected * RESIZE_FACTOR)]; // 预先设置多一点
            return mByteBuffer;
        }
        return EMPTY_BYTE_ARRAY;
    }

    @Override
    public boolean isInner() {
        return mInner;
    }

}
