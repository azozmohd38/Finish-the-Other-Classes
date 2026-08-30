package com.cl.demo.services;

import com.cl.demo.DemoApplication;
import com.cl.demo.entities.PhoneNumber;
import com.cl.demo.requestobjects.PhoneNumberCreateRequest;
import com.cl.demo.requestobjects.PhoneNumberUpdateRequest;
import com.cl.demo.utils.HelperUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class PhoneNumberService {

    public PhoneNumber addPhoneNumber(PhoneNumberCreateRequest requestObj) {

        if (requestObj.getPhoneNumber() == null) {
            return new PhoneNumber();
        }

        PhoneNumber phoneNumber = new PhoneNumber();
        phoneNumber.setId(UUID.randomUUID());
        phoneNumber.setIsActive(Boolean.TRUE);
        phoneNumber.setCreatedDate(new Date());

        phoneNumber.setCountryCode(requestObj.getCountryCode());
        phoneNumber.setPhoneNumber(requestObj.getPhoneNumber());

        DemoApplication.PhoneNumber_List.add(phoneNumber);
        return phoneNumber;
    }

    public PhoneNumber getPhoneNumberById(String uuid) {
        for (PhoneNumber p : DemoApplication.PhoneNumber_List) {
            if (p.getId().toString().equals(uuid) && p.getIsActive()) {
                return p;
            }
        }
        return new PhoneNumber();
    }

    public List<PhoneNumber> getAllPhoneNumbers() {
        List<PhoneNumber> resultList = new ArrayList<>();
        for (PhoneNumber p : DemoApplication.PhoneNumber_List) {
            if (p.getIsActive()) {
                resultList.add(p);
            }
        }
        return resultList;
    }

    public PhoneNumber updatePhoneNumber(PhoneNumberUpdateRequest updateObj) {
        PhoneNumber phoneNumber = getPhoneNumberById(updateObj.getUuid());
        if (phoneNumber == null || phoneNumber.getId() == null || !phoneNumber.getIsActive()) {
            return phoneNumber;
        }
        DemoApplication.PhoneNumber_List.remove(phoneNumber);

        if (updateObj.getCountryCodeToUpdate() != null) {
            phoneNumber.setCountryCode(HelperUtils.compare(phoneNumber.getCountryCode(), updateObj.getCountryCodeToUpdate()));
        }
        if (updateObj.getPhoneNumberToUpdate() != null) {
            phoneNumber.setPhoneNumber(updateObj.getPhoneNumberToUpdate());
        }
        phoneNumber.setUpdatedDate(new Date());

        DemoApplication.PhoneNumber_List.add(phoneNumber);
        return phoneNumber;
    }

    public Boolean deleteById(String uuid) {
        PhoneNumber phoneNumber = getPhoneNumberById(uuid);
        if (phoneNumber == null || phoneNumber.getId() == null || !phoneNumber.getIsActive()) {
            return false;
        } else {
            DemoApplication.PhoneNumber_List.remove(phoneNumber);
            phoneNumber.setIsActive(false);
            DemoApplication.PhoneNumber_List.add(phoneNumber);
            return true;
        }
    }
}