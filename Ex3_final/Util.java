public class Util{
    public static void main(String[] args) {
<<<<<<< HEAD
        departement dep1=new departement("RSS","reseau system secrite","ye7jebouha");
        departement dep2=new departement("DSI","Dev system informatique","meya");
        departement dep3=new departement("DWM","Dev Web Multimedia","chikhani");
        Etudiant etu1=new Etudiant(1,"25072","Ebilmali","Ahmed",dep1);
        Etudiant etu2=new Etudiant(2,"25078","Elmahjoub","Abderahman",dep2);
        Etudiant etu3=new Etudiant(3,"25029","Hamada","Med",dep3);
=======
        Etudiant etu1=new Etudiant(1,"25072","Ebilmali","Ahmed","RSS");
        Etudiant etu2=new Etudiant(2,"25078","Elmahjoub","Abderahman","DSI");
        Etudiant etu3=new Etudiant(3,"25029","Hamada","Med","DWM");
>>>>>>> 4c11bd43dc4417a12eefa8e946fc472fae29a3a2

        ElementModule langageC= new ElementModule("C++S3","C++",3,2,2);
        ElementModule langagePHP= new ElementModule("PHPS3","PHP",3,2,2);
        ElementModule JavaOOP= new ElementModule("JAVAOOP","JAVA",3,3,3);
        
        Note noteexamCetu1= new Note(etu1,langageC,16.5);
        Note noteexamCetu2= new Note(etu2,langageC,10);
        Note noteexamCetu3= new Note(etu3,langageC,14.25);
        Note noteexamPhpetu1= new Note(etu1,langagePHP,17);
        
        Note b[] ={noteexamCetu1,noteexamCetu2,noteexamCetu3,noteexamPhpetu1};
        afficher_note(b,"Ahmed","C++S3");
        nbr_etudiant_valider_une_elementmodule(b,"C++S3");
        affiche_moyene_general_etudiant(b,"25072");
<<<<<<< HEAD
        Etudiant e2=new Etudiant(etu1);
=======
>>>>>>> 4c11bd43dc4417a12eefa8e946fc472fae29a3a2
    }
    public static  void afficher_note(Note[] b,String nom,String code){
            for(int i=0;i<=3;i++){
                if(b[i].etudiant.nom==nom && b[i].elementModule.code==code ){
                      System.out.println("moyene de l'etudiant"+b[i].moyene);
                }
            }
    }
    public static  void nbr_etudiant_valider_une_elementmodule(Note[] b,String code){
        int x=0;
            for(int i=0;i<=3;i++){
                if(b[i].elementModule.code==code ){
                    if (b[i].moyene>=10) {
                        x++;
                    }
                }
            }
            System.out.println("nbrs de le etudiant admis ce matiere: "+x);
    }
    public static  void affiche_moyene_general_etudiant(Note[] b,String matricule){
        double Somme=0;
        double Moy=0;
        int n=0;    
        for(int i=0;i<=3;i++){
                if(b[i].etudiant.matricule==matricule){
                    Somme+=b[i].moyene;
                    n++;
                }

        }
        Moy=Somme/n;
        System.out.println("La moyenne Generale de l'etudiant: "+Moy);
    }
}