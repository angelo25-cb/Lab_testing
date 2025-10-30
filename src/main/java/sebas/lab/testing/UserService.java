package sebas.lab.testing;

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String getUserName(String userId) {
        User user = userRepository.findById(userId);
        if (user == null) throw new IllegalArgumentException("User not found");
        return user.getName();
    }
}