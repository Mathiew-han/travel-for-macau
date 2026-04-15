package ${packageName}.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import ${packageName}.common.ErrorCode;
import ${packageName}.constant.CommonConstant;
import ${packageName}.exception.BusinessException;
import ${packageName}.model.dto.${dataKey}.${upperDataKey}QueryRequest;
import ${packageName}.model.entity.${upperDataKey};
import ${packageName}.model.vo.${upperDataKey}VO;
import ${packageName}.service.${upperDataKey}Service;
import ${packageName}.mapper.${upperDataKey}Mapper;
import ${packageName}.utils.SqlUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ${upperDataKey}ServiceImpl extends ServiceImpl<${upperDataKey}Mapper, ${upperDataKey}> implements ${upperDataKey}Service {

    @Override
    public ${upperDataKey}VO get${upperDataKey}VO(${upperDataKey} ${dataKey}, HttpServletRequest request) {
        if (${dataKey} == null) {
            return null;
        }
        ${upperDataKey}VO ${dataKey}VO = new ${upperDataKey}VO();
        BeanUtils.copyProperties(${dataKey}, ${dataKey}VO);
        return ${dataKey}VO;
    }

    @Override
    public Page<${upperDataKey}VO> get${upperDataKey}VOPage(Page<${upperDataKey}> ${dataKey}Page, HttpServletRequest request) {
        // 将 ${upperDataKey} 对象转换为 ${upperDataKey}VO 对象
        List<${upperDataKey}VO> ${dataKey}VOList = ${dataKey}Page.getRecords().stream()
                .map(${dataKey} -> get${upperDataKey}VO(${dataKey}, request))
                .collect(Collectors.toList());
        // 创建一个新的 Page<${upperDataKey}VO> 对象，并设置分页信息
        Page<${upperDataKey}VO> ${dataKey}VOPage = new Page<>();
            ${dataKey}VOPage.setRecords(${dataKey}VOList); // 设置转换后的记录列表
            ${dataKey}VOPage.setTotal(${dataKey}Page.getTotal()); // 设置总记录数
            ${dataKey}VOPage.setSize(${dataKey}Page.getSize()); // 设置每页大小
            ${dataKey}VOPage.setCurrent(${dataKey}Page.getCurrent()); // 设置当前页码
            ${dataKey}VOPage.setPages(${dataKey}Page.getPages()); // 设置总页数

        return ${dataKey}VOPage;
    }

    @Override
    public Wrapper<${upperDataKey}> getQueryWrapper(${upperDataKey}QueryRequest ${dataKey}QueryRequest) {
        if (${dataKey}QueryRequest == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "请求参数为空");
        }
        Long id = ${dataKey}QueryRequest.getId();
        String sortField = ${dataKey}QueryRequest.getSortField();
        String sortOrder = ${dataKey}QueryRequest.getSortOrder();
        QueryWrapper<${upperDataKey}> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq(id != null, "id", id);
        queryWrapper.orderBy(SqlUtils.validSortField(sortField), sortOrder.equals(CommonConstant.SORT_ORDER_ASC), sortField);
        return queryWrapper;
    }
}