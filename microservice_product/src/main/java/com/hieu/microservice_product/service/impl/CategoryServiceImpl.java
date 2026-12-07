package com.hieu.microservice_product.service.impl;

import com.hieu.microservice_product.dto.request.CreateCategoryReq;
import com.hieu.microservice_product.dto.request.UpdateCategoryReq;
import com.hieu.microservice_product.dto.res.CategoryRes;
import com.hieu.microservice_product.entity.Category;
import com.hieu.microservice_product.exception.ApplicationException;
import com.hieu.microservice_product.exception.ErrorCode;
import com.hieu.microservice_product.mapper.CategoryMapper;
import com.hieu.microservice_product.repository.CategoryRepository;
import com.hieu.microservice_product.repository.ProductRepository;
import com.hieu.microservice_product.service.CategoryService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final CategoryMapper categoryMapper;

    @Override
    @Transactional
    public CategoryRes create(CreateCategoryReq req) {
        if (categoryRepository.existsByNameIgnoreCase(req.getName())) {
            throw new ApplicationException(ErrorCode.CATEGORY_EXISTS);
        }
        validateParent(req.getParentId(), null);

        Category saved = categoryRepository.save(categoryMapper.fromCreate(req));
        return categoryMapper.toRes(saved);
    }

    @Override
    public List<CategoryRes> getAll() {

        List<Category> categories = categoryRepository.findAll(Sort.by(Sort.Direction.ASC, "name"));

        List<CategoryRes> categoryResponses = new ArrayList<>();
        for (Category category : categories) {
            CategoryRes categoryRes = categoryMapper.toRes(category);
            categoryResponses.add(categoryRes);
        }

        return categoryResponses;
    }

    @Override
    public CategoryRes getById(String id) {
        return categoryMapper.toRes(findOrThrow(id));
    }


    @Override
    @Transactional
    public CategoryRes update(String id, UpdateCategoryReq req) {
        Category category = findOrThrow(id);
        if (categoryRepository.existsByNameIgnoreCaseAndIdNot(req.getName(), id)) {
            throw new ApplicationException(ErrorCode.CATEGORY_EXISTS);
        }
        validateParent(req.getParentId(), id);

        categoryMapper.update(req, category);
        return categoryMapper.toRes(category);
    }

    @Override
    public void delete(String id) {
        Category category = findOrThrow(id);
        if (categoryRepository.existsByParentId(id) || productRepository.existsByCategoryId(id))
            throw new ApplicationException(ErrorCode.CATEGORY_IN_USE);
        category.setIsDeleted(true);
    }

    private void validateParent(String parentId, String selfId) {
        if (parentId == null) return;
        if (parentId.equals(selfId))
            throw new ApplicationException(ErrorCode.CATEGORY_INVALID_PARENT);
        if (!categoryRepository.existsById(parentId))
            throw new ApplicationException(ErrorCode.CATEGORY_NOT_FOUND);
    }

    private Category findOrThrow(String id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ApplicationException(ErrorCode.CATEGORY_NOT_FOUND));
    }
}
