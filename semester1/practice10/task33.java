package practice10;
import java.util.Arrays;
    class FinalCalibrationTable{
     public static final double GRAVITY_G = 9.80665;
     private final String sensorSerial;
     private final double[] coefficients;
      public FinalCalibrationTable(String sensorSerial, double[] coefficients) {
          this.sensorSerial = sensorSerial;
           this.coefficients = Arrays.copyOf(
                coefficients, coefficients.length);
      }
       public String getSensorSerial() {
        return sensorSerial;
    }
    public double[] getCoefficients() {
        return Arrays.copyOf(coefficients, coefficients.length);
    }
    public void showInfo() {
        System.out.println("Серійний номер: " + sensorSerial);
        System.out.println("Коефіцієнти: "
                + Arrays.toString(coefficients));
    }
}

public class task33 {
    public static void main(String[] args) {
        System.out.println("=== FINAL MECHANICS DEMO ===");
        System.out.println("\n1. Статична константа:");
        System.out.println("Gravity G = "
                + FinalCalibrationTable.GRAVITY_G);
        System.out.println("\n2. Blank final поле:");
        double[] values = {1.5, 2.5, 3.5};
        FinalCalibrationTable table =
                new FinalCalibrationTable("SENSOR-001", values);
        table.showInfo();
        System.out.println("\n3. Final посилання на масив:");
        values[0] = 999.0;
        System.out.println("Початковий масив після зміни: "
                + Arrays.toString(values));
        System.out.println("Масив всередині об'єкта: "
                + Arrays.toString(table.getCoefficients()));
        double[] externalCopy = table.getCoefficients();
        externalCopy[1] = 777.0;
        System.out.println("Зовнішня копія після зміни: "
                + Arrays.toString(externalCopy));
        System.out.println("Оригінальний масив об'єкта: "
                + Arrays.toString(table.getCoefficients()));
    }
    }

