// MIT License
//
// Copyright (c) 2026 Kaisa Reini
//
// Permission is hereby granted, free of charge, to any person obtaining a copy
// of this software and associated documentation files (the "Software"), to deal
// in the Software without restriction, including without limitation the rights
// to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
// copies of the Software, and to permit persons to whom the Software is
// furnished to do so, subject to the following conditions:
//
// The above copyright notice and this permission notice shall be included in all
// copies or substantial portions of the Software.
//
// THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
// IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
// FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
// AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
// LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
// OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
// SOFTWARE.
package fi.kaipiip.pocketltm.model

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Query
import androidx.room3.Upsert
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for ListItems in PocketDatabase
 * */
@Dao
interface ItemsDao {

    @Upsert
    suspend fun upsertItem(listItem: ListItem)
    @Delete
    suspend fun deleteItem(listItem: ListItem)
    @Query("SELECT * FROM shopping_list ORDER BY id ASC")
    fun getListItems(): Flow<List<ListItem>>
    @Query("SELECT * FROM shopping_list ORDER BY completion ASC")
    fun getListItemsSortedByCompletion(): Flow<List<ListItem>>
    @Query("SELECT * FROM shopping_list ORDER BY title ASC")
    fun getListItemsSortedByTitle(): Flow<List<ListItem>>
    @Query("UPDATE shopping_list set title = :title, completion = :completion where id = :id")
    suspend fun updateItem(id: Int?, title: String?, completion: Boolean?)
}