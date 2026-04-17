package com.example.useraysnchronousservicedemo.repository;

import com.example.useraysnchronousservicedemo.models.RequestStatus;
import org.springframework.stereotype.Repository;

/**
 * @todo actually set up sql database and implement logic
 */
@Repository
public class RequestStatusRepository {
    public void insertNewRequestStatus(final RequestStatus requestStatus) {}

    public void updateRequestStatus(final RequestStatus requestStatus) {}

    public RequestStatus getRequest(final String uuid) {return null;}
}
