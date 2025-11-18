package com.Bankapp.service;

import com.Bankapp.repository.AddBeneficiaryRepository;

public class AddBeneficiaryService {
    private final AddBeneficiaryRepository addBeneficiaryRepository;

    public AddBeneficiaryService(AddBeneficiaryRepository addBeneficiaryRepository) {
        this.addBeneficiaryRepository = addBeneficiaryRepository;
    }

}
