class VoterAgeLimitException extends Exception {
    public VoterAgeLimitException(String message) {
        super(message);
    }
}
public class dev {
    static void checkVotingEligibility(int age) throws VoterAgeLimitException {
        if (age < 18) {
            throw new VoterAgeLimitException("You are not eligible to vote. Minimum age is 18.");
        } else {
            System.out.println("You are eligible to vote.");
        }
    }

    public static void main(String[] args) {
        int age = 16; // Example age for testing
        try {
            checkVotingEligibility(age);
        } catch (VoterAgeLimitException e) {
            System.out.println(e.getMessage());
        }
    }
}