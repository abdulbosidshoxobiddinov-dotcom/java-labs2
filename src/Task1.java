public class Task1 {
}
    static float earthWeightAbdulbosid = 80.0f;
    static float marsGravityAbdulbosid = 0.38f;

    public static void main(String[] args) {

        System.out.println("Earth weight: " + earthWeightAbdulbosid);

        float marsWeightFloatAbdulbosid = earthWeightAbdulbosid * marsGravityAbdulbosid;
        System.out.println("Mars weight (float): " + marsWeightFloatAbdulbosid);

        double marsWeightDoubleAbdulbosid = marsWeightFloatAbdulbosid;
        System.out.printf("Mars weight (double, 4 decimal places): %.4f\n", marsWeightDoubleAbdulbosid);

        int marsWeightIntAbdulbosid = (int) marsWeightDoubleAbdulbosid;
        System.out.println("Converted to int: " + marsWeightIntAbdulbosid);

        char marsWeightCharAbdulbosid = (char) marsWeightIntAbdulbosid;
        System.out.println("Converted to char: " + marsWeightCharAbdulbosid);

        int mathOperationAbdulbosid = marsWeightCharAbdulbosid + 5;
        System.out.println("Char + 5 result (int): " + mathOperationAbdulbosid);
    }

