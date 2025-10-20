package persistentdata.serialization;

import dao.model.User;

import java.util.UUID;

/**
 * Converts between User and String[] by converting each field of Post
 * (UUID, role, username, password) to a string, which becomes one of the entries
 * within the array
 */
public class UserSerializer implements Serializer<User, String[]> {
	@Override
	public String[] serialize(User object) {
		return new String[] {object.id().toString(), object.role().toString(), object.username(), object.password()};
	}

	@Override
	public User deserialize(String[] data) {
		return new User(UUID.fromString(data[0]), User.Role.valueOf(data[1]), data[2], data[3]);
	}
}
