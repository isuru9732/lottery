package com.isuru.lottery.common.builder;

/**
 * Interface for building response DTOs from entities during update operations
 *
 * @param <E> Entity type
 * @param <D> Response DTO type
 */
public interface UpdateResponseDtoBuilder<E, D> {

    /**
     * Builds a response DTO from an entity after update operation
     *
     * @param entity the entity to convert
     * @return the response DTO
     */
    D buildUpdateResponseDto(E entity);
}