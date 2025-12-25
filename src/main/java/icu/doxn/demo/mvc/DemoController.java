package icu.doxn.rulejava.mvc;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
@Slf4j
public class DemoController {

    @GetMapping("/echo")
    public String Echo(@RequestParam String message) {
        log.info("input: {}", message);
        return message;
    }
    @PostMapping("/note")
    public String saveNote(@RequestBody NoteModel note) {
        // 直接通过note.title()、note.content()、note.author()获取字段值
        log.info("接收的Note标题：{}", note.title());
        log.info("接收的Note作者：{}", note.author());
        log.info("完整Note信息：{}", note); // record自动生成toString()

        return "Note保存成功！标题：" + note.title() + "，作者：" + note.author();
    }

}
