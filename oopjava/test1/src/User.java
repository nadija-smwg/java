public class User {
    private String _name = "sudu";
    private String _membership = "silver";

    public User () {

    }


    public User(String name, String membership) {
        set_name(name);
        set_membership(membership);
    }

    void set_name(String name){
        System.out.println("logging to log file");
        _name = name;
    }

    void set_membership(String membership) {
        _membership = membership ;
    }
    String get_membership() {
        return _membership;
    }

    void set_membership(Membership membership){
        _membership = membership.name();
    }
    public enum Membership {
    }

    String get_name() {
        return _name;
    }
}
