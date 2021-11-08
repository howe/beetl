package org.beetl.core.resourceloader;

import org.beetl.core.GroupTemplate;
import org.beetl.core.Resource;
import org.beetl.core.ResourceLoader;
import org.beetl.core.resource.StringTemplateResource;

import java.util.Map;

public class MapResourceLoader implements ResourceLoader<String> {
    Map<String, String> data;

    public MapResourceLoader(Map<String, String> data) {
        this.data = data;
    }

    @Override
    public Resource<String> getResource(String key) {
        String content = data.get(key);
        if (content == null) {
            return null;
        }
        return new StringTemplateResource(content, this);
    }

    @Override
    public boolean isModified(Resource<String> key) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public boolean exist(String key) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public void close() {
        // TODO Auto-generated method stub

    }

    @Override
    public void init(GroupTemplate gt) {
        // TODO Auto-generated method stub

    }

    @Override
    public String getResourceId(Resource<String> resource, String id) {
        return id;
    }

    @Override
    public String getInfo() {
        // TODO Auto-generated method stub
        return null;
    }

}
