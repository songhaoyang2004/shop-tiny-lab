package com.haoyang.shop.tiny.domain;

import com.haoyang.shop.tiny.mbg.model.UmsResource;
import com.haoyang.shop.tiny.mbg.model.UmsResourceCategory;

/**
 * Created by macro on 2020/12/9.
 */
public class ResourceWithCateDto extends UmsResource {
    private UmsResourceCategory resourceCategory;

    public UmsResourceCategory getResourceCategory() {
        return resourceCategory;
    }

    public void setResourceCategory(UmsResourceCategory resourceCategory) {
        this.resourceCategory = resourceCategory;
    }
}
