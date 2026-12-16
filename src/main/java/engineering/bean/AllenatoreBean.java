package engineering.bean;

public class AllenatoreBean extends UtenteBean {

    public AllenatoreBean() {}

    public AllenatoreBean(String username, String email, String password) {
        super(username, email, password);
        this.allenatore = true;
    }
}
