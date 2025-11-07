package org.beetl.core.util;

public class JavaVersion {
	public static final int JAVA_MAJOR_VERSION;
	static {
		int majorVersion;
		try {
			String version = System.getProperty("java.specification.version");
			if (version.startsWith("1.")) {
				version = version.substring(2);
			}
			majorVersion = Integer.parseInt(version);
		} catch (Throwable ignored) {
			majorVersion = 8;
		}
		JAVA_MAJOR_VERSION = majorVersion;
	}
	public static boolean supportRecord(){
		return JAVA_MAJOR_VERSION>=16;
	}
}
