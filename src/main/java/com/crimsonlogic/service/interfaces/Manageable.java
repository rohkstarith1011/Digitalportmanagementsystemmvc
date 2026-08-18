package com.crimsonlogic.service.interfaces;

import java.util.List;

/**
 * Defines generic CRUD operations that can be reused by
 * different service management implementations.
 *
 * @param <T> entity type managed by the service
 * @param <ID> identifier type of the entity
 */
public interface Manageable<T, ID> {

    /**
     * Creates and persists the supplied entity.
     *
     * @param entity entity to be created
     * @return created entity
     */
    T createEntity(T entity);

    /**
     * Updates and persists the supplied entity.
     *
     * @param entity entity containing the updated information
     * @return updated entity
     */
    T updateEntity(T entity);

    /**
     * Deletes an entity using its identifier.
     *
     * @param id identifier of the entity to delete
     * @return true if the entity is successfully deleted;
     *         otherwise false
     */
    boolean deleteEntity(ID id);

    /**
     * Retrieves an entity using its identifier.
     *
     * @param id identifier of the entity to retrieve
     * @return matching entity, or null if the entity is not found
     */
    T viewEntityById(ID id);

    /**
     * Retrieves all entities managed by the service.
     *
     * @return list containing all managed entities
     */
    List<T> viewAllEntities();
}