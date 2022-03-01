package org.beetl.core.om;

import org.beetl.core.om.asm.BeanFactory;

import java.lang.reflect.Modifier;

/**
 * 一个字节码增强来访问属性
 *
 * @author xiandafu
 */
public class AsmAAFactory extends DefaultAAFactory {

    /** ASM JavaBean 工厂 */
    private final BeanFactory mBeanFactory;

    /**
     * 构造方法
     */
    public AsmAAFactory() {
        super();
        // beetl 里主要通过JavaBean规范获取取属性,asmBeanFactory也可以直接设置通过fields来获取
        mBeanFactory = new BeanFactory(true);
    }

    @Override
    protected AttributeAccess createBean(Class<?> type) {
        if (Modifier.isPublic(type.getModifiers())) {
            return mBeanFactory.generateBean(type);
        }
        return super.createBean(type);
    }
}
