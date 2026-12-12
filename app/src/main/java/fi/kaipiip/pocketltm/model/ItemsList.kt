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
package fi.kaipiip.pocketltm.model;

/**
 * Simple List for List Items
 * */
object ItemsList {
    /*----------------Attributes-----------------------------------------------------------------*/
    private var title: String = ""
    private val itemList = mutableListOf<ListItem>()

    /*----------------Getters--------------------------------------------------------------------*/
    fun getTitle(): String{
        return this.title
    }

    fun getItems(): List<ListItem>{
        return itemList.toList()
    }

    fun getItem(index: Int): ListItem {
        return itemList[index]
    }

    /*----------------Setters--------------------------------------------------------------------*/
    private fun setTitle(title: String){
        this.title = title
    }

    /**
     * Function sets given String as a title to this List
     * */
    fun giveListTitle(title: String){
        if(title.isNotBlank()){
            setTitle(title)
        }
    }

    /**
     * Sets given list of ListItems to this object's list.
     * Used by Jackson Library.
     * */
    fun setItems(list: List<ListItem>){
        if(list.isNotEmpty()){
            itemList.addAll(list)
        }
    }

    /*----------------Others---------------------------------------------------------------------*/
    fun addItem(listItem: ListItem){
        if (listItem.title.isNotBlank()) {
            itemList.add(listItem)
        }
    }

    fun removeItem(listItem: ListItem){
        itemList.remove(listItem)
    }
}
