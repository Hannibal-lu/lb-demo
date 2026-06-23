package com.example.demo.dto;

/**
 * 【必手写】分页 + 条件查询参数
 *
 * 注意：pageNum 和 pageSize 给默认值，防止前端不传时 NPE
 */
public class UserQuery {

    // 【必手写】分页参数 + 默认值
    private Integer pageNum  = 1;
    private Integer pageSize = 10;

    // 【必手写】查询条件字段 —— 对应前端可能传的筛选条件
    private String  username;
    private String  realName;
    private String  phone;
    private Integer gender;
    private Integer status;

    // ========== getter / setter（【必手写】）==========

    public Integer getPageNum()  { return pageNum;  }
    public void setPageNum(Integer pageNum) { this.pageNum = pageNum; }

    public Integer getPageSize() { return pageSize; }
    public void setPageSize(Integer pageSize) { this.pageSize = pageSize; }

    public String getUsername()  { return username;  }
    public void setUsername(String username) { this.username = username; }

    public String getRealName()  { return realName;  }
    public void setRealName(String realName) { this.realName = realName; }

    public String getPhone()     { return phone;     }
    public void setPhone(String phone) { this.phone = phone; }

    public Integer getGender()   { return gender;   }
    public void setGender(Integer gender) { this.gender = gender; }

    public Integer getStatus()   { return status;   }
    public void setStatus(Integer status) { this.status = status; }
}
