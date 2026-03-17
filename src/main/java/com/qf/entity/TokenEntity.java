package com.qf.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import com.baomidou.mybatisplus.enums.IdType;

import java.util.Date;

@TableName("token")
public class TokenEntity {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userid;
    private String username;
    private String tablename;
    private String role;
    private String token;
    private Date expiratedtime;

    public TokenEntity() {
    }

    public TokenEntity( Long userid, String username, String tablename, String role, String token, Date expiratedtime) {
        this.userid = userid;
        this.username = username;
        this.tablename = tablename;
        this.role = role;
        this.token = token;
        this.expiratedtime = expiratedtime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserid() {
        return userid;
    }

    public void setUserid(Long userid) {
        this.userid = userid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getTablename() {
        return tablename;
    }

    public void setTablename(String tablename) {
        this.tablename = tablename;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Date getExpiratedtime() {
        return expiratedtime;
    }

    public void setExpiratedtime(Date expiratedtime) {
        this.expiratedtime = expiratedtime;
    }

    @Override
    public String toString() {
        return "TokenEntity{" +
                "id=" + id +
                ", userid=" + userid +
                ", username='" + username + '\'' +
                ", tablename='" + tablename + '\'' +
                ", role='" + role + '\'' +
                ", token='" + token + '\'' +
                ", expiratedtime=" + expiratedtime +
                '}';
    }
}
