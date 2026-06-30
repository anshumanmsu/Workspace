package com.kodewala.checkedd2;

class OrderNotFoundException extends Exception {

    public OrderNotFoundException(String message) {
        super(message);
    }
}

class IdNotFoundException extends Exception {

    public IdNotFoundException(String message) {
        super(message);
    }
}

class Account {

    public void getAccount() throws IdNotFoundException {

        if (true) {

            throw new IdNotFoundException("Id Not Found");
        }
    }
}

class Order {

    public void getOrder()throws OrderNotFoundException, IdNotFoundException {

        Account acc = new Account();

        acc.getAccount();

        throw new OrderNotFoundException("Order Not Found");
    }
}

public class Driver {

    public static void main(String[] args) {

        try {

            Order o = new Order();

            o.getOrder();
        }

        catch (IdNotFoundException e) {

            e.printStackTrace();
        }

        catch (OrderNotFoundException e) {

            e.printStackTrace();
        }
    }
}