package forohub.forohub.service;

import forohub.forohub.dto.CreateTopicDto;
import forohub.forohub.model.Course;
import forohub.forohub.model.Topic;
import forohub.forohub.model.User;
import forohub.forohub.repository.CourseRepository;
import forohub.forohub.repository.TopicRepository;
import forohub.forohub.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.lang.reflect.Array;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TopicService {

    private final TopicRepository topicRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public CreateTopicDto createTopic(CreateTopicDto createTopicDto){

        Optional<Course> courseByName = this.courseRepository.findByNameIgnoreCase(createTopicDto.getCourse());
        if (!courseByName.isPresent()) {
            throw  new RuntimeException("Course not found");

        }
        Optional<User> userByEmail = this.userRepository.findByNameIgnoreCase(createTopicDto.getAuthor());
        if(!userByEmail.isPresent() || (!userByEmail.isPresent() && !userByEmail.get().getProfiles().contains("AUTHOR"))){
            throw new RuntimeException("author not found");
        }

        Optional<Topic> topicByTitle =this.topicRepository.findByTitleAndMessage(createTopicDto.getTitle(), createTopicDto.getMessage());

        if(topicByTitle.isPresent()){
            throw new RuntimeException("Topic already exists with tihs title");
        }

        Topic topic = new Topic(createTopicDto.getTitle(), createTopicDto.getMessage(), userByEmail.get(), courseByName.get());
        Topic newTopic =  this.topicRepository.save(topic);
        CreateTopicDto topicDto = new CreateTopicDto(newTopic.getTitle(), newTopic.getMessage(), newTopic.getAuthor().getName(), newTopic.getCourse().getName());
        return topicDto;

    }


    public List<CreateTopicDto> getAllTopics(){
        return this.topicRepository.findAll().stream()
                .map(topic -> new CreateTopicDto(topic.getTitle(), topic.getMessage(), topic.getAuthor().getName(), topic.getCourse().getName()))
                .toList();
    }

    public CreateTopicDto updateTopic(Long topicId, CreateTopicDto updateTopicDto) {
        Optional<Topic> existingTopic = this.topicRepository.findById(topicId);
        if (!existingTopic.isPresent()) {
            throw new RuntimeException("Topic not found");
        }

        Optional<Course> courseByName = this.courseRepository.findByNameIgnoreCase(updateTopicDto.getCourse());
        if (!courseByName.isPresent()) {
            throw new RuntimeException("Course not found");
        }

        Optional<User> userByEmail = this.userRepository.findByNameIgnoreCase(updateTopicDto.getAuthor());
        if (!userByEmail.isPresent() || !userByEmail.get().getProfiles().contains("AUTHOR")) {
            throw new RuntimeException("Author not found or not authorized");
        }

        Topic topic = existingTopic.get();
        topic.setTitle(updateTopicDto.getTitle());
        topic.setMessage(updateTopicDto.getMessage());
        topic.setAuthor(userByEmail.get());
        topic.setCourse(courseByName.get());

        Topic updatedTopic = this.topicRepository.save(topic);
        return new CreateTopicDto(updatedTopic.getTitle(), updatedTopic.getMessage(), updatedTopic.getAuthor().getName(), updatedTopic.getCourse().getName());
    }
    public void deleteTopic(Long topicId){
        System.out.println("isk delete service");
        Optional<Topic> topicById = this.topicRepository.findById(topicId);
        if (!topicById.isPresent()) {
            throw new RuntimeException("Topic not found");
        }

        this.topicRepository.deleteById(topicId);
    }



}
