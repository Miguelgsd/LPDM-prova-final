package com.example.listadecompras

fun mensagemDoContador(quantidade: Int): String{
    return when(quantidade){
        0 -> "Sua lista está vazia"
        1 -> "1 item na lista"
        else -> "$quantidade itens na lista"
    }
}