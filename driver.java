import java.util.Scanner;
import java.util.LinkedList;
import java.util.*;
import java.io.*;


public class driver {
    public static void main (String[] args){

        System.out.println("Welcome! What would you like to do?");
        System.out.println(" ");
        System.out.println("1. Create a listener account");
        System.out.println("2. List all Playlists and Albums available to shuffle");
        System.out.println("3. Add songs to an existing playlist");
        System.out.println("4. Export all songs on the platform out to a file in ascending order by times streamed");
        System.out.println("5. Exit");
        System.out.println(" ");

        int main_menu_options;
        int i;
        int j;

        LinkedList<content_collections> users_collection = new LinkedList<content_collections>();
        LinkedList<Content> users_content = new LinkedList<Content>();

        LinkedList<playlist> users_playlist = new LinkedList<playlist>();
        LinkedList<songs> users_songs = new LinkedList<songs>();
    
        
        LinkedList<String> shape_of_you_genre = new LinkedList<String>();
        shape_of_you_genre.add("Throwbacks");

        songs shape_of_you = new songs("Shape Of You", "Ed Sheeran", shape_of_you_genre, 1,000,000,000);
    
        users_content.add(shape_of_you);
        users_songs.add(shape_of_you);

        LinkedList<String> centuries_genre = new LinkedList<String>();
        centuries_genre.add("Alternative");
        centuries_genre.add("Rock");
        songs centuries = new songs("Centuries", "Fall Out Boy", centuries_genre, 42,000,000,000);

   
        users_content.add(centuries);
        users_songs.add(centuries);

        LinkedList<String> immortals_genre = new LinkedList<String>();
        immortals_genre.add("Alternative");
        immortals_genre.add("Rock");

        songs immortals = new songs("Immortals", "Fall Out Boy", immortals_genre, 55,000,000,000);
    
        users_content.add(immortals);
        users_songs.add(immortals);

    // Creating a playlist named Happy Songs
    LinkedList<Content> throwback_songs_content = new LinkedList<Content>();
    throwback_songs_content.add(shape_of_you);
    throwback_songs_content.add(immortals);
    Collections.sort(throwback_songs_content);

    playlist throwback_songs = new playlist ("Throwbacks", throwback_songs_content);
    users_collection.add(throwback_songs);
    users_playlist.add(throwback_songs);

    // Creating an album called alternative_songs
    LinkedList<songs> american_beauty_content = new LinkedList<songs>();
    american_beauty_content.add(centuries);
    american_beauty_content.add(immortals);

    album alternative_songs = new album("American Beauty", american_beauty_content);
    users_collection.add(alternative_songs);

        Scanner scan = new Scanner(System.in);
        main_menu_options = scan.nextInt();
        
        switch (main_menu_options){
            case 1:  System.out.println("1. Create a listener account");
                     System.out.println(" ");
                     System.out.println("What would you like your username to be? ");
                     String new_user = scan.next();
            
                    listener new_listener_account = new listener();
                    new_listener_account.setListener(new_user);

                    System.out.println(new_listener_account);
                     break;

            case 2:  System.out.println("2. List all Playlists and Albums available to shuffle");
                     System.out.println("These are the list of playlists and albums: ");
                     System.out.println(users_collection);
            //print linked list here

                    System.out.println("Which would you like to shuffle?");
                    Scanner scanner = new Scanner(System.in);
                    int collection_to_shuffle = scan.nextInt();

                    for (i=0; i > users_collection.size(); i++){
                        users_collection.get(collection_to_shuffle-1).shuffle();
                    
                    }

                     break;

            case 3:  System.out.println("3. Add songs to an existing playlist");    
                System.out.println("Which playlist would you like to add a song to? ");
                System.out.println(users_playlist);
                Scanner scanner_addsong = new Scanner(System.in);
                int playlist_to_add_song = scan.nextInt();

                System.out.println("What song would you like to add to the playlist? ");
                System.out.println(users_songs);
                Scanner scanner_songs_to_add = new Scanner(System.in);
                int songs_to_add = scan.nextInt();

                //take the song from the song collection and add it to the playlist 
                //get method??
                     break;

            case 4:  System.out.println("4. Export all songs on the platform out to a file in ascending order by times streamed");
                    BufferedReader reader_for_file = null;
                    PrintWriter writer_for_file  = null;

            try {
                reader_for_file = new BufferedReader (new FileReader("./list_of_songs.txt"));
                String currentLine;
                while((currentLine = reader_for_file.readLine()) != null) {
                    System.out.println(currentLine.toUpperCase());
                }
                writer_for_file = new PrintWriter(new FileWriter("./songsOut.txt", true));
                for (i = 0; i < users_songs.size(); i++) {
                    writer_for_file.println(users_songs.get(i));
                }
                
            } catch (FileNotFoundException error) {
                System.out.println("This isn't working.");
                System.out.println(error.getMessage());
            } catch (IOException error) {
                // runs if something else breaks during file i/o
                System.out.println("This isn't working.");
                System.err.println(error.getMessage());
            } finally {
                if (writer_for_file != null) {
                    writer_for_file.close();
                }
                try {
                    if (reader_for_file != null) {
                        reader_for_file.close();
                    }
                } catch (IOException error) {
                    System.err.println(error.getMessage());
                }
            }
            break;

            case 5:  System.out.println("5. Exit");
                     break;

            default:
                     System.out.println("Dude wrong choice.");
        }
        
        
    }  
}
