package org.beetl.core.util;

/**
 * AB 开关
 */
public class AbSwitch {

    /** 是否移除 buffer，改为使用 TmpBufPool (可以通过修改开关值，来验证性能) */
    public static boolean sRemoveBuffer = true;

    /** 语法分析时，先使用 SSL，失败后再使用 LL */
    public static boolean sFirstUseSLL = true;

    /** 将 NoLockOutputStream 与 TmpBufPool 结合，进一步优化 */
    public static boolean sOptNoLockOs = true;
}
