package org.beetl.core.runtime;

/**
 * 与上下文绑定的缓冲区，用于降低渲染时申请临时字节/字符数组的性能损耗
 */
public interface IContextBuffer {

    /**
     * 获取字符数组缓存
     *
     * @return 上下文中缓存的字符数组
     */
    char[] getCharBuffer();

    /**
     * 获取字节数组缓存
     *
     * @return 上下文中缓存的字节数组
     */
    byte[] getByteBuffer();

    /**
     * 得到一个期望长度的buffer,调用者应该检测是否返回null，表示
     *
     * @param expected 期望的长度
     */
    char[] getCharBuffer(int expected);

    /**
     * 得到期望字节数组大小
     *
     * @param expected 期望的长度
     */
    byte[] getByteBuffer(int expected);

    /**
     * 是否为临时buffer，如果是，不能保存在ContextLocalBuffers
     *
     * @return true表示是临时buffer
     */
    boolean isInner();
}
