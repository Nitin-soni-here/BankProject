package com.Bankapp.controller;

import com.Bankapp.dto.AddBeneficiaryDTO;
import com.Bankapp.entity.AddBeneficiary;
import com.Bankapp.repository.AddBeneficiaryRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller()
@RequestMapping("/api/beneficiaries")
public class AddBeneficaryController {
    private final AddBeneficiaryRepository addBeneficiaryRepository;

    public AddBeneficaryController(AddBeneficiaryRepository addBeneficiaryRepository) {
        this.addBeneficiaryRepository = addBeneficiaryRepository;
    }

    @PostMapping("/addBeneficiary")
    public String saveBeneficiary(@ModelAttribute AddBeneficiaryDTO beneficiary, HttpSession session) {

        Long userId = (Long) session.getAttribute("userId");
        beneficiary.setUserId(userId);

        if (!beneficiary.getAccountNumber().equals(beneficiary.getConfirmAccount())) {
            throw new RuntimeException("Account numbers do not match");
        }
        AddBeneficiary bene = new AddBeneficiary();
        bene.setUserId(beneficiary.getUserId());
        bene.setHolderName(beneficiary.getHolderName());
        bene.setAccountNumber(beneficiary.getAccountNumber());
        bene.setBankName(beneficiary.getBankName());
        bene.setNickname(beneficiary.getNickname());
        bene.setMobile(beneficiary.getMobile());
        addBeneficiaryRepository.save(bene);

        return "redirect:/api/users/contact";
    }
}
