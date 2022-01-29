package org.beetl.core.statement.loopstatus;

import java.util.Iterator;

/**
 * 对 Iterable 和 Iterator 类型的支持
 */
final class IteratorLoopStatus implements ILoopStatus {
    Iterator it;
    int index = 0;
    boolean hasData = false;

    public IteratorLoopStatus(Iterator it) {
        this.it = it;
    }

    @Override
    public final boolean hasNext() {
        return this.it.hasNext();
    }

    @Override
    public final Object next() {
        index++;
        if (!hasData) {
            hasData = true;
        }
        return this.it.next();
    }

    @Override
    public final int getIndex() {
        return this.index;
    }

    @Override
    public final int getDataIndex() {
        return this.index - 1;
    }

    @Override
    public final boolean isFirst() {
        return index == 1;
    }

    @Override
    public final boolean isLast() {
        return !this.it.hasNext();
    }

    @Override
    public final boolean isEven() {
        return (index & 1) != 1;
    }

    @Override
    public final boolean isOdd() {
        return (index & 1) == 1;
    }

    @Override
    public final boolean hasSize() {
        return false;
    }

    @Override
    public int getSize() {
        throw new RuntimeException("集合长度未知,请勿使用size");
    }

    @Override
    public final boolean hasData() {
        return hasData;
    }
}
