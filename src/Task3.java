public class Task3 {

    public static void main(String[] args) {

        int amountOfBricks = 75;
        int containerCapacity = 8;

        int fullContainers = amountOfBricks / containerCapacity;
        int remainingBlocks = amountOfBricks % containerCapacity;

        int totalContainers;

        if (remainingBlocks > 0) {
            totalContainers = fullContainers + 1;
        } else {
            totalContainers = fullContainers;
        }

        System.out.println("Total bricks: " + amountOfBricks);
        System.out.println("Container capacity: " + containerCapacity);
        System.out.println("Full containers: " + fullContainers);
        System.out.println("Total containers needed: " + totalContainers);
        System.out.println("Blocks in not full container: " + remainingBlocks);
    }
}
