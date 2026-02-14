import java.util.LinkedList;

public class listener extends account{
    private LinkedList<Content> favorites = new LinkedList <Content>();
    protected String listener;

    public void favorites(Content new_content){
        //accepts a piece of content as input and 
        //adds that content to the listener’s favorites
        favorites.add(new_content);

    }

    //listener default constructor
    public listener(){
        listener = "";
    }

    //listener overloaded constructor
    public listener(String listener, LinkedList<Content> favorites){
        this.listener = listener;
        this.favorites = favorites;
    }

    //listener accessor
    public String getListener(){
        return listener;
    }

    //listener mutator
    public void setListener(String new_listener){
        listener = new_listener;
    }

    

    


    public String toString(){
        String favorites_list = "List of favorites: ";

        // user name -> comes from account
        // favorites content
        String basic_info_listener = "User: " + username_name;


        for (int i = 0; i<favorites.size(); i++){
            favorites_list = "" + favorites.get(0);

        }
    
        return basic_info_listener + favorites_list;
    
    }

    
}
