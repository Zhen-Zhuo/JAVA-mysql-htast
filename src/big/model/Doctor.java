package big.model;

public class Doctor {
    private String docId;
    private String docName;
    private String docSex;
    private int docAge;
    private String docProfessional;
    private String docAddress;
    private String docTelephone;

    public Doctor() {}

    public Doctor(String docId, String docName, String docSex, int docAge,
                  String docProfessional, String docAddress, String docTelephone) {
        this.docId = docId;
        this.docName = docName;
        this.docSex = docSex;
        this.docAge = docAge;
        this.docProfessional = docProfessional;
        this.docAddress = docAddress;
        this.docTelephone = docTelephone;
    }

    // Getter和Setter方法
    public String getDocId() { return docId; }
    public void setDocId(String docId) { this.docId = docId; }

    public String getDocName() { return docName; }
    public void setDocName(String docName) { this.docName = docName; }

    public String getDocSex() { return docSex; }
    public void setDocSex(String docSex) { this.docSex = docSex; }

    public int getDocAge() { return docAge; }
    public void setDocAge(int docAge) { this.docAge = docAge; }

    public String getDocProfessional() { return docProfessional; }
    public void setDocProfessional(String docProfessional) { this.docProfessional = docProfessional; }

    public String getDocAddress() { return docAddress; }
    public void setDocAddress(String docAddress) { this.docAddress = docAddress; }

    public String getDocTelephone() { return docTelephone; }
    public void setDocTelephone(String docTelephone) { this.docTelephone = docTelephone; }
}