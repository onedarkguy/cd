interface Employee {
    public void work();

    public void takeBreak();
}

interface Manager {
    public void delegateTask();
}

class TeamLead implements Employee, Manager {

    public void work() {
        System.out.println("TeamLead is working on project tasks.");
    }

    public void takeBreak() {
        System.out.println("TeamLead is taking a short break.");
    }

    public void delegateTask() {
        System.out.println("TeamLead is delegating tasks to team members.");
    }

    public void conductMeeting() {
        System.out.println("TeamLead is conducting a team meeting.");
    }
}

public class EmployeeManager_MultipleInheritence {
    public static void main(String[] args) {
        TeamLead tl = new TeamLead();
        tl.work();
        tl.takeBreak();
        tl.delegateTask();
        tl.conductMeeting();
    }
}
