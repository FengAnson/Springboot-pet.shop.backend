package com.swykc.psw.controller.admin;

import com.swykc.psw.dto.Request.TypeRequest;
import com.swykc.psw.entity.Type;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.http.JsonResponse;
import com.swykc.psw.model.PageVo;
import com.swykc.psw.repositories.TypeRepository;
import com.swykc.psw.service.TypeService;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class TypeListController {

    private final TypeRepository typeRepository;

    private final TypeService typeService;

    @GetMapping("/typeList")
    public JsonResponse<PageVo<Type>> getTypeList(
            @RequestParam(name = "pageNum", defaultValue = "0") int pageNum,
            @RequestParam(name = "pageSize", defaultValue = "6") int pageSize,
            @ModelAttribute Type type ){
        PageRequest pageRequest = PageRequest.of(pageNum, pageSize);

        Specification<Type> specification = (root, query, builder) -> {
            Predicate predicate = builder.conjunction();
            if (type.getTypeFeature() != null) { predicate = builder.and(predicate, builder.like(root.get("typeFeature"), "%" + type.getTypeFeature() + "%"));}
            return predicate;
        };

        return JsonResponse.success(PageVo.from(typeRepository.findAll(specification, pageRequest)));
    }

    @GetMapping("/type/{id}")
    public JsonResponse<Type> getType(@PathVariable Long id){
        Type dbType = typeRepository.findById(id)
                .orElseThrow(() -> new ConditionException("类型不存在"));
        return JsonResponse.success(dbType);
    }

    @PostMapping("/type")
    public JsonResponse<Type> createType(@RequestBody TypeRequest typeRequest){
        return JsonResponse.success(typeService.createType(typeRequest));
    }

    @PutMapping("/type/{id}")
    public JsonResponse<Type> updateType(@PathVariable Long id, @RequestBody TypeRequest typeRequest){
        return JsonResponse.success(typeService.updateType(id, typeRequest));
    }

    @DeleteMapping("/type/{id}")
    public JsonResponse<?> deleteType(@PathVariable Long id){
        typeRepository.findById(id)
                .orElseThrow(() -> new ConditionException("类型不存在"));
        typeRepository.deleteById(id);
        return JsonResponse.success();
    }

    @GetMapping("/allTypeList")
    public JsonResponse<List<Type>> getAllTypeList(){
        return JsonResponse.success(typeRepository.findAll());
    }

}
