public class User {
    //private String _name;
    private String _name;
    private String _membership;
    int age;

    void set_name(String name){
        //this.name = name;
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
