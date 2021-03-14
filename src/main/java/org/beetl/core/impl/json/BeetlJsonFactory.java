package org.beetl.core.impl.json;

import org.beetl.android.util.Log;
import org.beetl.core.runtime.BeetlRuntime;
import org.beetl.core.runtime.IJsonTool;

/**
 * 用于加载 JSON 序列化工具的工厂类 预置 {@link JacksonTool} 和 {@link FastJsonTool}
 */
public class BeetlJsonFactory {

    /** Debug flag */
    private static final boolean DEBUG = BeetlRuntime.getConfigManager().isDebug();
    /** Log TAG */
    private static final String TAG = "BeetlJsonFactory";

    /** JSON 序列化工具的实例 */
    static IJsonTool sTool = null;

    static {
        try {
            sTool = new JacksonTool();
        } catch (Throwable ex) { // 类不加载
            if (DEBUG) {
                Log.d(TAG, "JacksonTool 实例化异常\n" + ex);
            }
        }
        if (sTool == null) {
            try {
                sTool = new FastJsonTool();
            } catch (Throwable ex) { // 类不加载
                if (DEBUG) {
                    Log.d(TAG, "FastJsonTool 实例化异常\n" + ex);
                }
            }
        }

        if (sTool == null) {
            throw new IllegalStateException("沒有对应的jackson或者fastjson库");
        }

    }

    /**
     * 调用该方法后会对 BeetlJsonFactory 进行初始化
     *
     * @return IJsonTool 的实例
     */
    public static IJsonTool get() {
        return sTool;
    }
}
