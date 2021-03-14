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
package org.beetl.core.exception;

import java.util.ArrayList;
import java.util.List;

import org.beetl.core.GroupTemplate;
import org.beetl.core.Resource;
import org.beetl.core.statement.GrammarToken;

/**
 * Beetl异常基类，此异常包含了错误码，错误符号，所属的模板文件，以及错误详情，错误栈
 *
 * @author xiandafu
 */
public class BeetlException extends RuntimeException {

    /** 错误栈的初始容量 */
    private static final int DEFAULT_INITIAL_CAPACITY = 3;

    /** 错误的 Token */
    public GrammarToken token = null;
    /** 错误码 */
    public String detailCode;
    /** 资源id */
    public Resource resource = null;

    /** 错误资源栈 */
    public List<Resource> errorResourceStack = new ArrayList<>(DEFAULT_INITIAL_CAPACITY);
    /** 错误 Token 栈 */
    public List<GrammarToken> errorTokenStack = new ArrayList<>(DEFAULT_INITIAL_CAPACITY);

    public boolean inTagBody = false;

    /** GroupTemplate */
    public GroupTemplate gt = null;
    /** 模板换行符 */
    public String cr = null;

    /**
     * 构造方法
     *
     * @param detailCode 错误码
     * @param msg        错误信息
     */
    public BeetlException(@BeetlErrorCode String detailCode, String msg) {
        super(msg);
        this.detailCode = detailCode;
    }

    /**
     * 构造方法
     *
     * @param detailCode 错误码
     */
    public BeetlException(@BeetlErrorCode String detailCode) {
        super();
        this.detailCode = detailCode;
    }

    /**
     * 构造方法
     *
     * @param detailCode 错误码
     * @param cause      崩溃
     */
    public BeetlException(@BeetlErrorCode String detailCode, Throwable cause) {
        super(cause);
        this.detailCode = detailCode;
    }

    /**
     * 构造方法
     *
     * @param detailCode 错误码
     * @param msg        错误信息
     * @param cause      崩溃
     */
    public BeetlException(@BeetlErrorCode String detailCode, String msg, Throwable cause) {
        super(msg, cause);
        this.detailCode = detailCode;
    }

    @Override
    public String toString() {
        return detailCode;
    }

    /**
     * 添加资源
     *
     * @param resource 资源
     */
    public BeetlException pushResource(Resource resource) {
        if (this.inTagBody) {
            /*
             如果当前渲染的是html标签，则出错资源应该使用该html标签的页面，而不是渲染改标签的页面
             参考,HTMLTagSupportWrapper2,TagStatment
             <#form >
             <#block>
             <#input name="a"/>
             </#block>
             </#form>
             input 内部渲染错误，但显示的出错页面应该是这个html页面，而不是block标签页面
             2018-9-9
             */
            this.inTagBody = false;
            return this;
        }
        if (this.resource == null) {
            this.resource = resource;
        }
        this.errorResourceStack.add(resource);
        return this;
    }

    /**
     * 添加 Token
     *
     * @param token 语法单词
     */
    public BeetlException pushToken(GrammarToken token) {
        if (this.token == null) {
            this.token = token;
        }
        this.errorTokenStack.add(token);
        return this;
    }

    /**
     * 设置Token的内容
     *
     * @param newToken 新的Token
     * @return 本身
     */
    public BeetlException setToken(GrammarToken newToken) {
        this.token = newToken;
        return this;
    }


    /**
     * 返回一个错误描述信息
     */
    public BeetlErrorInfo toErrorInfo() {
        return new BeetlErrorInfo(this);
    }

}
