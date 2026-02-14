 

public abstract class account {

    protected String username_name;

    
    //listener default constructor
    public account(){
        username_name = "";
    }

    //listener overloaded constructor
    public account(String username_name){
        this.username_name = username_name;
    }

    //listener accessor
    public String getAccount(){
        return username_name;
    }

    //listener mutator
    public void setAccount(String new_username_name){
        username_name = new_username_name;
    }



}
