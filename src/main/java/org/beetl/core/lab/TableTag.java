package org.beetl.core.lab;

import org.beetl.core.tag.Tag;

public class TableTag extends Tag {
    @Override
    public void render() {
        this.doBodyRender();
    }
}
