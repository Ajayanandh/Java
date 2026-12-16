import java.util.Scanner;

class ParticleNode {
    int mass;
    int velocity;
    ParticleNode next;

    ParticleNode(int mass, int velocity) {
        this.mass = mass;
        this.velocity = velocity;
        this.next = null;
    }
}

class ParticleLinkedList {
    private ParticleNode head;
    private ParticleNode tail;

    void add(int mass, int velocity) {
        ParticleNode newNode = new ParticleNode(mass, velocity);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    long totalMomentum() {
        long total = 0;
        ParticleNode current = head;

        // Momentum of each particle is mass * velocity.
        while (current != null) {
            total += (long) current.mass * current.velocity;
            current = current.next;
        }
        return total;
    }
}

public class Q10ParticleMomentumLinkedList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ParticleLinkedList particles = new ParticleLinkedList();

        for (int i = 0; i < n; i++) {
            int mass = sc.nextInt();
            int velocity = sc.nextInt();
            particles.add(mass, velocity);
        }

        System.out.println(particles.totalMomentum());
        sc.close();
    }
}
