/**
 *
 */
package org.beetl.core.om.asm;

import org.beetl.core.exception.BeanGenException;
import org.beetl.core.om.AttributeAccess;
import org.beetl.core.om.ReflectBeanAA;

import java.util.HashMap;
import java.util.Map;

/**
 * 用于运行时动态生成 JavaBean 的工厂类
 * @author laozhaishaozuo@foxmail.com
 */
public class BeanFactory {

    /** 保存了Class与其对应生成类的映射关系 */
    private final Map<Class<?>, AttributeAccess> mClassBeanMap = new HashMap<>();
    /** 保存了类加载器与其字节码类加载器的映射关系 */
    private final Map<ClassLoader, CodeClassLoader> mCodeLoaderMap = new HashMap<>();

    /* @param usePropertyDescriptor 是否使{@link java.beans.PropertyDescriptor}来生成属性描述 */
    boolean mUsePropertyDescriptor;

    /**
     * 构造方法
     */
    public BeanFactory() {
        this(false);
    }

    /**
     * 构造方法
     * @param usePropertyDescriptor 是否使{@link java.beans.PropertyDescriptor}来生成属性描述
     */
    public BeanFactory(boolean usePropertyDescriptor) {
        mUsePropertyDescriptor = usePropertyDescriptor;
    }

    /**
     * 对外暴露的一个调用接口
     *
     * @param bean     类实例
     * @param attrName 属性名称
     * @return 返回属性的值
     */
    public Object value(Object bean, String attrName) {
        Class<?> beanClass = bean.getClass();
        AttributeAccess generatedBean = generateBean(beanClass);
        return generatedBean == null ? null : generatedBean.value(bean, attrName);
    }

    /**
     * 生成JavaBean实例
     * @param beanClass Bean 类型
     * @return 实例
     */
    public synchronized AttributeAccess generateBean(Class<?> beanClass) {
        Map<Class<?>, AttributeAccess> classBeanMap = mClassBeanMap;

        // 1. 如果 beanClass 命中缓存，则从缓存返回
        AttributeAccess result = classBeanMap.get(beanClass);
        if (result != null) { // 是否命中缓存
            return result;
        }

        // 2. 如果 beanClass 的类加载器不存在，则返回 ReflectBeanAA 的静态实例
        ClassLoader beanClassLoader = beanClass.getClassLoader();
        if (beanClassLoader == null) { // java 自带类或者没有 classLoader 的类
            result = ReflectBeanAA.INSTANCE;
            classBeanMap.put(beanClass, result); // 【加入缓存】
            return result;
        }

        // 3. 为开发者定义的结构动态生成字节码和定义类
        byte[] code;
        String generatedBeanName;
        try {
            code = EnhanceClassGenerator.generate(beanClass, mUsePropertyDescriptor);
            generatedBeanName = EnhanceClassGenerator.createGeneratedClassName(beanClass);
        } catch (Exception e) {
            throw new BeanGenException(e);
        }

        // 4. 创建Bean的classloader，为生成的字节码定义新类
        // Note: https://gitee.com/xiandafu/beetl/issues/IWLSS
        CodeClassLoader codeLoader = mCodeLoaderMap.computeIfAbsent(beanClassLoader, CodeClassLoader::new);
        Class<?> enhanceClass = codeLoader.findClassByName(generatedBeanName);
        if (enhanceClass == null) { // code 加载器中没有定义该类
            enhanceClass = codeLoader.defineClass(generatedBeanName, code); // 动态定义类
        }

        // 5. 生存新的实例并返回
        Object newObj; // 创建该类的新实例
        try {
            newObj = enhanceClass.newInstance();
        } catch (InstantiationException | IllegalAccessException e) {
            throw new BeanGenException(e);
        }
        result = (AttributeAccess) newObj;
        classBeanMap.put(beanClass, result); // 【加入缓存】
        return result;
    }

    // —————————————————————————— getter & setter 方法 ————————————————————————————————

    public boolean isUsePropertyDescriptor() {
        return mUsePropertyDescriptor;
    }

    public void setUsePropertyDescriptor(boolean usePropertyDescriptor) {
        this.mUsePropertyDescriptor = usePropertyDescriptor;
    }

}
