package com.example.listadecompras

import org.junit.Assert.assertEquals
import org.junit.Test

class ContadorTest {

    @Test
    fun listaVazia() {
        assertEquals("Sua lista está vazia", mensagemDoContador(0))
    }

    @Test
    fun umItem() {
        assertEquals("1 item na lista", mensagemDoContador(1))
    }

    @Test
    fun variosItens() {
        assertEquals("3 itens na lista", mensagemDoContador(3))
    }
}