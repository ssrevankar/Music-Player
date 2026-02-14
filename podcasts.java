import java.util.LinkedList;
import java.util.Random;

public class podcasts extends Content {
    protected int m_episode_number;
    public String podcast_information;

    //default constructor
    public podcasts(){
        super();
        m_episode_number = 1;
    }

    //overloaded constructor
    public podcasts(String m_title, String m_artist_name,LinkedList<String> m_genre, int m_episode_number ){
            this.m_title = m_title;
            this.m_artist_name = m_artist_name;
            this.m_genre = m_genre;
            this.m_episode_number = m_episode_number;
    }

//accessor and mutator for m_episode_number;
    public int get_episode_number(){
        return m_episode_number;
    }

    public void set_episode_number(int new_episode_number){
        m_episode_number = new_episode_number;

    }



    public String toString(){
        
        
        podcast_information = "Title: " + m_title + "Artist Name: " + m_artist_name;

        String genres_string_podcast = "Genres: ";
        
        for (int i =0; i< m_genre.size() ; i++){
            genres_string_podcast += m_genre.get(0);
        }
        return podcast_information + genres_string_podcast + "Streams: " + m_amount_streamed + "Episode Number: " + m_episode_number;


        
    }

    
    public String shuffle() {
        return null;
    }
}




