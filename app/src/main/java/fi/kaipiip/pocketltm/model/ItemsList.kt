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
