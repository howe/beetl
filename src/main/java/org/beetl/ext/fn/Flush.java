package org.beetl.ext.fn;

import java.io.IOException;

import org.beetl.core.Context;
import org.beetl.core.Function;
import org.beetl.core.exception.BeetlErrorCode;
import org.beetl.core.exception.BeetlException;

public class Flush implements Function {

    @Override
    public Object call(Object[] paras, Context ctx) {
        try {
            ctx.beetlWriter.flush();
            return null;
        } catch (IOException e) {
            throw new BeetlException(BeetlErrorCode.IO.CLIENT_IO_ERROR_ERROR, e.getMessage(), e);
        }
    }

}
