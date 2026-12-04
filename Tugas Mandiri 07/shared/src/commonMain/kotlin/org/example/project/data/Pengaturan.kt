package org.example.project.data

import id.ac.itera.laporkampus.db.LaporKampusDb
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

const val TEMA_GELAP = "tema_gelap"

class Pengaturan(private val db: LaporKampusDb) {
    val temaGelap: Flow<Boolean> =
        db.preferensiQueries.ambilNilai(TEMA_GELAP)
            .asFlowBoolean(false)

    suspend fun ubahTema(gelap: Boolean) = withContext(Dispatchers.Default) {
        db.preferensiQueries.simpanNilai(TEMA_GELAP, gelap.toString())
    }
}

private fun app.cash.sqldelight.Query<String>.asFlowBoolean(
    default: Boolean
): Flow<Boolean> = kotlinx.coroutines.flow.flow {
    emit(executeAsOneOrNull()?.toBooleanStrictOrNull() ?: default)
}
