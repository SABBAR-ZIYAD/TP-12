package com.acme.cxf.security;

import java.io.IOException;
import java.util.Map;
import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.callback.UnsupportedCallbackException;
import org.apache.wss4j.common.ext.WSPasswordCallback;

public class UTPasswordCallback implements CallbackHandler {
    private final Map<String, String> users;

    public UTPasswordCallback(Map<String, String> users) {
        this.users = Map.copyOf(users);
    }

    @Override
    public void handle(Callback[] callbacks) throws IOException, UnsupportedCallbackException {
        for (Callback callback : callbacks) {
            if (callback instanceof WSPasswordCallback passwordCallback) {
                String password = users.get(passwordCallback.getIdentifier());
                if (password != null) {
                    passwordCallback.setPassword(password);
                }
            } else {
                throw new UnsupportedCallbackException(callback);
            }
        }
    }
}
