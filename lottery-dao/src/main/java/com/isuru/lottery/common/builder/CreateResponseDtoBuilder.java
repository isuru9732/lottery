package com.isuru.lottery.common.builder;

/**
 * Interface for building response DTOs from entities during create operations
 *
 * @param <E> Entity type
 * @param <D> Response DTO type
 */
public interface CreateResponseDtoBuilder<E, D> {

    /**
     * Builds a response DTO from an entity after create operation
     *
     * @param entity the entity to convert
     * @return the response DTO
     */
    D buildCreateResponseDto(E entity);
}