package org.beetl.core.exception;

import org.intellij.lang.annotations.MagicConstant;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * Beetl 错误码
 */
@MagicConstant(stringValues = {
        BeetlErrorCode.Grammar.DO_NOT_SUPPORT,
        BeetlErrorCode.Var.VAR_ALREADY_DEFINED,
        BeetlErrorCode.Ajax.AJAX_ALREADY_DEFINED,
        BeetlErrorCode.Ajax.AJAX_NOT_FOUND,
        BeetlErrorCode.Ajax.AJAX_PROPERTY_ERROR,
        BeetlErrorCode.Var.VAR_READONLY,
        BeetlErrorCode.Var.VAR_NOT_DEFINED,
        BeetlErrorCode.Function.FUNCTION_NOT_FOUND,
        BeetlErrorCode.Function.FUNCTION_INVALID,
        BeetlErrorCode.Tag.TAG_NOT_FOUND,
        BeetlErrorCode.Attribute.VIRTUAL_NOT_FOUND,
        BeetlErrorCode.Tag.TAG_INSTANCE_ERROR,
        BeetlErrorCode.NativeCall.NATIVE_CALL_INVALID,
        BeetlErrorCode.NativeCall.NATIVE_CALL_EXCEPTION,
        BeetlErrorCode.NativeCall.NATIVE_SECURITY_EXCEPTION,
        BeetlErrorCode.Format.FORMAT_NOT_FOUND,
        BeetlErrorCode.Format.DEFAULT_FORMAT_NOT_FOUND,
        BeetlErrorCode.Attribute.ATTRIBUTE_INVALID,
        BeetlErrorCode.Attribute.ATTRIBUTE_NOT_FOUND,
        BeetlErrorCode.Attribute.ATTRIBUTE_NOT_FOUND_PRIVATE,
        BeetlErrorCode.Type.CAST_LIST_OR_MAP_ERROR,
        BeetlErrorCode.Default.NULL,
        BeetlErrorCode.Default.DIV_ZERO_ERROR,
        BeetlErrorCode.Array.ARRAY_INDEX_ERROR,
        BeetlErrorCode.Array.ARRAY_TYPE_ERROR,
        BeetlErrorCode.Type.BOOLEAN_EXPECTED_ERROR,
        BeetlErrorCode.Type.COLLECTION_EXPECTED_ERROR,
        BeetlErrorCode.Type.NUMBER_EXPECTED_ERROR,
        BeetlErrorCode.Grammar.STRICT_MVC,
        BeetlErrorCode.NativeCall.NATIVE_NOT_ALLOWED,
        BeetlErrorCode.Attribute.GET_CALL_ERROR,
        BeetlErrorCode.Function.HAS_CALL_ILLEGAL,
        BeetlErrorCode.Default.ERROR,
        BeetlErrorCode.Grammar.TOKEN_ERROR,
        BeetlErrorCode.Parser.PARSER_UNKNOW_ERROR,
        BeetlErrorCode.Parser.PARSER_VIABLE_ERROR,
        BeetlErrorCode.Parser.PARSER_MISS_ERROR,
        BeetlErrorCode.Parser.PARSER_PREDICATE_ERROR,
        BeetlErrorCode.Parser.PARSER_HTML_TAG_ERROR,
        BeetlErrorCode.Type.TYPE_SEARCH_ERROR,
        BeetlErrorCode.Parser.PARSER_NATIVE_ERROR,
        BeetlErrorCode.Template.TEMPLATE_LOAD_ERROR,
        BeetlErrorCode.IO.CLIENT_IO_ERROR_ERROR,
        BeetlErrorCode.Type.EXPRESSION_NOT_COMPATIBLE,
        BeetlErrorCode.Grammar.GRAMMAR_NOT_ALLOWED
})
@Retention(RetentionPolicy.SOURCE)
public @interface BeetlErrorCode {

    /**
     * 变量相关错误
     */
    interface Var {
        /** 变量已经定义过了 */
        String VAR_ALREADY_DEFINED = "VAR_ALREADY_DEFINED";
        /** 变量只读: 通过template.set()的变量，即用于渲染模板的变量都是只读的，不能在模板中被改写 */
        String VAR_READONLY = "VAR_READONLY";
        /** 模板引用未定义的变量 */
        String VAR_NOT_DEFINED = "VAR_NOT_DEFINED";
    }

    /**
     * AJAX 相关错误
     */
    interface Ajax {
        /** AJAX 已经定义过了 */
        String AJAX_ALREADY_DEFINED = "AJAX_ALREADY_DEFINED";
        /** AJAX 未找到 */
        String AJAX_NOT_FOUND = "AJAX_NOT_FOUND";
        /** AJAX 属性定义错误 */
        String AJAX_PROPERTY_ERROR = "AJAX_PROPERTY_ERROR";
    }

    interface Function {
        /** 函数未定义 */
        String FUNCTION_NOT_FOUND = "FUNCTION_NOT_FOUND";
        /** 函数定义无效 */
        String FUNCTION_INVALID = "FUNCTION_INVALID";
        /** has函数调用错误 */
        String HAS_CALL_ILLEGAL = "HAS_CALL_ILLEGAL";
    }

    /**
     * 语法相关错误
     */
    interface Grammar {

        /** 不支持 */
        String DO_NOT_SUPPORT = "DO_NOT_SUPPORT";
        /** Token 错误 */
        String TOKEN_ERROR = "TOKEN_ERROR";
        /** 不允许的语法 */
        String GRAMMAR_NOT_ALLOWED = "GRAMMAR_NOT_ALLOWED";
        /** 严格MVC错误，模板使用严格MVC，但模板内容含有不允许的语法 */
        String STRICT_MVC = "STRICT_MVC";
    }

    /**
     * 本地调用相关错误
     */
    interface NativeCall {
        /** 本地(Java)调用错误，如 classnotfound, methodnotfound 等 */
        String NATIVE_CALL_INVALID = "NATIVE_CALL_INVALID";
        /** 被调用的 class 抛出了异常 */
        String NATIVE_CALL_EXCEPTION = "NATIVE_CALL_EXCEPTION";
        /** 不允许本地调用 */
        String NATIVE_SECURITY_EXCEPTION = "NATIVE_SECURITY_EXCEPTION";
        /** 不允许调用本地方法 */
        String NATIVE_NOT_ALLOWED = "NATIVE_NOT_ALLOWED";
    }

    /**
     * 标签相关错误
     */
    interface Tag {
        /** 标签未找到 */
        String TAG_NOT_FOUND = "TAG_NOT_FOUND";
        /** 标签实例化错误 */
        String TAG_INSTANCE_ERROR = "TAG_INSTANCE_ERROR";
    }

    /**
     * 属性相关错误
     */
    interface Attribute {

        /** 引用属性失效 */
        String ATTRIBUTE_INVALID = "ATTRIBUTE_INVALID";
        /** 属性未找到 */
        String ATTRIBUTE_NOT_FOUND = "ATTRIBUTE_NOT_FOUND";
        /** 属性不存在，但可能是私有 */
        String ATTRIBUTE_NOT_FOUND_PRIVATE = "ATTRIBUTE_NOT_FOUND_PRIVATE";
        /** 虚拟属性未找到 {@code list.~size} */
        String VIRTUAL_NOT_FOUND = "VIRTUAL_NOT_FOUND";
        /** 对象的属性get方法出错 */
        String GET_CALL_ERROR = "GET_CALL_ERROR";
    }

    /**
     * 类型或类型转换相关错误
     */
    interface Type {
        /** 模板里使用了[]指示应该是 Map 或者 List，但实际上不是此类型 */
        String CAST_LIST_OR_MAP_ERROR = "CAST_LIST_OR_MAP_ERROR";
        /** 期望表达式返回 bool 值，但却是其他类型 */
        String BOOLEAN_EXPECTED_ERROR = "BOOLEAN_EXPECTED_ERROR";
        /** 期望是个集合，数组，Iterator，Iterable类型，但却是其他类型 */
        String COLLECTION_EXPECTED_ERROR = "COLLECTION_EXPECTED_ERROR";
        /** 期望是数字类型，但却是其他类型 */
        String NUMBER_EXPECTED_ERROR = "NUMBER_EXPECTED_ERROR";
        /** 类型识别错误 */
        String TYPE_SEARCH_ERROR = "TYPE_SEARCH_ERROR";
        /** 表达式类型不一致，无法运算,如俩个字符串相乘 */
        String EXPRESSION_NOT_COMPATIBLE = "EXPRESSION_NOT_COMPATIBLE";
    }

    /**
     * 格式化相关错误
     */
    interface Format {
        /** 格式化函数未找到 */
        String FORMAT_NOT_FOUND = "FORMAT_NOT_FOUND";
        /** 默认的格式化函数未找到 */
        String DEFAULT_FORMAT_NOT_FOUND = "DEFAULT_FORMAT_NOT_FOUND";
    }

    /**
     * 数组相关错误
     */
    interface Array {

        /** 数组 index 错 */
        String ARRAY_INDEX_ERROR = "ARRAY_INDEX_ERROR";
        /** 必须是数组 */
        String ARRAY_TYPE_ERROR = "ARRAY_TYPE_ERROR";
    }

    /**
     * 默认错误 / 未归类错误
     */
    interface Default {

        /** NULL 标识 */
        String NULL = "NULL";
        /** 除 0 错误 */
        String DIV_ZERO_ERROR = "DIV_ZERO_ERROR";
        /** 语法错误 */
        String ERROR = "ERROR";
    }

    /**
     * 解析时错误
     */
    interface Parser {
        /** 错误码的前缀 */
        String PREFIX = "PARSER";

        /** 解析时产生的未知错误 */
        String PARSER_UNKNOW_ERROR = "PARSER_UNKNOW_ERROR";
        /** 解析时产生语法错误 */
        String PARSER_VIABLE_ERROR = "PARSER_VIABLE_ERROR";
        /** 解析时缺少符号 */
        String PARSER_MISS_ERROR = "PARSER_MISS_ERROR";
        /** 解析时产生的谓语错误 */
        String PARSER_PREDICATE_ERROR = "PARSER_PREDICATE_ERROR";
        /** HTML TAG 解析出错 */
        String PARSER_HTML_TAG_ERROR = "PARSER_HTML_TAG_ERROR";
        /** 本地调用格式错误,如a[0](1,2) */
        String PARSER_NATIVE_ERROR = "PARSER_NATIVE_ERROR";
    }

    /**
     * 模板错误
     */
    interface Template {
        /** 错误码的前缀 */
        String PREFIX = "TEMPLATE";

        /** 模板加载失败 */
        String TEMPLATE_LOAD_ERROR = "TEMPLATE_LOAD_ERROR";
    }

    interface IO {
        /** Client IO */
        String CLIENT_IO_ERROR_ERROR = "CLIENT_IO_ERROR_ERROR";
    }

}
