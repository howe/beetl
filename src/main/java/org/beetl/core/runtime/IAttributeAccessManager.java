package org.beetl.core.runtime;

import org.beetl.core.om.DefaultAAFactory;
import org.beetl.core.om.AttributeAccess;

/**
 * 提供 AttributeAccess 生成方式的获取与改变的接口
 */
public interface IAttributeAccessManager {

    /**
     * 设置 AttributeAccess 的创建方式
     *
     * @param factory AttributeAccess 的创建方式
     */
    void setAttributeAccessFactory(DefaultAAFactory factory);

    /**
     * API - 返回一个获取对象的属性的值的方法
     *
     * @param c 类型
     * @return AttributeAccess 实例
     */
    AttributeAccess buildFiledAccessor(Class<?> c);

}
