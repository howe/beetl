package org.beetl.core.io;

import org.beetl.core.runtime.IContextBuffer;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;

/**
 * 默认的编码器实现
 */
final class DefaultEncoder {

    /** 字符集编码器 */
    private final CharsetEncoder mCharsetEncoder;
    /** maxBytesPerChar */
    private final float mExpansionFactor;
    /** 上下文缓冲区的实例 */
    private final IContextBuffer mLocalBuffer;

    /**
     * 构造方法
     */
    public DefaultEncoder(String encoding, IContextBuffer localBuffer) {
        mCharsetEncoder = Charset.forName(encoding).newEncoder();
        mExpansionFactor = mCharsetEncoder.maxBytesPerChar();
        mLocalBuffer = localBuffer;
    }

    public void write(@NotNull final String str, @NotNull final OutputStream out) throws IOException {
        int len = str.length();
        char[] buffer = mLocalBuffer.getCharBuffer(len);
        if (buffer.length != 0) { // 有缓冲区
            str.getChars(0, len, buffer, 0);
            doWrite(buffer, len, out);
        } else { // 没有缓冲区，直接输出
            doWrite(str.toCharArray(), len, out);
        }
    }

    private void doWrite(final char[] chars, final int len, final OutputStream out) throws IOException {
        if (chars == null || len == 0) {
            return;
        }
        byte[] buffer = mLocalBuffer.getByteBuffer((int) (len * mExpansionFactor));
        if (buffer.length == 0) {
            buffer = new byte[(int) (len * mExpansionFactor)];
        }
        CharsetEncoder encoder = mCharsetEncoder;
        final ByteBuffer byteBuffer = ByteBuffer.wrap(buffer);
        encoder.reset().encode(CharBuffer.wrap(chars, 0, len), byteBuffer, true);
        encoder.flush(byteBuffer);
        out.write(buffer, 0, byteBuffer.position());
    }

}
