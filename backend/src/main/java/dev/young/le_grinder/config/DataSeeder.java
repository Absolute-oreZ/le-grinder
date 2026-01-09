package dev.young.le_grinder.config;

import dev.young.le_grinder.entity.*;
import dev.young.le_grinder.enums.ProgrammingLanguage;
import dev.young.le_grinder.enums.ProblemDifficulty;
import dev.young.le_grinder.enums.SubmissionStatus;
import dev.young.le_grinder.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.*;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ProblemRepository problemRepository;
    private final TestCaseRepository testCaseRepository;
    private final SubmissionRepository submissionRepository;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        seedUsers();
        seedProblems();
    }

    private void seedUsers() {
        if (userRepository.count() > 0) return;

        List<User> users = List.of(
                User    .builder().email("alice@example.com").build(),
                User.builder().email("bob@example.com").build(),
                User.builder().email("charlie@example.com").build()
        );

        userRepository.saveAll(users);
    }

    private void seedProblems() {
        if (problemRepository.count() > 0) return;

        List<User> users = userRepository.findAll();

        for (int i = 1; i <= 5; i++) {
            Problem problem = Problem.builder()
                    .title("Sample Problem " + i)
                    .slug("sample-problem-" + i)
                    .problemDifficulty(ProblemDifficulty.EASY)
                    .originalDescription("This is the original description of problem " + i)
                    .paraphrasedDescription("Paraphrased description of problem " + i)
                    .topics(Set.of("arrays", "math"))
                    .functionName("solve")
                    .createdDate(Instant.now())
                    .lastModifiedDate(Instant.now())
                    .build();

            problemRepository.save(problem);

            // create 50 test cases
            List<TestCase> testCases = new ArrayList<>();
            for (int t = 1; t <= 50; t++) {
                Map<String, Object> inputData = new HashMap<>();
                inputData.put("input", t);
                Map<String, Object> expectedOutput = new HashMap<>();
                expectedOutput.put("output", t * 2);

                TestCase testCase = TestCase.builder()
                        .problem(problem)
                        .inputData(inputData)
                        .expectedOutput(expectedOutput)
                        .build();

                testCases.add(testCase);
            }
            testCaseRepository.saveAll(testCases);

            for (int s = 0; s < 2; s++) {
                User user = users.get(s % users.size());

                Submission submission = Submission.builder()
                        .problem(problem)
                        .user(user)
                        .programmingLanguage(ProgrammingLanguage.JAVA)
                        .code("// sample code for problem " + i + " by " + user.getEmail())
                        .status(SubmissionStatus.ACCEPTED)
                        .runtimeMs(new Random().nextInt(100))
                        .createdAt(Instant.now())
                        .build();

                submissionRepository.save(submission);
            }
        }
    }
}