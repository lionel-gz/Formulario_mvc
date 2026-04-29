
package propo;

import Ife.Ver;
import Controlation.Controlation;
import Model.Model;

public class Propo {

    public static void main(String[] args) {
        
        Ver ver = new Ver();
        Model model = new Model();
        
        Controlation controlation = new Controlation(ver,model);
    }
    
}
