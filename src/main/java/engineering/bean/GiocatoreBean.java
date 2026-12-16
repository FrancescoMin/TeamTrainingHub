package engineering.bean;

public class GiocatoreBean extends UtenteBean {

    public GiocatoreBean() {}

    public GiocatoreBean(String username, String email, String password) {
        super(username, email, password);
        this.allenatore = false;
    }
}
