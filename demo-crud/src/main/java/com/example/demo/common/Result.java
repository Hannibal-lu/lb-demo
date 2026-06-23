package com.example.demo.common;

/**
 * 【必手写】统一返回结果 —— 机试必写类，面试官很看重这个
 *
 * 口诀：私有构造 + 静态工厂 + 三个 getter
 *   - ok() / ok(data)       → code=200
 *   - fail(msg) / fail(code, msg) → 自定义错误码
 *   - 必须有 getter！否则 Jackson 序列化返回全是 null
 */
public class Result<T> {

    private Integer code;
    private String  msg;
    private T       data;

    // 【固定模板】私有构造，防止外部 new
    private Result() {}

    // ---- 成功 ----

    // 【必手写】两个 ok 方法
    public static <T> Result<T> ok() {
        return ok(null);
    }
    public static <T> Result<T> ok(T data) {
        Result<T> r = new Result<>();
        r.code = 200;
        r.msg  = "操作成功";
        r.data = data;
        return r;
    }

    // ---- 失败 ----
    // 【必手写】两个 fail 方法
    public static <T> Result<T> fail(int code, String msg) {
        Result<T> r = new Result<>();
        r.code = code;
        r.msg  = msg;
        return r;
    }
    public static <T> Result<T> fail(String msg) {
        return fail(500, msg);
    }

    // ---- getter（【易错】Jackson 序列化靠 getter，忘了写返回全 null）----
    public Integer getCode() { return code; }
    public String  getMsg()  { return msg;  }
    public T       getData() { return data; }
}
