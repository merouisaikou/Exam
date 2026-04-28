package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.TestListSubject;

public class TestListSubjectDAO extends DAO {

    // ベースSQL
    private String baseSql =
        "select * from test where ent_year = ? and class_num = ? and subject_cd = ?";

    // ResultSet → List<TestListStudent>
    public List<TestListSubject> postFilter(ResultSet rs) throws Exception {
        List<TestListSubject> list = new ArrayList<>();

        while (rs.next()) {
            TestListSubject test = new TestListSubject();
            
        }
        return list;
    }

    // 学生をもとにテスト一覧を取得
    public List<TestListSubject> filter(int entYear, String classNum, Subject subject, String school) throws Exception {
        List<TestListSubject> list;
        
        Connection con = getConnection();
        PreparedStatement st =
            con.prepareStatement(baseSql);

        // バインド
        st.setInt(1, student.getEntYear());
        st.setString(2, student.getClassNum());
        st.setString(3, student.getNo());

        // SQL実行
        ResultSet rs = st.executeQuery();

        // 共通処理に委譲
        list = postFilter(rs);

        st.close();
        con.close();

        return list;
    }
}