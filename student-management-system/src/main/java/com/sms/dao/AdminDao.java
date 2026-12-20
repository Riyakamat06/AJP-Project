package com.sms.dao;

import com.sms.model.Admin;

public interface AdminDao {
    Admin findByUsername(String username);
}
