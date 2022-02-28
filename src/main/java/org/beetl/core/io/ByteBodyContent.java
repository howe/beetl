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
import java.io.UnsupportedEncodingException;

/**
 * 模板变量对应的类型，其内容是字节
 *
 * @author xiandafu
 */
public class ByteBodyContent implements BodyContent {

    /** 内容 */
    byte[] mValue;
    /** 要写出的数量 */
    int mCount;
    /** 字符集 */
    String mCharset;

    /**
     * 构造方法
     *
     * @param value   内容
     * @param count   要写出的数量
     * @param charset 字符集
     */
    public ByteBodyContent(byte[] value, int count, String charset) {
        mValue = value;
        mCharset = charset;
        mCount = count;
    }

    @Override
    public String getContent() {
        return this.toString();
    }

    @Override
    public void fill(ByteWriter bw) throws IOException {
        bw.write(mValue, mCount);
    }

    @Override
    public String toString() {
        try {
            return new String(mValue, 0, mCount, mCharset);
        } catch (UnsupportedEncodingException e) {
            // TODO: DEBUG 环境才抛异常，非DEBUG环境返回""等字符串
            throw new RuntimeException(e);
        }
    }
}
