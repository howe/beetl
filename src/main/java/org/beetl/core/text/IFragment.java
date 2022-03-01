package org.beetl.core.text;

/**
 * 片段
 */
public interface IFragment {

    String RIGHT_END = "~>";
    String PS_START_1 = "<~";
    String PS_START_2 = "<#";
    String TEXT_START = "<^";

    /**
     * 片段在第二次解析后的状态
     */
    enum Status {
        NORMAL, DEL, MERGE
    }

    /**
     * 获取脚本内容
     *
     * @return 脚本内容
     */
    StringBuilder getScript();

    /**
     * 消费并返回下一条规则
     *
     * @return 下一条规则
     */
    IFragment consumeAndReturnNext();

    /**
     * 获取结束行号
     *
     * @return 结束行号
     */
    int getEndLine();

    /**
     * 获取开始行号
     *
     * @return 开始行号
     */
    int getStartLine();

    /**
     * 获取状态
     *
     * @return 状态
     */
    Status getStatus();

    /**
     * 设置状态
     *
     * @param status 新的状态
     */
    void setStatus(Status status);

}
