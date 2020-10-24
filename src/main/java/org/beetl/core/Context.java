/*
 [The "BSD license"]
 Copyright (c) 2011-2019  闲大赋 (李家智)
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
package org.beetl.core;

import java.util.HashMap;
import java.util.Map;

import org.beetl.core.tag.Tag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Range;

/**
 * 模板渲染的Context
 *
 * @author xiandafu
 */
public class Context {
    /** $page */
    private static final String VAR_KEY_PAGE = "$page";
    /** $parentTag */
    private static final String VAR_KEY_PARENT_TAG = "$parentTag";

    /** 获取不到变量时，提供的空对象 */
    public static final Object EMPTY_VAR_VALUE = new Object();

    /** 模板组 */
    public GroupTemplate groupTemplate;
    /** 一个字符和字节的buffer */
    public ContextBuffer localBuffer;

    /** 采用的输出流 */
    public ByteWriter byteWriter;
    /** 当前模板 */
    public Template template;
    /** 全局变量 */
    public Map<String, Object> globalVar = new HashMap<>();
    /** 输出模式 */
    public boolean byteOutputMode;
    /** 当前会话相关变量全局变量和临时变量都放在数组里，全局变量放在前面，Beetl并没有使用Map来存放变量名和值，为了提高性能 */
    public Object[] vars;
    /** 这些变量来自于ProgramMeta，模板的静态文本，TODO：能否改成SoftRefernce，避免占用较大内存？或者采用其他机制 */
    public Object[] staticTextArray;
    /** 临时变量开始计数的位置 */
    public int tempVarStartIndex;
    /** 0 正常语句，继续执行，1 continue，2 break，3 return； */
    public short gotoFlag;
    /** 是否已经初始化 */
    public boolean initialized;
    /** 当前所有变量是否都是安全输出 */
    public boolean safeOutput;

    /**
     * 构造方法
     *
     * @param groupTemplate 组模板
     */
    protected Context(@NotNull GroupTemplate groupTemplate) {
        this.groupTemplate = groupTemplate;
        this.localBuffer = groupTemplate.buffers.getContextLocalBuffer();
    }

    /**
     * 构造方法
     *
     * @param groupTemplate     组模板
     * @param buffer 上下文缓存
     */
    protected Context(@NotNull GroupTemplate groupTemplate, @NotNull ContextBuffer buffer) {
        this.groupTemplate = groupTemplate;
        this.localBuffer = buffer;
    }

    /**
     * 判断全局变量是否存在
     *
     * @return true表示存在，false表示不存在
     */
    protected boolean varExist(@Range(from = 0, to = Integer.MAX_VALUE) int varIndex) {
        return tempVarStartIndex <= varIndex || vars[varIndex] != EMPTY_VAR_VALUE;
    }

    /**
     * 设置全局变量
     */
    public void setGlobal(String key, Object value) {
        globalVar.put(key, value);
    }

    /**
     * 得到全局变量
     *
     * @return 全局变量的值
     */
    @Nullable
    public Object getGlobal(@NotNull String key) {
        return globalVar.get(key);
    }

    /**
     * 获取资源ID
     *
     * @return 当前所处资源的ID
     */
    public Object getResourceId() {
        return getResource().getId();
    }

    /**
     * 当前处于哪个Resource
     *
     * @return 当前所处的资源
     */
    public Resource getResource() {
        return this.template.program.res;
    }

    /**
     * 设置当前标签
     *
     * @param tag 标签
     */
    public void setCurrentTag(@NotNull Tag tag) {
        Map map = (Map) getGlobal(VAR_KEY_PAGE);
        if (map == null) {
            map = new HashMap<>();
            this.setGlobal(VAR_KEY_PAGE, map);
        }
        map.put(VAR_KEY_PARENT_TAG, tag);
    }

    /**
     * 获取当前标记
     *
     * @return 如果获取不到，则返回null
     */
    @Nullable
    public Tag getCurrentTag() {
        Map map = (Map) getGlobal(VAR_KEY_PAGE);
        return map == null ? null : (Tag) map.get(VAR_KEY_PARENT_TAG);
    }

    /**
     * 渲染结束时执行的操作
     */
    public void destroy() {
        this.groupTemplate.buffers.putContextLocalBuffer(localBuffer);
    }

    /**
     * 渲染完成时执行的操作
     */
    public void completed() {
    }
}
