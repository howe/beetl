package org.beetl.core.impl.resource;

import java.io.Reader;
import java.io.StringReader;
import java.util.HashMap;

import org.beetl.core.GroupTemplate;
import org.beetl.core.Resource;
import org.beetl.core.exception.BeetlErrorCode;
import org.beetl.core.runtime.IResourceLoader;
import org.beetl.core.exception.BeetlException;

/**
 * 可动态存入模板的ResourceLoader
 *
 * @author wendal(wendal1985 @ gmail.com)
 */
public class MapResourceLoader extends HashMap<String, String> implements IResourceLoader<String> {

    private static final long serialVersionUID = 5361058943317379270L;

    protected boolean autoCheck;

    @Override
    public boolean isModified(Resource key) {
        return !autoCheck;
    }

    @Override
    public void init(GroupTemplate gt) {
    }

    @Override
    public String getResourceId(Resource resource, String key) {
        return key;
    }

    @Override
    public Resource getResource(final String key) {
        return new Resource(key, this) {
            @Override
            public Reader openReader() {
                String val = get(key);
                if (val == null) {
                    throw new BeetlException(BeetlErrorCode.Template.TEMPLATE_LOAD_ERROR).pushResource(this);
                }
                return new StringReader(val);
            }

            @Override
            public boolean isModified() {
                return !autoCheck;
            }
        };
    }

    @Override
    public boolean exist(String key) {
        return containsKey(key);
    }

    @Override
    public void close() {
    }

    @Override
    public String getInfo() {
        return "MapResourceLoader ";
    }
}
