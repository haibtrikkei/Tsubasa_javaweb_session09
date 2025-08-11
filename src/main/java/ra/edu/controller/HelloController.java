package ra.edu.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.entity.Student;

import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping(value = {"/","/home"})
public class HelloController {
    @GetMapping
    public String home(HttpSession session, Model model){
        model.addAttribute("name","Nguyen Van Binh");

        //mang dl bang session
        session.setAttribute("username","binhnt7");

        List<Student> list = new ArrayList<>();
        list.add(new Student(1,"Nguyễn Tiến Nam","TSubasa01"));
        list.add(new Student(2,"Phạm Lan Anh","TSubasa01"));
        list.add(new Student(3,"Nguyễn Văn Cường","TSubasa01"));
        list.add(new Student(4,"Đinh Tiến Mạnh","TSubasa01"));
        list.add(new Student(5,"Lê Văn Quang","TSubasa01"));
        list.add(new Student(6,"Trần Thu Hà","TSubasa01"));

        model.addAttribute("list",list);

        //Hủy session: - Cho chức năng logout
        //session.invalidate();

        //Hủy 1 attribute:
        //session.removeAttribute("username");

        return "home";
    }

    @GetMapping("/init-insert-student")
    public String initInsertStudent(Model model){
        Student s = new Student();
        model.addAttribute("student",s);
        return "insertStudent";
    }

    @PostMapping("/insert-student")
    public String insertStudent(@Valid @ModelAttribute("student")Student student, BindingResult result, Model model){
        if(result.hasErrors()){
            model.addAttribute("student",student);
            return "insertStudent";
        }else{
            model.addAttribute("student",student);
            return "viewStudent";
        }

    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id")Integer id, Model model, @SessionAttribute("username")String username){
        Student student = new Student(1, "Nguyễn Tiến Nam", "TSubasa01");
        model.addAttribute("student",student);

        username = username.toUpperCase();
        model.addAttribute("username",username);
        return "viewStudent";
    }

    @GetMapping("/dung-cookie")
    public String dungCookie(HttpServletResponse response){
        Cookie cName = new Cookie("name","NguyenDucManh");
        Cookie cAge = new Cookie("age","20");
        Cookie cAddress = new Cookie("address","HaNoi");

        //Thiết lập thời gian tồn tại cho cookie
        cName.setMaxAge(7*24*60*60); //Tồn tại trong 7 ngày
        cAge.setMaxAge(7*24*60*60);
        cAddress.setMaxAge(7*24*60*60);

        //Mang cookie đi bằng response
        response.addCookie(cName);
        response.addCookie(cAge);
        response.addCookie(cAddress);

        return "redirect:/home";
    }

    @GetMapping("/lay-cookie")
    public String layCookie(HttpServletRequest request, Model model){
        Cookie[] cookies = request.getCookies();
        for(Cookie c : cookies){
            model.addAttribute(c.getName(), c.getValue());
        }
        return "viewCookie";
    }
}
