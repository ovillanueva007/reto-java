
package co.com.bancolombia.model.session.gateway;

import co.com.bancolombia.model.session.model.Session;

public interface SessionWriteGateway {
    void save(Session session);
}
