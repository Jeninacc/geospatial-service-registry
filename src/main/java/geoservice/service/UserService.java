package geoservice.service;

import geoservice.model.User;
import geoservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

     @Autowired
     UserRepository userRepository;


    public User createUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void deleteUser(String id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found");
        }
        userRepository.deleteById(id);
    }

    public User updateUser(String id, User updatedUser) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (updatedUser.getName() != null)
            user.setName(updatedUser.getName());

        if (updatedUser.getLat() !=null)
            user.setLat(updatedUser.getLat());

        if (updatedUser.getLng() != null)
            user.setLng(updatedUser.getLng());

        if (updatedUser.getServiceRadius() != null)
            user.setServiceRadius(updatedUser.getServiceRadius());

        return userRepository.save(user);
    }

    public List<User> findProviders(double lat, double lng) {
        return userRepository.findAll()
                .stream()
                .filter(user -> {
                    double distance = calculateDistance(
                            lat, lng,
                            user.getLat(), user.getLng()
                    );
                    return distance <= user.getServiceRadius();
                })
                .collect(Collectors.toList());
    }

    public double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        final int EARTH_RADIUS = 6371;

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        lat1 = Math.toRadians(lat1);
        lat2 = Math.toRadians(lat2);

        double a = Math.pow(Math.sin(dLat / 2), 2)
                + Math.cos(lat1) * Math.cos(lat2)
                * Math.pow(Math.sin(dLon / 2), 2);

        double c = 2 * Math.asin(Math.sqrt(a));

        return EARTH_RADIUS * c;
    }
}