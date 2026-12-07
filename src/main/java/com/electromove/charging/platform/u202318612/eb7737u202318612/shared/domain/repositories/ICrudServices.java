package com.electromove.charging.platform.u202318612.eb7737u202318612.shared.domain.repositories;

import java.util.List;
import java.util.Optional;

public interface ICrudServices<T, ID> {
    List<T> findAll();
    T save(T entity);
    T update(T entity);
    Optional<T> findById(ID id);
    void deleteById(ID id);
}
