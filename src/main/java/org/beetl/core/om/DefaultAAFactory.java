/*
[The "BSD license"]
Copyright (c) 2011-2020  闲大赋 (李家智)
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
package org.beetl.core.om;

import java.util.*;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * 为一个特定类的方法生成AttributeAccess，如果类是
 * <ul>
 * <li>Map,则生成MapAA</li>
 * <li>List,则生成ListAA</li>
 * <li>数组,则生成ArrayAA</li>
 * <li>普通PoJo对象,</li>
 * </ul>
 *
 * @author xiandafu
 */
public class DefaultAAFactory {
    /** List 类型 */
    protected ListAA mListAA = new ListAA();
    /** Map 类型的实现 */
    protected MapAA mMapAA = new MapAA();
    /** 数组类型的实现 */
    protected ArrayAA mArrayAA = new ArrayAA();
    /** Map实体类型的实现 */
    protected MapEntryAA mMapEntryAA = new MapEntryAA();

    /** [Class] 为 key，[获取对象的属性的值的方法]为 value 的映射 */
    protected Map<Class<?>, AttributeAccess> mClassAAMap;

    /**
     * 构造方法
     */
    public DefaultAAFactory() {
        mClassAAMap = new ConcurrentHashMap<>();
        Map<Class<?>, AttributeAccess> classAAMap = mClassAAMap;

        MapAA mapAA = mMapAA;
        classAAMap.put(HashMap.class, mapAA);
        classAAMap.put(TreeMap.class, mapAA);
        classAAMap.put(ConcurrentSkipListMap.class, mapAA);
        classAAMap.put(ConcurrentHashMap.class, mapAA);
        classAAMap.put(LinkedHashMap.class, mapAA);

        ListAA listAA = mListAA;
        classAAMap.put(ArrayList.class, listAA);
        classAAMap.put(LinkedList.class, listAA);
        classAAMap.put(CopyOnWriteArrayList.class, listAA);

        classAAMap.put(Entry.class, mMapEntryAA);
    }

    /**
     * 返回一个获取对象的属性的值的方法
     *
     * @param type 类型
     * @return 获取对象的属性的值的方法
     */
    public AttributeAccess buildFiledAccessor(Class<?> type) {
        Map<Class<?>, AttributeAccess> cache = mClassAAMap;
        AttributeAccess result = cache.get(type);
        if (result != null) { // 命中缓存
            return result;
        }

        // 类型匹配
        if (type.isArray()) {
            result = mArrayAA;
        } else if (Map.class.isAssignableFrom(type)) {
            result = mMapAA;
        } else if (List.class.isAssignableFrom(type)) {
            result = mListAA;
        } else if (Map.Entry.class.isAssignableFrom(type)) {
            result = mMapEntryAA;
        } else {
            result = createBean(type);
        }
        cache.put(type, result);
        return result;
    }

    /**
     * 可以替换成自己的实现，比如，允许属性上增加注解来设定返回的属性值
     *
     * @param type 类型
     * @return 封装了一个获取对象的属性的值的方法
     */
    protected AttributeAccess createBean(Class<?> type) {
        return ReflectBeanAA.INSTANCE;
    }

    // ———————————————————————— getter & setter ——————————————————————

    public ListAA getListAA() {
        return mListAA;
    }

    public void setListAA(ListAA listAA) {
        mListAA = listAA;
    }
}
