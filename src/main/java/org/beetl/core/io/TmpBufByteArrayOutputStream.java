package org.beetl.core.io;

import org.beetl.core.util.TmpBufPool;

import java.io.IOException;

/**
 * 通过现有的临时缓存池，对 {@link NoLockByteArrayOutputStream} 进行优化的实现
 */
public class TmpBufByteArrayOutputStream extends NoLockByteArrayOutputStream {

    /**
     * 构造方法
     */
    public TmpBufByteArrayOutputStream() {
        buf = TmpBufPool.obtainBytes();
        pos = 0;
    }

    /**
     * 向流中写入一个字节b
     *
     * @param src 字节
     */
    @Override
    public void write(int src) {
        int newPos = pos + 1;
        resize(newPos);
        buf[pos] = (byte) src; // 原来的位置
        pos = newPos;
    }

    /**
     * 向流中写入一个字节数组
     *
     * @param src 字节数组
     * @param off 在 {@param src} 中的起始下标
     * @param len 在 {@param src} 中的长度
     */
    @Override
    public void write(byte[] src, int off, int len) {
        int newPos = pos + len;
        resize(newPos);
        System.arraycopy(src, off, buf, pos, len);
        pos = newPos;
    }

    @Override
    public void close() throws IOException {
        TmpBufPool.recycle(buf);
        buf = null;
    }

    @Override
    protected void finalize() throws Throwable {
        if (buf != null) { // 未关闭
            TmpBufPool.recycle(buf);
        }
    }

    /**
     * 扩容
     *
     * @param newPos 新的位置
     */
    private void resize(int newPos) {
        if (newPos > buf.length) { // 扩容
            byte[] newBuf = TmpBufPool.obtainBytes(Math.max(buf.length << 1, newPos));
            System.arraycopy(buf, 0, newBuf, 0, newPos);
            TmpBufPool.recycle(buf);
            buf = newBuf;
        }
    }
}
