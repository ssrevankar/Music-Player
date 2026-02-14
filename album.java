import java.util.LinkedList;
import java.util.Random;


public class album extends content_collections {
  protected String m_album_title;  
  protected LinkedList<songs> album_songs = new LinkedList<songs>();
  int i;

//default constructor
  public album(){
    super();
    LinkedList<songs> album_songs = null;
}

//overloaded constructor
public album(String m_album_title, LinkedList<songs> album_songs){
  this.m_album_title = m_album_title;
  this.album_songs = album_songs;
}

 

public String get_album_title(){
    return m_album_title;
}

  public void set_album_title(String new_album_title){
     m_album_title = new_album_title;
}


  public String shuffle(){
    Content chosen_song;
     
    Random random_number = new Random();
    int ran_num = random_number.nextInt(album_songs.size()); 
    chosen_song = album_songs.get(ran_num);
    return chosen_song.play();
  }


  public int compareTo(Content o) {
    return 0;
  }

  public String toString(){
    String basic_info;
    basic_info = "Album Title: " + m_album_title;
    
    String album_songs_print = "Songs in Album: ";
    
    for (int i =0; i< album_songs.size() ; i++){
      album_songs_print += album_songs.get(0);
    }
    return basic_info + album_songs_print;
  
  }
}

