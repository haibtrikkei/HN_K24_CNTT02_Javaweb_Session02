package book.springwebmvc_jstl_demo1.controller;

import book.springwebmvc_jstl_demo1.model.entity.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping({"/","/books"})
public class BookController {
    List<Book> list = new ArrayList<Book>();

    public BookController() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            list.add(new Book("Nguyễn Mạnh Cường","Lập trình Java",1,250000D,sdf.parse("21/03/2025"),"NXB Giáo Dục"));
            list.add(new Book("Nguyễn Văn Bách","Lập trình C#",2,150000D,sdf.parse("15/11/2025"),"NXB Giáo Dục"));
            list.add(new Book("Phạm Quốc Trung","Lập trình PHP",3,350000D,sdf.parse("04/03/2025"),"NXB Giáo Dục"));
            list.add(new Book("Lý Mạnh Cường","Lập trình Python",4,200000D,sdf.parse("07/06/2025"),"NXB Giáo Dục"));
            list.add(new Book("Trần Tiến Dũng","Lập trình Android",5,120000D,sdf.parse("10/12/2025"),"NXB Giáo Dục"));
            list.add(new Book("Nguyễn Mạnh Cường","Lập trình HTML",6,250000D,sdf.parse("21/03/2025"),"NXB Giáo Dục"));
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
    @GetMapping
    public String books(Model model) {
        model.addAttribute("listBooks", list);
        return "listBooks";
    }

    @GetMapping("/detail")
    public String detail(@RequestParam("bookId")Integer bookId, Model model) {
        Book book = new  Book();
        for(Book b: list){
            if(b.getIsbn()==bookId){
                book=b;
                break;
            }
        }

        model.addAttribute("book",book);
        return "bookDetail";
    }
    @GetMapping("/detailPathVariable/{bookId}")
    public String detailPathVariable(@PathVariable("bookId")Integer bookId, Model model) {
        Book book = new  Book();
        for(Book b: list){
            if(b.getIsbn()==bookId){
                book=b;
                break;
            }
        }

        model.addAttribute("book",book);
        return "bookDetail";
    }

}
