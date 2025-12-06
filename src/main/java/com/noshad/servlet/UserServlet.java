package com.noshad.servlet;
import com.google.gson.Gson;
import com.noshad.DAO.UserDAO;
import com.noshad.models.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import org.apache.commons.text.StringEscapeUtils;
import java.util.Map;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

//    Get Users/ Single User
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)throws ServletException, IOException {

//        FOr SIngle User
        if(req.getParameter("id")!=null){
            int id = Integer.parseInt(req.getParameter("id").trim());
            UserDAO dao = new UserDAO();
            User user = dao.findById(id);
            if(user!=null){
                Map<String,Object> data = new HashMap<>();
                data.put("status","success");
                data.put("user",user);

                String json = new Gson().toJson(data);
                resp.setContentType("application/json");
                resp.getWriter().write(json);
                return;

            }else{
                Map<String, String> errors = new HashMap<>();
                errors = new HashMap<>();
                errors.put("status","error");
                errors.put("message","User not Found!");
                String json = new Gson().toJson(errors);
                resp.setContentType("application/json");
                resp.getWriter().write(json);
                return;
            }
        }

//        For Fetching All Users
        List<User> users = (new UserDAO()).findAll();
        Map<String, Object> data = new HashMap<>();
        data.put("status", "success");
        data.put("users",users);
        String json = new Gson().toJson(data);
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        resp.getWriter().write(json);
    }


//Create User

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Map<String, String> errors = new HashMap<>();

        if(req.getParameter("name") == null || req.getParameter("name").trim().isEmpty()){
            errors.put("name", "Name field is Required!");
        }else{
            if (req.getParameter("name").length()>50){
                errors.put("name", "Name Cannot be more than 50 Characters!");
            }
        }

        if(req.getParameter("email") == null || req.getParameter("email").trim().isEmpty()){
            errors.put("email", "Email field is Required!");
        }else {
            if(req.getParameter("email").length()>50){
                errors.put("email", "Email Cannot be more than 50 Characters!");
            }
        }

        if(req.getParameter("phone")!=null){

            if(req.getParameter("phone").length()>20){
                errors.put("phone", "Phone Cannot be more than 20 Numbers!");
            }

        }


        if(req.getParameter("address")!=null){

            if(req.getParameter("address").length()>50){
                errors.put("address", "Address Cannot be more than 50 Characters!");
            }

        }



        if(!errors.isEmpty()){

            errors.put("status","error");
            String json = new Gson().toJson(errors);
            resp.setContentType("application/json");
            resp.getWriter().write(json);
            return;

        }

        String name = htmlEscape(req.getParameter("name").trim());
        String email = htmlEscape(req.getParameter("email").trim());
        String phone = htmlEscape(req.getParameter("phone"));
        String address = htmlEscape(req.getParameter("address"));

        User user = new User(name,email,phone,address);
        Map<String, String> data = new HashMap<>();

        if(new UserDAO().create(user)){
            data.put("status", "success");
        } else {
            data.put("status", "error");
            data.put("message", "Failed to create user");
        }

        String json = new Gson().toJson(data);
        resp.setContentType("application/json");
        resp.getWriter().write(json);
    }

//Delete
    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Map<String, String> errors = new HashMap<>();
        Map <String, String> data = new HashMap<>();
        if(req.getParameter("id")==null || req.getParameter("id").isEmpty()){
            errors.put("status","error");
            errors.put("id","Id is Required!");
            String json = new Gson().toJson(errors);
            resp.setContentType("application/json");
            resp.getWriter().write(json);
            return;
        }

        int id = Integer.parseInt(req.getParameter("id"));
        if(new UserDAO().findById(id)==null){
            errors.put("status","error");
            errors.put("id","User not Found!");
            String json = new Gson().toJson(errors);
            resp.setContentType("application/json");
            resp.getWriter().write(json);
            return;
        }


        if(new UserDAO().delete(id)){
            data.put("status","success");
            data.put("message","User Deleted Successfully!");
            String json = new Gson().toJson(data);
            resp.setContentType("application/json");
            resp.getWriter().write(json);
            return;
        }else{

            data.put("status","error");
            data.put("message","Unable to Delete User!");
            String json = new Gson().toJson(data);
            resp.setContentType("application/json");
            resp.getWriter().write(json);
            return;

        }
    }

    private String htmlEscape(String html){

        String noHtml = StringEscapeUtils.escapeHtml4(html);
        String noJava =  StringEscapeUtils.escapeJava(noHtml);
        return StringEscapeUtils.escapeEcmaScript(noJava);


    }
}
