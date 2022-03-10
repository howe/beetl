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
package org.beetl.ext.resource;

import org.beetl.core.GroupTemplate;
import org.beetl.core.Resource;
import org.beetl.core.config.BeetlConfig;
import org.beetl.core.runtime.ResourceLoader;
import org.beetl.core.impl.function.FileFunctionWrapper;
import org.beetl.core.util.misc.BeetlUtil;
import org.beetl.core.util.misc.SystemUtils;

import java.io.File;
import java.util.Map;

/**
 * 文件模板加载器
 *
 * @author xiandafu
 */
public class FileResourceLoader implements ResourceLoader<String>, BeetlConfig {

    String root;
    String charset = "UTF-8";
    boolean autoCheck = false;
    String functionRoot = "funtion";
    String functionSuffix = "fn";
    GroupTemplate gt = null;

    public FileResourceLoader() {
        this.root = SystemUtils.USER_DIR;
    }

    public FileResourceLoader(String root) {
        this.root = root;
    }

    public FileResourceLoader(String root, String charset) {
        this.root = root;
        this.charset = charset;
    }

    @Override
    public Resource<String> getResource(String key) {
        File file = new File(root, key);
        Resource<String> resource = new FileResource(file, key, this);
        resource.setResourceLoader(this);
        return resource;

    }

    @Override
    public void close() {
        // TODO Auto-generated method stub

    }

    @Override
    public boolean isModified(Resource<String> key) {
        return autoCheck && key.isModified();
    }

    public boolean isAutoCheck() {
        return autoCheck;
    }

    public void setAutoCheck(boolean autoCheck) {
        this.autoCheck = autoCheck;
    }

    public String getRoot() {
        return root;
    }

    public void setRoot(String root) {
        this.root = root;
    }

    public String getCharset() {
        return charset;
    }

    public void setCharset(String charset) {
        this.charset = charset;
    }

    @Override
    public void init(GroupTemplate gt) {
        Map<String, String> resourceMap = gt.getConf().getResourceMap();
        String resourceRoot = resourceMap.get(PropertiesKey.KEY_RESOURCE_ROOT);
        if (resourceRoot != null) {
            File test = new File(root, resourceRoot);
            this.root = test.toString();
        }

        if (this.charset == null) {
            this.charset = resourceMap.get(PropertiesKey.KEY_RESOURCE_CHARSET);
        }
        this.functionSuffix = resourceMap.get(PropertiesKey.KEY_RESOURCE_FUNCTION_SUFFIX);
        this.autoCheck = Boolean.parseBoolean(resourceMap.get(PropertiesKey.KEY_RESOURCE_AUTO_CHECK));
        this.functionRoot = resourceMap.get(PropertiesKey.KEY_RESOURCE_FUNCTION_ROOT);
        File root = new File(this.root, this.functionRoot);
        this.gt = gt;
        if (root.exists()) {
            String ns = "";
            String path = "/".concat(this.functionRoot).concat("/");
            autoFileFunctionRegister(gt, root, ns, path, this.functionSuffix);
        }

    }

    public static void autoFileFunctionRegister(GroupTemplate gt, File funtionRoot, String ns, String path, String functionSuffix) {
        File[] files = funtionRoot.listFiles();
        for (File f : files) {
            if (f.isDirectory()) {
                autoFileFunctionRegister(gt, f, f.getName().concat("."), path.concat(f.getName()).concat("/"), functionSuffix);
            } else if (f.getName().endsWith(functionSuffix)) {
                String resourceId = path + f.getName();
                String fileName = f.getName();
                fileName = fileName.substring(0, (fileName.length() - functionSuffix.length() - 1));
                String functionName = ns.concat(fileName);
                gt.registerFunction(functionName, new FileFunctionWrapper(resourceId));
            }
        }
    }

    @Override
    public boolean exist(String key) {
        // TODO Auto-generated method stub
        return new File(root, key).exists();
    }

    @Override
    public String getResourceId(Resource<String> resource, String id) {
        return resource == null ? id : BeetlUtil.getRelPath(resource.getId().toString(), id);
    }

    @Override
    public String getInfo() {
        // TODO Auto-generated method stub
        return "FileResourceLoader,Root=" + this.root;
    }

}
