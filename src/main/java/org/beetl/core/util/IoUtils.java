package org.beetl.core.util;

import java.io.Closeable;
import java.io.IOException;

/**
 * IO操作工具类
 */
public class IoUtils {

    /**
     * 安全关闭
     */
    public static void closeSafely(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException ignored) {
            }
        }
    }
}
