package behavioral.chainOfResponsibility;

public class SimpleExample {
    public static void main(String[] args) {
        Approver teamLead = new TeamLead();
        Approver manager = new Manager();
        Approver director = new Director();

        teamLead.setNext(manager);
        manager.setNext(director);

        teamLead.approve(new Expense(500));
        teamLead.approve(new Expense(7000));
        teamLead.approve(new Expense(50000));
    }
}

// Handler interface
abstract class Approver {
    protected Approver next;

    public void setNext(Approver next) {
        this.next = next;
    }

    public void approve(Expense expense) {
        if(canApprove(expense)) {
            processApproval(expense);
        }else if(next != null) {
            next.approve(expense);
        }else {
            System.out.println("no one can approve this expense");
        }
    }

    protected abstract boolean canApprove(Expense expense);
    protected abstract void processApproval(Expense expense);
}


// Concrete Handler
class TeamLead extends Approver {
    @Override
    protected boolean canApprove(Expense expense) {
        return expense.getAmount() <= 1000;
    }

    @Override
    protected void processApproval(Expense expense) {
        System.out.println("Team lead approved $" + expense.getAmount());
    }
}

class Manager extends Approver {
    @Override
    protected boolean canApprove(Expense expense) {
        return expense.getAmount() <= 10000;
    }

    @Override
    protected void processApproval(Expense expense) {
        System.out.println("Team lead approved $" + expense.getAmount());
    }
}

class Director extends Approver {
    @Override
    protected boolean canApprove(Expense expense) {
        return true; // unlimited
    }

    @Override
    protected void processApproval(Expense expense) {
        System.out.println("Team lead approved $" + expense.getAmount());
    }
}

// Expense object(the request)
class Expense {
    private final double amount;

    public Expense(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }
}