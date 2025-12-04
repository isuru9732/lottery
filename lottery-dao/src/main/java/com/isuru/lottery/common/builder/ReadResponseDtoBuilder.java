package com.isuru.lottery.common.builder;

/**
 * Interface for building response DTOs from entities during read operations
 *
 * @param <E> Entity type
 * @param <D> Response DTO type
 */
public interface ReadResponseDtoBuilder<E, D> {

    /**
     * Builds a response DTO from an entity during read operation
     *
     * @param entity the entity to convert
     * @return the response DTO
     */
    D buildReadResponseDto(E entity);
}