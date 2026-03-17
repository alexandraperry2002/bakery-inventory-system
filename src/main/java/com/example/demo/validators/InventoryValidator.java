package com.example.demo.validators;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 *
 *
 *
 *
 */
public class InventoryValidator implements ConstraintValidator<ValidInventory, Part> {

    @Override
    public void initialize(ValidInventory constraintAnnotation) {
        //ConstraintValidator.super.initialize(constraintAnnotation);
    }


    @Override
    public boolean isValid(Part part, ConstraintValidatorContext context) {

        if (part == null) return true;

        boolean valid = true;

        context.disableDefaultConstraintViolation();

        if (part.getMinInv() > part.getMaxInv()) {
            context.buildConstraintViolationWithTemplate(
                            "Minimum inventory cannot be greater than Maximum inventory.")
                    .addPropertyNode("minInv")
                    .addConstraintViolation();
            valid = false;
        }

        if (part.getInv() < part.getMinInv()) {
            context.buildConstraintViolationWithTemplate(
                            "Inventory is below the Minimum allowed.")
                    .addPropertyNode("inv")
                    .addConstraintViolation();
            valid = false;
        }

        if (part.getInv() > part.getMaxInv()) {
            context.buildConstraintViolationWithTemplate(
                            "Inventory is greater than the Maximum allowed.")
                    .addPropertyNode("inv")
                    .addConstraintViolation();
            valid = false;
        }

        return valid;
    }
}