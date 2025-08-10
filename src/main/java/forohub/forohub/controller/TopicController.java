package forohub.forohub.controller;

import forohub.forohub.dto.CreateTopicDto;
import forohub.forohub.model.Topic;
import forohub.forohub.service.TopicService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/api/topic")
public class TopicController {

    private final TopicService topicService;

    public TopicController(TopicService topicService) {
        this.topicService = topicService;
    }

    @PostMapping()
    public ResponseEntity<CreateTopicDto> createTopic(@RequestBody @Valid CreateTopicDto createTopicDto){
        System.out.println("entro al controlador");
        return ResponseEntity.ok(topicService.createTopic(createTopicDto));
    }


    @GetMapping()
    public ResponseEntity<List<CreateTopicDto>> getAll(){
        return ResponseEntity.ok(topicService.getAllTopics());
    }


    @PutMapping("/{id}")
    public ResponseEntity<CreateTopicDto> update(@PathVariable Long id, @RequestBody CreateTopicDto createTopicDto){
        return ResponseEntity.ok(topicService.updateTopic(id, createTopicDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        System.out.println("entro al controlador");
        topicService.deleteTopic(id);
        return ResponseEntity.noContent().build();
    }


}
