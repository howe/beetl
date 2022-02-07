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
package org.beetl.core.util.obj;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 指定类包含的所有方法，并且按照方法名归类
 *
 * @author xiandafu
 */
public class ObjectInfo {
    /** 方法名与方法列表的映射 */
    Map<String, List<Method>> mNameMethodListMap = new HashMap<>();
    /** 所有方法 */
    List<Method> mMethodList = new ArrayList<>();
    /** 类 */
    Class<?> mClass;

    public ObjectInfo(Class<?> c) {
        this.mClass = c;
        init();
    }

    private void init() {
        Method[] methods = mClass.getMethods();
        for (Method method : methods) {
            if (Modifier.isPublic(method.getModifiers())) { // 仅仅获取public
                if (method.getDeclaringClass() == Object.class) {
                    continue;
                }
                String name = method.getName();
                List<Method> list = mNameMethodListMap.computeIfAbsent(name, k -> new ArrayList<>(1));
                list.add(method);
                mMethodList.add(method);
            }
        }
    }

    public List<Method> getMethodList(String name) {
        return mNameMethodListMap.get(name);
    }

    public List<Method> getMethodList() {
        return mMethodList;
    }

    public Map<String, List<Method>> getNameMethodListMap() {
        return mNameMethodListMap;
    }

}
