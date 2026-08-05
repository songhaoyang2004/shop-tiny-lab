package com.haoyang.shop.tiny.dao;

import com.haoyang.shop.tiny.domain.AdminRoleDto;
import com.haoyang.shop.tiny.domain.ResourceWithCateDto;
import com.haoyang.shop.tiny.domain.RoleStatDto;
import com.haoyang.shop.tiny.mbg.model.UmsAdmin;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @auther macrozheng
 * @description UmsAdmin自定义Dao
 * @date 2022/11/22
 * @github https://github.com/macrozheng
 */
public interface UmsAdminDao {

    List<RoleStatDto> groupList();

    AdminRoleDto selectWithRoleList(@Param("id") Long id);

    List<UmsAdmin> subList(@Param("roleId") Long roleId);

    ResourceWithCateDto selectResourceWithCate(@Param("id")Long id);
}
