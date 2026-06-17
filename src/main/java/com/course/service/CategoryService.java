package com.course.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.course.entity.Category;

import java.util.List;

public interface CategoryService extends IService<Category> {

    List<Category> listAll();
}
