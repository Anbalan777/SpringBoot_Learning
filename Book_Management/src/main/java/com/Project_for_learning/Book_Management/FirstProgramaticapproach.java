package com.Project_for_learning.Book_Management;


import jakarta.transaction.Transaction;
import jakarta.transaction.TransactionManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;

@Component
public class FirstProgramaticapproach {


    PlatformTransactionManager transactionManager;

    public FirstProgramaticapproach(PlatformTransactionManager transactionManager) {
        this.transactionManager = transactionManager;
    }

    public void update_use()

    {
        TransactionStatus status=transactionManager.getTransaction(  null);
        try
        {
            System.out.println("Do Operation");
            transactionManager.commit(status);
        }
        catch (Exception e)
        {
            System.out.println(e);
            transactionManager.rollback(status);
        }
    }

}