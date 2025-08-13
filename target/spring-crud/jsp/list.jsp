<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<table>
  <c:forEach var="user" items="${users}">
    <tr>
      <td>${user.name}</td>
      <td>${user.email}</td>
      <td><a href="edit?id=${user.id}">Editar</a></td>
      <td><a href="delete?id=${user.id}">Eliminar</a></td>
    </tr>
  </c:forEach>
</table>
