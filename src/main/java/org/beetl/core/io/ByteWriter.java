/*
 [The "BSD license"]
 Copyright (c) 2011-2020  闲大赋 (李家智)
 All rights reserved.

 Redistribution and use in source and binary forms, with or without
 modification, are permitted provided that the following conditions
 are met:
 1. Redistributions of source code must retain the above copyright
     notice, this list of conditions and the following disclaimer.
 2. Redistributions in binary form must reproduce the above copyright
     notice, this list of conditions and the following disclaimer in the
     documentation and/or other materials provided with the distribution.
 3. The name of the author may not be used to endorse or promote products
     derived from this software without specific prior written permission.

 THIS SOFTWARE IS PROVIDED BY THE AUTHOR ``AS IS'' AND ANY EXPRESS OR
 IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED WARRANTIES
 OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE DISCLAIMED.
 IN NO EVENT SHALL THE AUTHOR BE LIABLE FOR ANY DIRECT, INDIRECT,
 INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT
 NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE,
 DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON ANY
 THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF
 THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package org.beetl.core.io;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;

import org.beetl.core.Context;
import org.beetl.core.io.perf.FloatingIOWriter;
import org.beetl.core.io.perf.IntIOWriter;
import org.beetl.core.runtime.IContextBuffer;

/**
 * 混合了字节和字符的Writer
 *
 * @author xiandafu
 */
public abstract class ByteWriter {

    protected Context mCtx;
    protected ByteWriter mParent;

    public ByteWriter(Context ctx) {
        mCtx = ctx;
    }

    /**
     * 创建一个新的 ByteWriter 实例
     */
    public static ByteWriter create(OutputStream out, String charsetName, Context ctx, ByteWriter parent) {
        return new ByteImpl(out, charsetName, ctx, parent);
    }

    /**
     * 创建一个新的 ByteWriter 实例
     */
    public static ByteWriter create(OutputStream out, String charsetName, Context ctx) {
        return new ByteImpl(out, charsetName, ctx);
    }

    /**
     * 创建一个新的 ByteWriter 实例
     */
    public static ByteWriter create(Writer out, String charsetName, Context ctx) {
        return new CharImpl(out, charsetName, ctx);
    }

    /**
     * 转为 Writer 类型
     *
     * @return Writer 实例
     */
    public Writer toWriter() {
        ByteWriter byteWriter = this;
        ByteWriter temp;
        while ((temp = byteWriter.getParent()) != null) {
            byteWriter = temp;
        }

        Writer writer = null;
        if (byteWriter instanceof CharImpl) {
            writer = ((CharImpl) byteWriter).mWriter;
        } else if (byteWriter instanceof ByteImpl) {
            ByteImpl bw = (ByteImpl) byteWriter;
            try {
                writer = new OutputStreamWriter(bw.mOutputStream, bw.mCharset);
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        }
        return writer;
    }

    /**
     * 转为 Writer 类型
     *
     * @param byteWriter ByteWriter 实例
     * @return Writer 实例
     */
    public static Writer toWriter(ByteWriter byteWriter) {
        return byteWriter == null
                ? null
                : byteWriter.toWriter();
    }

    public abstract void write(char[] cbuf) throws IOException;

    public abstract void write(char[] cbuf, int len) throws IOException;

    public abstract void writeString(String str) throws IOException;

    /**
     *
     */
    public abstract void writeNumberChars(char[] chars, int len) throws IOException;

    public abstract void write(byte[] bs) throws IOException;

    public abstract void write(byte[] bs, int count) throws IOException;

    //	public abstract void write(BodyContent bc) throws IOException;

    public abstract ByteWriter getTempWriter(ByteWriter parent);

    public abstract BodyContent getTempContent();

    /**
     * 将内容填充到bw里
     */
    public abstract void fill(ByteWriter bw) throws IOException;

    public abstract void flush() throws IOException;

    public void write(BodyContent bodyContent) throws IOException {
        bodyContent.fill(this);
    }

    public void writeDouble(Double d) throws IOException {
        FloatingIOWriter fd = new FloatingIOWriter(d);
        fd.write(this, mCtx.localBuffer.getCharBuffer());
    }

    public void writeFloat(Float d) throws IOException {
        FloatingIOWriter fd = new FloatingIOWriter(d);
        fd.write(this, mCtx.localBuffer.getCharBuffer());
    }

    public void writeInteger(Integer i) throws IOException {
        IntIOWriter.writeInt(this, i);
    }

    public void writeShort(Short i) throws IOException {
        IntIOWriter.writeInt(this, i);
    }

    public void writeLong(Long i) throws IOException {
        IntIOWriter.writeLong(this, i);
    }

    public void writeObject(Object o) throws IOException {
        if (o != null) {
            this.writeString(o.toString());
        }

    }

    public IContextBuffer getLocalBuffer() {
        return mCtx.localBuffer;
    }

    public ByteWriter getParent() {
        return mParent;
    }

    /**
     * 字节类型的实现
     */
    static class ByteImpl extends ByteWriter {

        protected OutputStream mOutputStream;
        protected String mCharset;
        DefaultEncoder mEncoder;

        /**
         * 构造方法
         *
         * @param outputStream 输出流
         * @param charset      字符集
         * @param ctx          上下文
         */
        public ByteImpl(OutputStream outputStream, String charset, Context ctx) {
            super(ctx);
            mOutputStream = outputStream;
            mCharset = charset;
            mEncoder = new DefaultEncoder(charset, mCtx.localBuffer);
        }

        public ByteImpl(OutputStream os, String cs, Context ctx, ByteWriter parent) {
            this(os, cs, ctx);
            mParent = parent;
        }

        @Override
        public final void write(final char[] cbuf) throws IOException {
            this.write(cbuf, cbuf.length);
            // TODO:性能如何？
        }

        @Override
        public final void write(final char[] cbuf, final int len) throws IOException {
            byte[] bs = new String(cbuf, 0, len).getBytes(mCharset);
            write(bs);
        }

        @Override
        public final void write(final byte[] bs) throws IOException {
            mOutputStream.write(bs);
        }

        @Override
        public void write(byte[] bs, int count) throws IOException {
            mOutputStream.write(bs, 0, count);
        }

        @Override
        public void writeString(String str) throws IOException {
            if (str != null) {
                mEncoder.write(str, mOutputStream);
            }
        }

        @Override
        public ByteWriter getTempWriter(ByteWriter parent) {
            return new ByteImpl(new NoLockByteArrayOutputStream(), mCharset, mCtx, parent);
        }

        @Override
        public void flush() throws IOException {
            if (mParent != null) {
                mParent.flush();
            }
            mOutputStream.flush();
        }

        @Override
        public void fill(ByteWriter bw) throws IOException {
            ByteImpl bwb = (ByteImpl) bw;
            NoLockByteArrayOutputStream byteArray = (NoLockByteArrayOutputStream) bwb.mOutputStream;
            this.write(byteArray.buf, byteArray.pos);
        }

        @Override
        public BodyContent getTempContent() {
            NoLockByteArrayOutputStream byteArray = (NoLockByteArrayOutputStream) mOutputStream;
            return new ByteBodyContent(byteArray.buf, byteArray.pos, mCharset);
        }

        @Override
        public void writeNumberChars(char[] chars, int len) throws IOException {
            byte[] bs = mCtx.localBuffer.getByteBuffer(len);
            for (int i = 0; i < len; i++) {
                bs[i] = (byte) chars[i];
            }
            mOutputStream.write(bs, 0, len);
        }

    }

    /**
     * 字符类型的实现
     */
    static final class CharImpl extends ByteWriter {

        Writer mWriter;
        String mCharset;

        public CharImpl(Writer writer, String charset, Context ctx) {
            super(ctx);
            mWriter = writer;
            mCharset = charset;
        }

        public CharImpl(Writer w, String cs, Context ctx, ByteWriter parent) {
            this(w, cs, ctx);
            this.mParent = parent;
        }

        @Override
        public final void write(char[] cbuf) throws IOException {
            mWriter.write(cbuf);
        }

        @Override
        public void write(char[] cbuf, int len) throws IOException {
            mWriter.write(cbuf, 0, len);
        }

        @Override
        public void writeString(String str) throws IOException {
            if (str != null) {
                int len = str.length();
                char[] buf = mCtx.localBuffer.getCharBuffer(len);
                if (buf.length != 0) {
                    str.getChars(0, len, buf, 0);
                    this.write(buf, len);
                } else {
                    mWriter.write(str);
                }
            }
        }

        @Override
        public final void write(byte[] bs) throws IOException {
            this.writeString(new String(bs, mCharset));
        }

        @Override
        public final void write(byte[] bs, int count) throws IOException {
            this.writeString(new String(bs, 0, count, mCharset));
        }

        @Override
        public ByteWriter getTempWriter(ByteWriter parent) {
            return new CharImpl(new NoLockStringWriter(), mCharset, mCtx, parent);
        }

        @Override
        public void flush() throws IOException {
            if (mParent != null) {
                mParent.flush();
            }
            mWriter.flush();

        }

        @Override
        public String toString() {
            return mWriter.toString();
        }

        @Override
        public void fill(ByteWriter bw) throws IOException {
            NoLockStringWriter blw = ((NoLockStringWriter) ((CharImpl) bw).mWriter);
            char[] buf = blw.buf;
            this.write(buf, blw.pos);
        }

        @Override
        public BodyContent getTempContent() {
            NoLockStringWriter blw = (NoLockStringWriter) mWriter;
            return new CharBodyContent(blw.buf, blw.pos);
        }

        @Override
        public void writeNumberChars(char[] chars, int len) throws IOException {
            mWriter.write(chars, 0, len);
        }
    }
}
