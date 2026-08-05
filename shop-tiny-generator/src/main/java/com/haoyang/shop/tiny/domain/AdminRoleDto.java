package com.haoyang.shop.tiny.domain;

import com.haoyang.shop.tiny.mbg.model.UmsAdmin;
import com.haoyang.shop.tiny.mbg.model.UmsRole;

import java.util.List;

/**
 * Created by macro on 2020/12/9.
 */
public class AdminRoleDto extends UmsAdmin {

    private List<UmsRole> roleList;

    public List<UmsRole> getRoleList() {
        return roleList;
    }

    public void setRoleList(List<UmsRole> roleList) {
        this.roleList = roleList;
    }
}
