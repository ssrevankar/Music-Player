import java.util.LinkedList;
import java.util.Random;

public class songs extends Content{

    //default constructor
    public songs(){
        super();
    }

    //overloaded constructor
    public songs(String m_title, String m_artist_name, LinkedList<String> m_genre, int m_amount_streamed, int i, int j, int k){
        super();
}

    public void get_song(){
        return;
    }


//toString method
    public String toString(){
        String song_information;
        song_information = "Title: " + m_title + "Artist Name: " + m_artist_name;

        String genres = "Genres: ";

        for (int i =0; i< m_genre.size() ; i++){
            genres += m_genre.get(0);
        }

        return song_information + genres + "Streams: " + m_amount_streamed;

    }

    public int compareTo(songs songs) {

        for (i = 0; i > m_amount_streamed; i++)
        if (m_amount_streamed == m_amount_streamed){
            return 0;
        }
        else if (m_amount_streamed < m_amount_streamed){
            return 1;
        }
        else {
            return -1;
        }
        return m_amount_streamed;
    }

  
    public String shuffle() {
        return null;
    }


        
    
}
