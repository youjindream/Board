<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title>rptlkgj</title>

<style>
body {
	text-align: center;
}

table {
	margin: 0 auto;
}
</style>
</head>

<body>

	<h1>게시판</h1>

	<!-- 게시글 등록 -->
	<h2>게시글 등록</h2>

	<form action="${pageContext.request.contextPath}/board/insert"
		method="post">

		제목 : <input type="text" name="title" maxlength="200" required>
		<br> 내용 : <br>
		<textarea name="content" rows="5" cols="50" maxlength="4000" required></textarea>
		<br>

		<button type="submit">등록</button>

	</form>

	<hr>

	<!-- 게시글 목록 -->
	<h2>게시글 목록</h2>

	<table cellpadding="20">
		<thead>
			<tr>
				<th>번호</th>
				<th>제목</th>
				<th>좋아요</th>
			</tr>
		</thead>

		<tbody>
			<c:forEach var="board" items="${boardList}">
				<tr>
					<td>${board.id}</td>
					<td><a
						href="${pageContext.request.contextPath}/board/detail?id=${board.id}">
							<c:out value="${board.title}" />
					</a></td>
					<td>${board.likeCount}</td>
				</tr>
			</c:forEach>

			<c:if test="${empty boardList}">
				<tr>
					<td colspan="3">등록된 게시글이 없습니다.</td>
				</tr>
			</c:if>
		</tbody>
	</table>

</body>
</html>