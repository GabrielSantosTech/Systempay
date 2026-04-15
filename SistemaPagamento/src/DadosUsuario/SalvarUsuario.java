package DadosUsuario;

import java.util.ArrayList;

public class SalvarUsuario {

    ArrayList<ContasUsuarios> account = new ArrayList<>();

    public SalvarUsuario() {

    account.add(
            new ContasUsuarios
                    ("Gabriel", "fic", "test@gmail.com"));
    }


    public ArrayList<ContasUsuarios> getAccount() {
        return account;
    }






}
