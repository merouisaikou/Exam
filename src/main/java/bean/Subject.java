package bean;

import java.io.Serializable;

public class Subject implements Serializable {

    private String cd;        // 科目コード
    private String name;      // 科目名
    private String school;    // 学校（オブジェクト）

    // ===== getter =====
    public String getCd() {
        return cd;
    }

    public String getName() {
        return name;
    }

    public String getSchool() {
        return school;
    }

    // ===== setter =====
    public void setCd(String cd) {
        this.cd = cd;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSchool(String school) {
        this.school = school;
    }
}