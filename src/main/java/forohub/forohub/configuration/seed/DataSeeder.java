package forohub.forohub.configuration.seed;

import forohub.forohub.model.Course;
import forohub.forohub.model.Profile;
import forohub.forohub.model.User;
import forohub.forohub.repository.CourseRepository;
import forohub.forohub.repository.ProfileRepository;
import forohub.forohub.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ProfileRepository profileRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final PasswordEncoder passwordEncoder;


    @Override
    public void run(String... args) {
        if (profileRepository.count() == 0) {
            Profile adminProfile = profileRepository.save(new Profile("ADMIN"));
            Profile userProfile = profileRepository.save(new Profile("USER"));
            Profile authorProfile = profileRepository.save(new Profile("AUTHOR"));
            System.out.println("✅ Perfiles creados");

            User admin = new User();
            admin.setName("Admin");
            admin.setEmail("admin@forohub.com");
            admin.setPassword(passwordEncoder.encode("admin123"));

            User author = new User();
            author.setName("author");
            author.setEmail("author@forohub.com");
            author.setPassword(passwordEncoder.encode("admin123"));

            Set<Profile> profilesAdmin = new HashSet<>();
            profilesAdmin.add(adminProfile);
            admin.setProfiles(profilesAdmin);

            Set<Profile> profilesAuthor = new HashSet<>();
            profilesAuthor.add(authorProfile);
            author.setProfiles(profilesAuthor);

            userRepository.save(admin);
            userRepository.save(author);

            for (int i = 0; i < 10; i++) {
                User otherAuthor = new User();
                otherAuthor.setName("author" + i);
                otherAuthor.setEmail("author" + i + "@forohub.com");
                otherAuthor.setPassword(passwordEncoder.encode("admin123"));

                Set<Profile> profilesOtherAuthor = new HashSet<>();
                profilesOtherAuthor.add(authorProfile);
                otherAuthor.setProfiles(profilesOtherAuthor);

                userRepository.save(otherAuthor);
            }

            System.out.println("✅ 11 autores creados");

            for (int i = 0; i < 10; i++) {
                Course course = new Course();
                course.setName("curso" + i);
                courseRepository.save(course);
            }

            System.out.println("✅ 10 cursos creados");
        }
    }
}