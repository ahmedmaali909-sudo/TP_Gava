class Etudiant{
    int ID;
    String matricule;
    String prenom;
    String nom;
    String departement;
    
    Etudiant(int ID,String matricule,String prenom,String nom,String departement){
      this.ID=ID;
      this.matricule=matricule;
      this.prenom=prenom;
      this.nom=nom;
      this.departement=departement;
    }

    public int  getID(){
        return ID;
    }
    public String  getmatricule(){
        return matricule;
    }
    public String  getprenom(){
        return matricule;
    }
    public String  getnom(){
        return matricule;
    }
    public String  getdepartement(){
        return departement;
    }
    
}