class Etudiant{
    int ID;
    String matricule;
    String prenom;
    String nom;
<<<<<<< HEAD
    departement dep;
    
    Etudiant(int ID,String matricule,String prenom,String nom,departement dep){
=======
    String departement;
    
    Etudiant(int ID,String matricule,String prenom,String nom,String departement){
>>>>>>> 4c11bd43dc4417a12eefa8e946fc472fae29a3a2
      this.ID=ID;
      this.matricule=matricule;
      this.prenom=prenom;
      this.nom=nom;
<<<<<<< HEAD
      this.dep=dep;
    }
    public Etudiant(Etudiant e) {
    this.ID = e.ID;
    this.matricule = e.matricule;
    this.prenom = e.prenom;
    this.nom = e.nom;
    this.dep = e.dep;
=======
      this.departement=departement;
>>>>>>> 4c11bd43dc4417a12eefa8e946fc472fae29a3a2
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
<<<<<<< HEAD

=======
    public String  getdepartement(){
        return departement;
    }
>>>>>>> 4c11bd43dc4417a12eefa8e946fc472fae29a3a2
    
}