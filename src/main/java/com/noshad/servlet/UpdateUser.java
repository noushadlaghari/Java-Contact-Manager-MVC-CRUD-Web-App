package com.noshad.servlet;
import com.google.gson.Gson;
import com.noshad.DAO.UserDAO;
import com.noshad.models.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.text.StringEscapeUtils;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/update-user")
public class UpdateUser extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Map<String, String> errors = new HashMap<>();

        int id=0;

        if(req.getParameter("id") == null || req.getParameter("id").trim().isEmpty()){
            errors.put("id", "Id field is Required!");
        }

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

        try{
            id = Integer.parseInt(req.getParameter("id"));
        } catch (NumberFormatException e) {
            errors.put("id","Id Must be Valid Integer");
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



        if(new UserDAO().findById(id)==null){

            errors.put("status","error");
            errors.put("message","User Not Found!");
            String json = new Gson().toJson(errors);
            resp.setContentType("application/json");
            resp.getWriter().write(json);
            return;

        }


        User user = new User(name,email,phone,address);

        Map<String, String> data = new HashMap<>();

        if(new UserDAO().update(user, id)){
            data.put("status", "success");
            data.put("message","User updated Successfully");
        } else {
            data.put("status", "error");
            data.put("message", "Failed to Update user");
        }

        String json = new Gson().toJson(data);
        resp.setContentType("application/json");
        resp.getWriter().write(json);





    }


    private String htmlEscape(String html){

        String noHtml = StringEscapeUtils.escapeHtml4(html);
        String noJava =  StringEscapeUtils.escapeJava(noHtml);
        return StringEscapeUtils.escapeEcmaScript(noJava);



    }
}
