class Etudiant{
    int ID;
    String matricule;
    String prenom;
    String nom;
    departement dep;
    
    Etudiant(int ID,String matricule,String prenom,String nom,departement dep){
      this.ID=ID;
      this.matricule=matricule;
      this.prenom=prenom;
      this.nom=nom;
      this.dep=dep;
    }
    public Etudiant(Etudiant e) {
    this.ID = e.ID;
    this.matricule = e.matricule;
    this.prenom = e.prenom;
    this.nom = e.nom;
    this.dep = e.dep;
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

    
}