package org.skypro.skyshop.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.exception.NoSuchProductException;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;

import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class BasketServiceTest {
    private BasketService basketService;
    private ProductBasket productBasketMock;
    private StorageService storageServiceMock;

    @BeforeEach
    void setUp() {
        productBasketMock = Mockito.mock(ProductBasket.class);
        storageServiceMock = Mockito.mock(StorageService.class);

        basketService = new BasketService(productBasketMock, storageServiceMock);
    }

    // Добавление несуществующего товара в корзину
    @Test
    void shouldThrowExceptionWhenProductDoesNotExist() {
        UUID fakeId = UUID.randomUUID();

        when(storageServiceMock.getProductById(fakeId)).thenReturn(Optional.empty());
        assertThrows(NoSuchProductException.class, () -> basketService.addProductById(fakeId));
        verify(productBasketMock, never()).addProduct(any(UUID.class));
    }

    //Добавление существующего товара вызывает метод addProduct у мока ProductBasket
    @Test
    void shouldCallAddProductOnBasketWhenProductExists() {
        UUID realId = UUID.randomUUID();
        Product product = new SimpleProduct("Телевизор", 45000);

        when(storageServiceMock.getProductById(realId)).thenReturn(Optional.of(product));

        basketService.addProductById(realId);

        verify(productBasketMock, times(1)).addProduct(realId);
    }

    //Метод getUserBasket возвращает пустую корзину, если ProductBasket пуст"
    @Test
    void shouldReturnEmptyUserBasketWhenProductBasketIsEmpty() {

        when(productBasketMock.getBasket()).thenReturn(Collections.emptyMap());

        UserBasket userBasket = basketService.getUserBasket();

        assertNotNull(userBasket);
        assertTrue(userBasket.getItems().isEmpty());
        assertEquals(0.0, userBasket.getTotal());
    }

    //Метод getUserBasket возвращает подходящую корзину, если в ProductBasket есть товары.
    @Test
    void shouldReturnCorrectUserBasketWithItems() {
        UUID id1 = UUID.randomUUID();
        UUID id2 = UUID.randomUUID();
        Product p1 = new SimpleProduct("Монитор", 15000);
        Product p2 = new SimpleProduct("Мышка", 3000);


        when(productBasketMock.getBasket()).thenReturn(Map.of(id1, 2, id2, 1));

        when(storageServiceMock.getProductById(id1)).thenReturn(Optional.of(p1));
        when(storageServiceMock.getProductById(id2)).thenReturn(Optional.of(p2));


        UserBasket userBasket = basketService.getUserBasket();

        assertNotNull(userBasket);
        assertEquals(2, userBasket.getItems().size());

        double expectedTotal = (15000 * 2) + (3000 * 1);
        assertEquals(expectedTotal, userBasket.getTotal());
    }


}
