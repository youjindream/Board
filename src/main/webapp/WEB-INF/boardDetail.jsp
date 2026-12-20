<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>게시글 상세</title>
    
    <style>
        body {
            text-align: center;
        }
    </style>
</head>
<body>

    <h1>게시글 상세</h1>

    <c:choose>
        <c:when test="${not empty boardOne}">

            <!-- 게시글 상세 조회 및 수정 -->
            <form action="${pageContext.request.contextPath}/board/update" method="post">

                <input type="hidden" name="id" value="${boardOne.id}">

                번호 : ${boardOne.id}
                <br>

                제목 :
                <input type="text" name="title"
                       value="<c:out value='${boardOne.title}'/>"
                       maxlength="200" required>
                <br>

                내용 : <br>

                <textarea name="content" rows="5" cols="50"
                          maxlength="4000" required><c:out value="${boardOne.content}"/></textarea>
                <br>

                <button type="submit">수정</button>

            </form>

            <!-- 게시글 삭제 -->
            <form action="${pageContext.request.contextPath}/board/delete" method="post">

                <input type="hidden" name="id" value="${boardOne.id}">

                <button type="submit">삭제</button>

            </form>

            <!-- 좋아요 -->
            <form action="${pageContext.request.contextPath}/board/increaseLike" method="post">

                <input type="hidden" name="id" value="${boardOne.id}">

                <button type="submit">
                    좋아요 ${boardOne.likeCount}
                </button>

            </form>

            <hr>

            <!-- 댓글 등록 -->
            <h2>댓글 등록</h2>

            <form action="${pageContext.request.contextPath}/comment/insert" method="post">

                <input type="hidden" name="boardId" value="${boardOne.id}">

                <textarea name="content" rows="3" cols="50"
                          maxlength="1000" required></textarea>
                <br>

                <button type="submit">댓글 등록</button>

            </form>

            <hr>

            <!-- 댓글 목록 -->
            <h2>댓글 목록</h2>

            <c:forEach var="comment" items="${commentList}">

                <!-- 댓글 수정 -->
                <form action="${pageContext.request.contextPath}/comment/update" method="post">

                    <input type="hidden" name="id" value="${comment.id}">
                    <input type="hidden" name="boardId" value="${boardOne.id}">

                    <textarea name="content" rows="3" cols="50"
                              maxlength="1000" required><c:out value="${comment.content}"/></textarea>

                    <button type="submit">댓글 수정</button>

                </form>

                <!-- 댓글 삭제 -->
                <form action="${pageContext.request.contextPath}/comment/delete" method="post">

                    <input type="hidden" name="id" value="${comment.id}">
                    <input type="hidden" name="boardId" value="${boardOne.id}">

                    <button type="submit">댓글 삭제</button>

                </form>

                <hr>

            </c:forEach>

            <c:if test="${empty commentList}">
                <p>등록된 댓글이 없습니다.</p>
            </c:if>

        </c:when>

        <c:otherwise>
            <p>존재하지 않는 게시글입니다.</p>
        </c:otherwise>
    </c:choose>

    <!-- 목록 이동 -->
    <a href="${pageContext.request.contextPath}/board/list">
        목록으로 돌아가기
    </a>

</body>
</html>