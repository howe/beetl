package org.beetl.core.impl.buffer;

import org.beetl.core.runtime.IContextBuffer;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.ArrayBlockingQueue;

/**
 * TODO3，需要性能压测
 * 模板渲染和计算中需要的临时存储空间，缓存以提高性能
 */
public class ContextBufferPool {

    /** ContextBuffer 队列 */
    private final ArrayBlockingQueue<IContextBuffer> mContextBufferQueue;
    /** 字节数组与字符数组的最大容量 */
    private final int mBufferCapacity;

    /**
     * 构造方法
     *
     * @param queueCapacity  队列的容量
     * @param bufferCapacity 每个ContextBuffer中，字节数组与字符数组的最大容量
     */
    public ContextBufferPool(int queueCapacity, int bufferCapacity) {
        this.mBufferCapacity = bufferCapacity;
        mContextBufferQueue = new ArrayBlockingQueue<>(queueCapacity);
        for (int i = 0; i < queueCapacity; i++) {
            IContextBuffer buffer = new ContextBuffer(mBufferCapacity, true);
            mContextBufferQueue.add(buffer);
        }
    }

    /**
     * 获取一个 ContextBuffer 实例
     *
     * @return 从队列中返回一个实例，如果没有则创建一个
     */
    @NotNull
    public IContextBuffer obtainsContextBuffer() {
        IContextBuffer buffer = mContextBufferQueue.poll();
        return buffer == null ? new ContextBuffer(mBufferCapacity, false) : buffer;
    }

    /**
     * 将一个 ContextBuffer 实例回收到队列中
     *
     * @param buffer 一个 ContextBuffer 实例
     */
    public void recoveryContextBuffer(@NotNull IContextBuffer buffer) {
        if (!buffer.isInner()) {
            return; // 放弃，这是临时生成的
        }
        mContextBufferQueue.add(buffer);
    }

}
