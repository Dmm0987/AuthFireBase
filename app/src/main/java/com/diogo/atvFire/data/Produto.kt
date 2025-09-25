package com.diogo.atvFire.data

import com.google.firebase.firestore.DocumentId

/**
 * Representa um produto no banco de dados.
 * @param id O ID do documento no Firestore, preenchido automaticamente.
 * @param nome O nome do produto.
 * @param quantidade A quantidade em estoque.
 * @param descricao Uma breve descrição do produto.
 */
data class Produto(
    @DocumentId val id: String = "", // Anotação para mapear o ID do documento
    val nome: String = "",
    val quantidade: Int = 0,
    val descricao: String = ""
)