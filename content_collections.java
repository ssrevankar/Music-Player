import java.util.LinkedList;

public abstract class content_collections implements Comparable <Content>{
    //title_member_variable
    protected String m_content_collection_title;
    static int items_in_collection;

    //defaults
    public content_collections(){
            m_content_collection_title = "";

    }

   

    public content_collections(LinkedList<Content> playlist_content, String m_content_collection_title,
            int items_in_collection) {
        this.m_content_collection_title = m_content_collection_title;
    }

    //overloaded
    //abstract for shuffle
    public abstract String shuffle();

    //toString
    

    public String toString(){
        String basic_info;
        basic_info = "The title of the collection is" + m_content_collection_title;
        
        return basic_info;
    
    }

    

    // public int compareTo(Content content) {

    //     for (i = 0; i > items_in_collection; i++)
    //     if (items_in_collection == Content.items_in_collection){
    //         return 0;
    //     }
    //     else if (items_in_collection < Content.items_in_collection){
    //         return 1;
    //     }
    //     else {
    //         return -1;
    //     }
    //     return items_in_collection;
    // }



    

    

    
}
