package org.beetl.core.resource;

import java.io.Reader;
import java.io.StringReader;
import java.util.HashMap;

import org.beetl.core.GroupTemplate;
import org.beetl.core.Resource;
import org.beetl.core.runtime.ResourceLoader;
import org.beetl.core.exception.BeetlException;

/**
 * 可动态存入模板的ResourceLoader
 *
 * @author wendal(wendal1985 @ gmail.com)
 */
public class MapResourceLoader extends HashMap<String, String> implements ResourceLoader<String> {

    private static final long serialVersionUID = 5361058943317379270L;

    protected boolean autoCheck;

    public boolean isModified(Resource<String> key) {
        return !autoCheck;
    }

    public void init(GroupTemplate gt) {
    }

    public String getResourceId(Resource<String> resource, String key) {
        return key;
    }

    public Resource<String> getResource(final String key) {
        return new Resource<String>(key, this) {
            public Reader openReader() {
                String val = get(key);
                if (val == null) {
                    throw new BeetlException(BeetlException.TEMPLATE_LOAD_ERROR).pushResource(this);
                }
                return new StringReader(val);
            }

            public boolean isModified() {
                return !autoCheck;
            }
        };
    }

    public boolean exist(String key) {
        return containsKey(key);
    }

    public void close() {
    }

    public void setAutoCheck(boolean autoCheck) {
        this.autoCheck = autoCheck;
    }

    @Override
    public String getInfo() {
        return "MapResourceLoader ";
    }
}
