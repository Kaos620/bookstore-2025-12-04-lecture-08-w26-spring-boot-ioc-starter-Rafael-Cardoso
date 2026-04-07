package csd214.app.repositories;

import csd214.app.entities.ProductEntity;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

// @Repository tells Spring's IoC container to manage this bean
@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
// Spring Data JPA automatically provides:
// save(), findById(), findAll(), deleteById(), count(), deleteAll()

    default List<ProductEntity> findByPriceLessThan(double price){
        return List.of();
    };

    default List<ProductEntity> findByNameContainingIgnoreCase(String name){
        return List.of();
    };

    @Override
    default Optional<ProductEntity> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    default long count() {
        return 0;
    }

    @Override
    default <S extends ProductEntity> S save(S entity) {
        return null;
    }

    @Override
    default void deleteById(Long aLong) {

    }

    @Override
    default void deleteAll() {

    }

    @Override
    default List<ProductEntity> findAll(Sort sort) {
        return List.of();
    }

}