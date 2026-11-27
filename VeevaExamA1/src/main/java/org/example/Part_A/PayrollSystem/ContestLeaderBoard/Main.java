package org.example.Part_A.PayrollSystem.ContestLeaderBoard;

import java.util.*;

class Participant {
    String username;
    int problemsSolved;
    int penaltyTime;
    int rating;

    Participant(String username, int problemsSolved, int penaltyTime, int rating) {
        this.username = username;
        this.problemsSolved = problemsSolved;
        this.penaltyTime = penaltyTime;
        this.rating = rating;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<Participant> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int solved = sc.nextInt();
            int penalty = sc.nextInt();
            int rating = sc.nextInt();

            list.add(new Participant(name, solved, penalty, rating));
        }

        Collections.sort(list, (a, b) -> {
            if (a.problemsSolved != b.problemsSolved)
                return Integer.compare(b.problemsSolved, a.problemsSolved);

            if (a.penaltyTime != b.penaltyTime)
                return Integer.compare(a.penaltyTime, b.penaltyTime);

            if (a.rating != b.rating)
                return Integer.compare(b.rating, a.rating);

            return a.username.compareTo(b.username);
        });

        for (Participant p : list) {
            System.out.println(p.username + " " + p.problemsSolved + " "
                    + p.penaltyTime + " " + p.rating);
        }

        sc.close();
    }
}