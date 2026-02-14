public class Artist extends account {
    protected String artist;

    public Artist(){
        super();
    }

    //artistr overloaded constructor
    public Artist(String artist){
        super();
    }

    //artist accessor
    public String getArtist(){
        return artist;
    }

    //artist mutator
    public void setArtist(String new_artist){
        artist = new_artist;
    }

    public String toString(){
        String artist_list = "Name of Artist: " + artist;

        return artist_list;

        }



    
}
