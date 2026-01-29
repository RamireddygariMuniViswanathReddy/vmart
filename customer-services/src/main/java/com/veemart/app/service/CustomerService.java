package com.veemart.app.service;

import com.veemart.app.dao.AddressInfo;
import com.veemart.app.dao.CustomerInfo;
import com.veemart.app.dao.CustomerSignIn;
import com.veemart.app.dao.SignInDao;
import com.veemart.app.entity.Address;
import com.veemart.app.entity.CartProductsIds;
import com.veemart.app.entity.Customer;
import com.veemart.app.entity.SessionEntity;
import com.veemart.app.mapper.CustomerMapper;
import com.veemart.app.repository.AddressRepository;
import com.veemart.app.repository.CustomerRepository;
//import com.veemart.app.repository.CustomerSessionRepository;
import com.veemart.app.repository.SessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class CustomerService {
    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private CustomerMapper customerMapper;
    @Autowired
    private SessionRepository sessionRepository;

    @Transactional
    public String customerAccountCreation(CustomerInfo customerInfo) {
        Customer customer = customerMapper.mapCustomerEntity(customerInfo);
        customerRepository.save(customer);

        List<AddressInfo> addressInfoList = customerInfo.getAddress();
        for (AddressInfo addressInfo : addressInfoList) {
            Address address = customerMapper.mapAddressEntity(addressInfo);
            address.setCustomer(customer);
            addressRepository.save(address);

        }
        SessionEntity sessionEntity = new SessionEntity();
        String sessionId=UUID.randomUUID().toString();
        sessionEntity.setCustomerId(customer.getId());

        sessionEntity.setCartProductsIds(new ArrayList<>());
        sessionEntity.setWishListIds(new ArrayList<>());
        sessionEntity.setOrderIds(new ArrayList<>());
        sessionEntity.setSessionStatus("Close");
        sessionRepository.save(sessionEntity);
        return "Customer Account Created";
    }

    @Transactional(readOnly = true)
    public CustomerInfo getCustomerInfo(String mobileNo) {
        Customer customer = customerRepository.findByPhoneNoOrEmail(mobileNo);
        CustomerInfo customerInfo = customerMapper.mapCustomerInfo(customer);

        List<AddressInfo> addressInfoList = new ArrayList<>();

        List<Address> addresses = customer.getAddresses();
        for (Address address : addresses) {
            AddressInfo addressInfo = customerMapper.mapAddressInfo(address);
            addressInfoList.add(addressInfo);
        }
        customerInfo.setAddress(addressInfoList);
        return customerInfo;
    }


    @Transactional
    public String deleteCustomerByMobileNo(String mobileNo) {
        Customer customer = customerRepository.findByPhoneNoOrEmail(mobileNo);
        customerRepository.deleteById(customer.getId());
        return "Customer Deleted Successfully";
    }

    @Transactional
    public String updateCustomerInfo(CustomerInfo customerInfo) {
        Customer customer = customerRepository.findByPhoneNoOrEmail(customerInfo.getPhone());
        if (customer == null) {
            throw new RuntimeException("customer not found");
        } else {
            customerMapper.mapCustome(customer, customerInfo);
        }
        return "Customer Updated Successfully";
    }

    @Transactional
    public String updateExistingAddress(CustomerInfo customerInfo) {
        Customer customer = customerRepository.findByPhoneNoOrEmail(customerInfo.getPhone());
        if (customer == null) {
            throw new RuntimeException("Address not found with phone no: " + customerInfo.getPhone());
        } else {
            List<AddressInfo> addressInfoList = customerInfo.getAddress();
            List<Address> addressList = customer.getAddresses();

            for (AddressInfo addressInfo : addressInfoList) {
                Optional<Address> addressOptional = addressList.stream().filter(address -> Objects.equals(address.getAddressType(), addressInfo.getAddressType())).findFirst();
                if (addressOptional.isPresent()) {
                    Address address = addressOptional.get();
                    customerMapper.mapAddress(address, addressInfo);
                }
            }
        }
        return "Address Updated Successfully";
    }

    @Transactional
    public String updateNewAddress(CustomerInfo customerInfo, String mobileNo) {
        System.out.println(customerInfo.toString());
        Customer customer = customerRepository.findByPhoneNoOrEmail(mobileNo);
        System.out.println(customer.toString());
        if (customer == null) {
            throw new RuntimeException("Customer not found with phone no: " + customerInfo.getPhone());
        } else {
            List<AddressInfo> addressInfoList = customerInfo.getAddress();
            List<Address> addressList = customer.getAddresses();
            addressInfoList.removeIf(addressInfo -> addressList.stream().anyMatch(address -> Objects.equals(address.getAddressType(), addressInfo.getAddressType())));
            for (AddressInfo addressInfo : addressInfoList) {
                for (AddressInfo addressinfo : addressInfoList) {
                    Address address = customerMapper.mapAddressEntity(addressInfo);
                    address.setCustomer(customer);
                    addressList.add(address);
                }
            }
        }
        return "Address Updated Successfully";
    }

    @Transactional
    public String deleteExistingAddress(String mobileNo, String addressType) {
        Customer customer = customerRepository.findByPhoneNoOrEmail(mobileNo);
        List<Address> addressList = customer.getAddresses();
        Optional<Address> addressOptional = addressList.stream().filter(address -> address.getAddressType().equals(addressType)).findAny();
        if (addressOptional.isPresent()) {
            addressList.remove(addressOptional.get());
        } else {
            throw new RuntimeException("Address not found with Address Type: " + addressType);
        }
        return "Address Deleted Successfully";
    }
    @Transactional
    public CustomerSignIn signIn(SignInDao signInDao) {
        CustomerSignIn customerSignIn = new CustomerSignIn();
        String msg=null;
       Customer customer= customerRepository.findByPhoneNoOrEmail(signInDao.getMobileOrEmail());
       if(customer.password.equals(signInDao.getPassword())){
           customerSignIn.setMsg("Customer Sign In Successfully");
           customerSignIn.setCustomerId(customer.getId());

       }else{
          customerSignIn.setMsg("Customer Sign In Failed");
       }
      return customerSignIn;
    }

}
