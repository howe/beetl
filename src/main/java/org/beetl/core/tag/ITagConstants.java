package org.beetl.core.tag;

/**
 * 标签模块的相关常量
 */
interface ITagConstants {
    String ERROR_MSG_NOT_HTML_TAG = "非html标签";
    String ERROR_MSG_ILLEGAL_ARGUMENT = "参数错误，期望child,Map .....";
    String ERROR_MSG_NOT_TAG_IMPL_CLASS = "标签初始化错误，未找到指定的标签实现类";
    String ERROR_MSG_NOT_TAG_REGISTER = "找不到注册的Tag";
    String ERROR_MSG_MUST_BE_TAG_VAR_BINDING_IMPL_CLASS = " 必须是TagVarBinding的实现类";
    String ERROR_MSG_NOT_DEFINED = "html标签没有定义绑定变量,但标签实现中试图绑定";

    String KEY_TAG_ROOT = "tagRoot";
    String KEY_TAG_SUFFIX = "tagSuffix";
    String KEY_TAG_BODY = "tagBody";
}
