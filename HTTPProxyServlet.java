// import java.io.*;
// import java.net.*;
// import javax.servlet.*;
// import javax.servlet.http.*;

// public class HTTPProxyServlet extends HttpServlet {
//     protected void doGet(HttpServletRequest request, HttpServletResponse response)
//             throws ServletException, IOException {
//         String targetURL = request.getParameter("url");
//         if (targetURL == null) {
//             response.getWriter().println("Error: Please provide a target URL as a parameter.");
//             return;
//         }

//         try {
//             URL url = new URL(targetURL);
//             HttpURLConnection connection = (HttpURLConnection) url.openConnection();
//             connection.setRequestMethod("GET");

//             // Read the response from the target server
//             BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
//             String inputLine;
//             StringBuilder content = new StringBuilder();

//             while ((inputLine = reader.readLine()) != null) {
//                 content.append(inputLine).append("\n");
//             }
//             reader.close();

//             // Send the response back to the client
//             response.setContentType("text/html");
//             PrintWriter out = response.getWriter();
//             out.println("<html><body>");
//             out.println("<h2>Response from " + targetURL + ":</h2>");
//             out.println("<pre>" + content.toString() + "</pre>");
//             out.println("</body></html>");
//         } catch (Exception e) {
//             response.getWriter().println("Error: Unable to connect to the target URL.");
//         }
//     }

//     protected void doPost(HttpServletRequest request, HttpServletResponse response)
//             throws ServletException, IOException {
//         doGet(request, response);
//     }
// }
// <servlet>
//     <servlet-name>HTTPProxy</servlet-name>
//     <servlet-class>HTTPProxyServlet</servlet-class>
// </servlet>
// <servlet-mapping>
//     <servlet-name>HTTPProxy</servlet-name>
//     <url-pattern>/proxy</url-pattern>
// </servlet-mapping>
// <!DOCTYPE html>
// <html>
// <head>
//     <title>Homepage Using XML and JavaScript</title>
//     <script>
//         // XML String
//         let xmlData = `
//         <homepage>
//             <title>My Dynamic Homepage</title>
//             <section>
//                 <heading>Welcome to My Site</heading>
//                 <link url="https://example.com">Visit Example</link>
//                 <link url="https://example.org">Visit Example Org</link>
//             </section>
//         </homepage>`;

//         function loadHomepage() {
//             let parser = new DOMParser();
//             let xmlDoc = parser.parseFromString(xmlData, "text/xml");

//             let title = xmlDoc.getElementsByTagName("title")[0].childNodes[0].nodeValue;
//             document.title = title;

//             let heading = xmlDoc.getElementsByTagName("heading")[0].childNodes[0].nodeValue;
//             document.getElementById("heading").innerText = heading;

//             let links = xmlDoc.getElementsByTagName("link");
//             let linkSection = document.getElementById("links");
//             for (let i = 0; i < links.length; i++) {
//                 let url = links[i].getAttribute("url");
//                 let text = links[i].childNodes[0].nodeValue;
//                 linkSection.innerHTML += `<li><a href="${url}" target="_blank">${text}</a></li>`;
//             }
//         }
//     </script>
// </head>
// <body onload="loadHomepage()">
//     <h1 id="heading"></h1>
//     <ul id="links"></ul>
// </body>
// </html>
