package com.example.student.management.specification;

import com.example.student.management.Criteria.StudentCriteria;
import com.example.student.management.entity.studentEntity;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class StudentSpecification {

    public Specification<studentEntity> findByCriteria(StudentCriteria criteria) {

        Specification<studentEntity> spec =
                (root, query, cb) -> cb.conjunction();

        if (criteria != null) {

            if (criteria.getName() != null) {
                spec = spec.and((root, query, cb) ->
                        cb.like(cb.lower(root.get("name")),
                                "%" + criteria.getName().toLowerCase() + "%"));
            }

            if (criteria.getGender() != null) {
                spec = spec.and((root, query, cb) ->
                        cb.equal(root.get("gender"), criteria.getGender()));
            }

            if (criteria.getAge() != null) {
                spec = spec.and((root, query, cb) ->
                        cb.equal(root.get("age"), criteria.getAge()));
            }
        }

        return spec;
    }
}
