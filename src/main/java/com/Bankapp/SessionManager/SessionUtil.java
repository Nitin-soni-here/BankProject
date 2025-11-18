package com.Bankapp.SessionManager;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;

@Component
public class SessionUtil {

    private final HttpSession session;

    public SessionUtil(HttpSession session) {
        this.session = session;
    }

    public Long getUserId() {
        return (Long) session.getAttribute("userId");
    }

    public void setUserId(Long userId) {
        session.setAttribute("userId", userId);
    }

    public void clear() {
        session.invalidate();
    }
}

