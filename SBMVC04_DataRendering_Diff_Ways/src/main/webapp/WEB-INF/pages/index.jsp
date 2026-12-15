<h1>Welcome to home page</h1>

<h1>${FirstName}</h1>
<h2>My friends</h2>
    <%
        String[] friends = (String[])request.getAttribute("MyFriends");
        for(int i=0;i<friends.length;i++)
        {
        %>
            <h2><%=friends[i]%></h2>
        <%
        }
    %>

<h2>${EvenNumbers}</h2>
<h2>${Student}</h2>
<h2>${Students}</h2>