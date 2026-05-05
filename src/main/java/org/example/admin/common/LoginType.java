package org.example.admin.common;

public enum LoginType {

    CAAS("caas", "扫码登录"),
    PASSWORD("password", "密码登录"),
    OTHER("other", "其他方式");

    private final String code;
    private final String desc;

    LoginType(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
