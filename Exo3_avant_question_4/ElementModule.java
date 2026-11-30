class ElementModule{
    String code;
    String titre;
    int semester;
    int credit;
    float coef;

    ElementModule(String code,String titre,int semester,int credit,float coef){
      this.code=code;
      this.titre=titre;
      this.semester=semester;
      this.credit=credit;
      this.coef=coef;
    }
    public String  getcode(){
        return code;
    }
    public String  gettitre(){
        return titre;
    }
    public int getsemester(){
        return semester;
    }
    public int  getcredit(){
        return credit;
    }
    public float  getcoef(){
        return coef;
    }
}