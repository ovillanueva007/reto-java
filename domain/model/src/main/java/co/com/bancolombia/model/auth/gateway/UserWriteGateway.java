
package co.com.bancolombia.model.auth.gateway;

import co.com.bancolombia.model.auth.model.User;

public interface UserWriteGateway {
    void save(User user);
}
