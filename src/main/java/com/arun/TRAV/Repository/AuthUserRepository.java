    package com.arun.TRAV.Repository;

    import com.arun.TRAV.Users.TRAVAuthUser;
    import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

    public interface AuthUserRepository extends ReactiveMongoRepository<TRAVAuthUser,String> {
    }
