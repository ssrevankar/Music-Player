import java.util.LinkedList;

public abstract class Content extends content_collections implements Comparable <Content>{
    protected String m_title;
    protected String m_artist_name;
    protected LinkedList<String> m_genre = new LinkedList<String>();
    protected int m_amount_streamed;
    int i;

    public Content(){
       
            m_title = "";
            m_artist_name = "";
            LinkedList<String> m_genre = null;
            m_amount_streamed = 0;
        }
    
//accessors for title, m_artist_name, m_genre, m_amount_streamed

    public String get_title(){
         return m_title;
    }

    public void set_title(String new_title){
         m_title = new_title;
    }




    public String get_artist_name(){
        return m_artist_name;
    }
 
    public void set_artist_name(String new_artist_name){
         m_title = new_artist_name;
    }


    public int get_amount_streamed(){
        return m_amount_streamed;
    }

    public void set_amount_streamed(int new_amount_streamed){
        m_amount_streamed = new_amount_streamed;

    }

//mutators

//play method
    public String play(){
        m_amount_streamed++;
        return "You are listening to " + m_title;
        }

    
public int compareTo(Content Content) {
        if (m_amount_streamed == Content.m_amount_streamed){
            return 0;
        }
        else if (m_amount_streamed < Content.m_amount_streamed){
            return 1;
        }
        else {
            return -1;
        }
    }

    public String toString(){
        String basic_info;
        basic_info = "Title: " + m_title + "Artist Name: " + m_artist_name;
        
        String genres = "Genres: ";
        
        for (int i =0; i< m_genre.size() ; i++){
            genres += m_genre.get(0);
        }
        return basic_info + genres + "Streams: " + m_amount_streamed;
    
    }

}

