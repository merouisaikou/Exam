<%@page contentType="text/html; charset=UTF-8" %>
<%@include file="/header.jsp" %>
<nav>
  <ul style="display: flex; gap: 10px; list-style: none;">
    <li><a href="student/StudentList.action">学生管理</a></li>
    <li><a href="#">科目一覧</a></li>
    <li><a href="#">科目登録</a></li>
    <li><a href="#">科目変更</a></li>
    <li><a href="Logout.action">ログアウト</a></li>
  </ul>
</nav>
<div>
<p>学生管理</p>
<p>学生登録</p>
<p>学生変更</p>
</div>


</script>
<%@include file="/footer.html" %>