package org.beetl.core.exception;

/**
 * 生成Bean时的异常
 */
public class BeanGenException extends RuntimeException {

    /**
     * 构造方法
     *
     * @param e 上一层异常
     */
    public BeanGenException(Exception e) {
        super(e);
    }
}
