package com.salma.service_a.service;

import com.salma.service_a.model.Transaction;
import com.salma.service_a.grpc.ResourceGrpcClient;
import com.salma.service_a.websocket.TransactionEvent;
import com.salma.service_a.websocket.WebSocketNotificationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class TransactionService {

    private final List<Transaction> transactions = new ArrayList<>();

    private final ResourceGrpcClient resourceGrpcClient;
    private final WebSocketNotificationService notificationService;


    @Autowired
    public TransactionService(
            ResourceGrpcClient resourceGrpcClient,
            WebSocketNotificationService notificationService) {

        this.resourceGrpcClient = resourceGrpcClient;
        this.notificationService = notificationService;
    }


    public boolean addTransaction(Transaction transaction) {


        if (transaction.getSeats() > 5) {
            return false;
        }


        try {

            var response =
                    resourceGrpcClient.reserveCapacity(
                            transaction.getResourceId(),
                            transaction.getSeats()
                    );


            if (!response.getSuccess()) {
                return false;
            }


        } catch (Exception e) {

            return false;
        }



        for (Transaction t : transactions) {

            if (t.isActive()
                    && transaction.isActive()
                    && t.getTeamId().equals(transaction.getTeamId())
                    && t.getCourseId().equals(transaction.getCourseId())) {

                return false;
            }
        }



        transactions.add(transaction);



        notificationService.sendTransactionEvent(
                new TransactionEvent(
                        transaction.getTransactionId(),
                        transaction.getResourceId(),
                        "CREATED",
                        0
                )
        );


        return true;
    }



    public List<Transaction> getAllTransactions() {

        return transactions;
    }



    public Transaction getTransactionById(String id) {

        for (Transaction transaction : transactions) {

            if (transaction.getTransactionId().equals(id)) {

                return transaction;
            }
        }

        return null;
    }




    public boolean updateTransaction(String id, Transaction updatedTransaction) {


        for (Transaction transaction : transactions) {


            if (transaction.getTransactionId().equals(id)) {



                if (updatedTransaction.getSeats() > 5) {

                    return false;
                }




                for (Transaction t : transactions) {


                    if (!t.getTransactionId().equals(id)
                            && t.isActive()
                            && updatedTransaction.isActive()
                            && t.getTeamId().equals(updatedTransaction.getTeamId())
                            && t.getCourseId().equals(updatedTransaction.getCourseId())) {


                        return false;
                    }
                }





                transaction.setResourceId(updatedTransaction.getResourceId());
                transaction.setOperation(updatedTransaction.getOperation());
                transaction.setUserId(updatedTransaction.getUserId());
                transaction.setCourseId(updatedTransaction.getCourseId());
                transaction.setTeamId(updatedTransaction.getTeamId());
                transaction.setSeats(updatedTransaction.getSeats());
                transaction.setActive(updatedTransaction.isActive());




                notificationService.sendTransactionEvent(
                        new TransactionEvent(
                                transaction.getTransactionId(),
                                transaction.getResourceId(),
                                "UPDATED",
                                0
                        )
                );



                return true;
            }
        }


        return false;
    }





    public boolean deleteTransaction(String id) {


        Transaction transaction = getTransactionById(id);



        if (transaction != null) {


            boolean removed = transactions.remove(transaction);



            if (removed) {


                notificationService.sendTransactionEvent(
                        new TransactionEvent(
                                transaction.getTransactionId(),
                                transaction.getResourceId(),
                                "DELETED",
                                0
                        )
                );

            }


            return removed;
        }



        return false;
    }

}