package com.example.testmodule_4.Controller;

import com.example.testmodule_4.Domain.Customer;
import com.example.testmodule_4.Domain.Transaction;
import com.example.testmodule_4.Service.CustomerService;
import com.example.testmodule_4.Service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class TransactionController {

    private final TransactionService transactionService;
    private final CustomerService customerService;

    public TransactionController(TransactionService transactionService, CustomerService customerService) {
        this.transactionService = transactionService;
        this.customerService = customerService;
    }

    @GetMapping("/")
    public String getHomePage(Model model) {
        List<Transaction> transactions = this.transactionService.getTransactions();
        model.addAttribute("transactions", transactions);
        return "home";
    }
    @GetMapping("/create")
    public String create(Model model) {
        List<Customer> customers = this.customerService.getAllCustomers();
        model.addAttribute("transaction", new Transaction());
        model.addAttribute("customers", customers);
        return "create";
    }

    @PostMapping("/create")
    public String createTransaction(Model model, @ModelAttribute("transaction")@Valid Transaction transaction, BindingResult bindingResult) {
        List<FieldError> errors = bindingResult.getFieldErrors();
        for (FieldError error : errors ) {
            System.out.println (error.getField() + " - " + error.getDefaultMessage());
        }
        if(bindingResult.hasErrors()) {
            return "create";
        }
        this.transactionService.saveTransaction(transaction);
        return "redirect:/";
    }

    @GetMapping("/transaction/{id}")
    public String getTransaction(Model model, @PathVariable long id) {
        Transaction transaction = this.transactionService.getTransactionById(id);
        model.addAttribute("transaction", transaction);
        return "transaction-details";
    }

    @PostMapping("/delete/{id}")
    public String delete(Model model, @PathVariable long id) {
        Transaction transaction = this.transactionService.getTransactionById(id);
        model.addAttribute("transaction", transaction);
        this.transactionService.deleteTransaction(id);
        return "redirect:/";
    }

    @GetMapping("/delete")
    public String deleteTransaction(Model model, @PathVariable long id) {
        return "delete";
    }
}
