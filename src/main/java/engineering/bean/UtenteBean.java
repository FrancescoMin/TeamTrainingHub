package engineering.bean;

public abstract class UtenteBean {

        private String username;
        private String email;
        private String password;
        protected boolean allenatore;

        protected UtenteBean() {}

        protected UtenteBean(String username, String email, String password) {
            setUsername(username);
            setEmail(email);
            setPassword(password);
        }

        public void setEmail(String email) {
            //implementare una classe che si occupi di controllare che la mail sia formattata in modo corretto
            this.email = email;
        }
        public String getEmail() {
            return email;
        }

        public void setUsername(String username) {
            this.username = username;
        }
        public String getUsername() {
            return username;
        }

        public boolean getAllenatore() {
            return allenatore;
        }

        public void setPassword(String password) {this.password = password;}
        public String getPassword() {return this.password;}
}
