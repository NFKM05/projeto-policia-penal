import view.*;
import dao.*;

public class Main {
    public static void main(String[] args) {
        DAO dao = new DAO();
        dao.connect();
        new LoginScreen();
        //new SearchScreen();
    }
}

