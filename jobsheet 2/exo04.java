public class exo04 {
    public String clubName;
    public int numberMembers;
    public String agencyName;
    public String fandomName;

    public exo04(String clubName, int numberMembers, String agencyName, String fandomName) {
        this.clubName = clubName;
        this.numberMembers = numberMembers;
        this.agencyName = agencyName;
        this.fandomName = fandomName;
    }

    public void performConcert() {
        System.out.println(clubName + " is performing his first concert for " + fandomName + "!!!!");
    }

    public void releaseSong(String songtitle) {
        System.out.println(clubName + " Come back with a song called \"" + songtitle + "\".");
    }

    public void deleteMember(int amount) {
        if (amount > 0 && amount <= numberMembers) {
            numberMembers -= amount;
            System.out.println(amount + " member out of " + clubName + ". Remaining members " + numberMembers + ".");
        } else {
            System.out.println("Invalid number, no change.");
        }
    }

    public void showInfo() {
        System.out.println();
        System.out.println("=========== About EXO ===========");
        System.out.println("Name Grup          : " + clubName);
        System.out.println("Number Members     : " + numberMembers);
        System.out.println("Agency Name        : " + agencyName);
        System.out.println("Fandom Name        : " + fandomName);
        System.out.println("=================================");
        System.out.println();
    }
}