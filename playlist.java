import java.util.LinkedList;
import java.util.Random;


public class playlist {
    protected String m_playlist_title;  
    protected LinkedList<Content> playlist_content = new LinkedList<Content>();
    int i;
    int j;

    
    public playlist(){
        super();
        LinkedList<Content> playlist_content = null;
    }

    public playlist(String m_playlist_title, LinkedList<Content> throwback_songs_content){
        this.m_playlist_title = m_playlist_title;
        this.playlist_content = throwback_songs_content;
    }


    

    public String get_playlist_title(){
        return m_playlist_title;
    }
    
      public void set_playlist_title(String new_playlist_title){
         m_playlist_title = new_playlist_title;
      }

      //
      public LinkedList<Content> add_songs(songs new_song){
        playlist_content.add(new_song);
        return playlist_content;  
      }

    public LinkedList<Content> remove_songs(songs new_song){
        playlist_content.remove(new_song);
        return playlist_content;  
      }

    public String shuffle(){
        Content chosen_content;
        Random random_number = new Random();
        int ran_num = random_number.nextInt(playlist_content.size()); 
        chosen_content = playlist_content.get(ran_num);
        return chosen_content.play();

    }

    public String toString(){
        String basic_info;
        basic_info = "Playlist Title: " + m_playlist_title;
        
        String genres = "Songs in Playlist: ";
        
        for (int i =0; i< playlist_content.size() ; i++){
            genres += playlist_content.get(0);
        }
        return basic_info + genres;
    
    }

}
