package school.hei.examenfinal.repository;

import school.hei.examenfinal.model.User;

public interface UserRepository {

    User findById(String id);

}