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

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.beetl.core.Resource;
import org.beetl.core.statement.GrammarToken;


/**
 * 将BeetlException表达成ErrorInfo
 *
 * @author xiandafu
 */
public class BeetlErrorInfo {

    /** {@link GrammarToken#text} */
    public String errorTokenText = "";
    /** {@link GrammarToken#line} */
    public int errorTokenLine = 0;
    /** {@link BeetlException#getMessage()} */
    public String msg;
    /** {@link BeetlException#getCause()} */
    public Throwable cause;
    /** {@link BeetlException#errorResourceStack} */
    public List<Resource> resourceCallStack = null;
    /** {@link BeetlException#errorTokenStack} */
    public List<GrammarToken> tokenCallStack = null;

    /** 错误码 */
    @BeetlErrorCode
    public String errorCode = null;
    /** 错误类型 */
    public String type = "";

    /** errCode 与 type 的映射 */
    public static Map<String, String> errorLocalMap = new HashMap<>();

    static {
        errorLocalMap.put(BeetlErrorCode.Default.ERROR, "错误");
        errorLocalMap.put(BeetlErrorCode.Grammar.DO_NOT_SUPPORT, "不支持的语法");
        errorLocalMap.put(BeetlErrorCode.Var.VAR_ALREADY_DEFINED, concat("变量已经定义", BeetlErrorCode.Var.VAR_ALREADY_DEFINED));
        errorLocalMap.put(BeetlErrorCode.Var.VAR_READONLY, concat("全局变量为只读变量", BeetlErrorCode.Var.VAR_READONLY));
        errorLocalMap.put(BeetlErrorCode.Var.VAR_NOT_DEFINED, concat("变量未定义", BeetlErrorCode.Var.VAR_NOT_DEFINED));
        errorLocalMap.put(BeetlErrorCode.Function.FUNCTION_NOT_FOUND, concat("该方法未注册", BeetlErrorCode.Function.FUNCTION_NOT_FOUND));
        errorLocalMap.put(BeetlErrorCode.Function.FUNCTION_INVALID, concat("方法未实现Function接口", BeetlErrorCode.Function.FUNCTION_INVALID));
        errorLocalMap.put(BeetlErrorCode.Tag.TAG_NOT_FOUND, concat("该标签未注册", BeetlErrorCode.Tag.TAG_NOT_FOUND));
        errorLocalMap.put(BeetlErrorCode.Attribute.VIRTUAL_NOT_FOUND, concat("未找到虚拟属性", BeetlErrorCode.Attribute.VIRTUAL_NOT_FOUND));
        errorLocalMap.put(BeetlErrorCode.Tag.TAG_INSTANCE_ERROR, concat("创建Tag错", BeetlErrorCode.Tag.TAG_INSTANCE_ERROR));
        errorLocalMap.put(BeetlErrorCode.NativeCall.NATIVE_CALL_INVALID, concat("本地调用不合法，找不到类或者方法", BeetlErrorCode.NativeCall.NATIVE_CALL_INVALID));
        errorLocalMap.put(BeetlErrorCode.NativeCall.NATIVE_CALL_EXCEPTION, concat("调用方法抛出了异常", BeetlErrorCode.NativeCall.NATIVE_CALL_EXCEPTION));
        errorLocalMap.put(BeetlErrorCode.NativeCall.NATIVE_SECURITY_EXCEPTION, concat("安全管理器不允许的本地调用", BeetlErrorCode.NativeCall.NATIVE_SECURITY_EXCEPTION));
        errorLocalMap.put(BeetlErrorCode.Format.FORMAT_NOT_FOUND, concat("未注册的格式化函数", BeetlErrorCode.Format.FORMAT_NOT_FOUND));
        errorLocalMap.put(BeetlErrorCode.Format.DEFAULT_FORMAT_NOT_FOUND, concat("类型未有对应的默认的格式化函数", BeetlErrorCode.Format.DEFAULT_FORMAT_NOT_FOUND));
        errorLocalMap.put(BeetlErrorCode.Attribute.ATTRIBUTE_INVALID, concat("属性获取异常", BeetlErrorCode.Attribute.ATTRIBUTE_INVALID));
        errorLocalMap.put(BeetlErrorCode.Attribute.ATTRIBUTE_NOT_FOUND, concat("未找到属性", BeetlErrorCode.Attribute.ATTRIBUTE_NOT_FOUND));
        errorLocalMap.put(BeetlErrorCode.Type.CAST_LIST_OR_MAP_ERROR, concat("模板里使用了[]指示应该是Map或者List，但实际上不是此类型", BeetlErrorCode.Type.CAST_LIST_OR_MAP_ERROR));
        errorLocalMap.put(BeetlErrorCode.Attribute.ATTRIBUTE_NOT_FOUND_PRIVATE, concat("未找到属性，可能是私有属性", BeetlErrorCode.Attribute.ATTRIBUTE_NOT_FOUND));
        errorLocalMap.put(BeetlErrorCode.Default.NULL, concat("表达式值为空", BeetlErrorCode.Default.NULL));
        errorLocalMap.put(BeetlErrorCode.Default.DIV_ZERO_ERROR, concat("除0错误", BeetlErrorCode.Default.DIV_ZERO_ERROR));
        errorLocalMap.put(BeetlErrorCode.Array.ARRAY_INDEX_ERROR, concat("数组index错", BeetlErrorCode.Array.ARRAY_INDEX_ERROR));
        errorLocalMap.put(BeetlErrorCode.Array.ARRAY_TYPE_ERROR, concat("本地调用[] 期望类型是数组", BeetlErrorCode.Array.ARRAY_TYPE_ERROR));
        errorLocalMap.put(BeetlErrorCode.Type.BOOLEAN_EXPECTED_ERROR, concat("期望为Boolean类型", BeetlErrorCode.Type.BOOLEAN_EXPECTED_ERROR));
        errorLocalMap.put(BeetlErrorCode.Type.COLLECTION_EXPECTED_ERROR, concat("期望遍历目标是是集合，数组，Iterator，Iterable", BeetlErrorCode.Type.COLLECTION_EXPECTED_ERROR));
        errorLocalMap.put(BeetlErrorCode.Type.NUMBER_EXPECTED_ERROR, concat("期望是数字类型", BeetlErrorCode.Type.NUMBER_EXPECTED_ERROR));
        errorLocalMap.put(BeetlErrorCode.Grammar.STRICT_MVC, concat("严格MVC，不允许的语法", BeetlErrorCode.Grammar.STRICT_MVC));
        errorLocalMap.put(BeetlErrorCode.NativeCall.NATIVE_NOT_ALLOWED, concat("本地调用不允许", BeetlErrorCode.NativeCall.NATIVE_NOT_ALLOWED));
        errorLocalMap.put(BeetlErrorCode.Attribute.GET_CALL_ERROR, concat("属性获取错误", BeetlErrorCode.Attribute.GET_CALL_ERROR));
        errorLocalMap.put(BeetlErrorCode.Grammar.TOKEN_ERROR, concat("词法错误", BeetlErrorCode.Grammar.TOKEN_ERROR));
        errorLocalMap.put(BeetlErrorCode.Parser.PARSER_HTML_TAG_ERROR, concat("解析HTML标签出错", BeetlErrorCode.Parser.PARSER_HTML_TAG_ERROR));
        errorLocalMap.put(BeetlErrorCode.Parser.PARSER_UNKNOW_ERROR, concat("语法错误", BeetlErrorCode.Parser.PARSER_UNKNOW_ERROR));
        errorLocalMap.put(BeetlErrorCode.Parser.PARSER_VIABLE_ERROR, concat("语法错误，无法继续解析模板", BeetlErrorCode.Parser.PARSER_VIABLE_ERROR));
        errorLocalMap.put(BeetlErrorCode.Parser.PARSER_MISS_ERROR, concat("缺少符号", BeetlErrorCode.Parser.PARSER_MISS_ERROR));
        errorLocalMap.put(BeetlErrorCode.Parser.PARSER_PREDICATE_ERROR, concat("语法错误", BeetlErrorCode.Parser.PARSER_PREDICATE_ERROR));
        errorLocalMap.put(BeetlErrorCode.Type.TYPE_SEARCH_ERROR, concat("未找到指定类型，请配置类搜索路径或者增加类包名", BeetlErrorCode.Type.TYPE_SEARCH_ERROR));
        errorLocalMap.put(BeetlErrorCode.Parser.PARSER_NATIVE_ERROR, concat("本地调用格式出错，不允许此格式", BeetlErrorCode.Parser.PARSER_NATIVE_ERROR));
        errorLocalMap.put(BeetlErrorCode.Template.TEMPLATE_LOAD_ERROR, concat("找不到指定模板或者加载模板错", BeetlErrorCode.Template.TEMPLATE_LOAD_ERROR));
        errorLocalMap.put(BeetlErrorCode.IO.CLIENT_IO_ERROR_ERROR, concat("客户端IO出错", BeetlErrorCode.IO.CLIENT_IO_ERROR_ERROR));
        errorLocalMap.put(BeetlErrorCode.Type.EXPRESSION_NOT_COMPATIBLE, concat("表达式类型不一致，无法运算", BeetlErrorCode.Type.EXPRESSION_NOT_COMPATIBLE));
        errorLocalMap.put(BeetlErrorCode.Ajax.AJAX_ALREADY_DEFINED, concat("Ajax 锚点已经定义", BeetlErrorCode.Ajax.AJAX_ALREADY_DEFINED));
        errorLocalMap.put(BeetlErrorCode.Ajax.AJAX_NOT_FOUND, concat("Ajax 锚点未定义", BeetlErrorCode.Ajax.AJAX_NOT_FOUND));
        errorLocalMap.put(BeetlErrorCode.Ajax.AJAX_PROPERTY_ERROR, concat("Ajax 属性设置错误", BeetlErrorCode.Ajax.AJAX_PROPERTY_ERROR));
    }

    /**
     * 将入参拼接成字符串
     *
     * @param info 错误信息
     * @param code 错误码
     * @return {@link #type}
     */
    private static String concat(String info, @BeetlErrorCode String code) {
        return info + "(" + code + ")";
    }

    /**
     * 构造方法
     *
     * @param ex Beetl异常
     */
    public BeetlErrorInfo(BeetlException ex) {
        cause = ex.getCause();
        errorCode = ex.detailCode;
        if (errorCode.startsWith(BeetlErrorCode.Template.PREFIX)) {
            this.msg = ex.getMessage();
            this.type = errorLocalMap.get(errorCode);
            return;
        } else if (errorCode.startsWith(BeetlErrorCode.Parser.PREFIX)) {
            if (ex.token != null) {
                this.errorTokenText = ex.token.text;
            } else {
                this.errorTokenText = ex.getMessage();
            }
        } else {
            if (ex.token != null) {
                this.errorTokenText = ex.token.text;
            } else {
                ex.printStackTrace();
            }
        }

        this.msg = ex.getMessage();
        this.errorTokenLine = ex.token.line;
        this.type = errorLocalMap.get(errorCode);
        if (type == null) {
            type = errorCode;
        }
        this.resourceCallStack = ex.errorResourceStack;
        this.tokenCallStack = ex.errorTokenStack;

    }

    /**
     * 调用栈的大小是否大于1
     *
     * @return true 表示调用栈的大小大于1
     */
    public boolean hasCallStack() {
        return resourceCallStack.size() > 1;
    }

    @Override
    public String toString() {
        return "ErrorInfo{" +
                "errorTokenText='" + errorTokenText + '\'' +
                ", errorTokenLine=" + errorTokenLine +
                ", msg='" + msg + '\'' +
                ", cause=" + cause +
                ", errorCode='" + errorCode + '\'' +
                '}';
    }
    //兼容以前版本
	public String getErrorTokenText() {
		return errorTokenText;
	}

	public void setErrorTokenText(String errorTokenText) {
		this.errorTokenText = errorTokenText;
	}

	public int getErrorTokenLine() {
		return errorTokenLine;
	}

	public void setErrorTokenLine(int errorTokenLine) {
		this.errorTokenLine = errorTokenLine;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public Throwable getCause() {
		return cause;
	}

	public void setCause(Throwable cause) {
		this.cause = cause;
	}

	public List<Resource> getResourceCallStack() {
		return resourceCallStack;
	}

	public void setResourceCallStack(List<Resource> resourceCallStack) {
		this.resourceCallStack = resourceCallStack;
	}

	public List<GrammarToken> getTokenCallStack() {
		return tokenCallStack;
	}

	public void setTokenCallStack(List<GrammarToken> tokenCallStack) {
		this.tokenCallStack = tokenCallStack;
	}

	public String getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}
}
