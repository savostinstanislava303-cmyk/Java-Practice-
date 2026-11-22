package practice10;

public class task31 {
    static class Matrix2x2 {
        protected double a11, a12, a21, a22;
        public Matrix2x2(double a11, double a12,
                         double a21, double a22) {
            this.a11 = a11;
            this.a12 = a12;
            this.a21 = a21;
            this.a22 = a22;
        }
        public double determinant() {
            return a11 * a22 - a12 * a21;
        }
        public void printMatrix() {
            System.out.println(a11 + "  " + a12);
            System.out.println(a21 + "  " + a22);
        }
    }
    interface InvertibleMatrix {
        Matrix2x2 inverse();
    }
    interface OrthogonalMatrix {
        boolean checkOrthogonality();
    }
    static class RotationMatrix2x2 extends Matrix2x2
            implements InvertibleMatrix, OrthogonalMatrix {
        public RotationMatrix2x2(double angle) {
            super(
                Math.cos(angle), -Math.sin(angle),
                Math.sin(angle), Math.cos(angle)
            );
        }
        @Override
        public Matrix2x2 inverse() {
            return new Matrix2x2(a11, a21, a12, a22);
        }
        @Override
        public boolean checkOrthogonality() {
            double row1 = a11 * a11 + a12 * a12;
            double row2 = a21 * a21 + a22 * a22;
            double dotProduct = a11 * a21 + a12 * a22;

            return Math.abs(row1 - 1) < 1e-9
                    && Math.abs(row2 - 1) < 1e-9
                    && Math.abs(dotProduct) < 1e-9;
        }
    }
    static class SingularMatrix2x2 extends Matrix2x2 {
        public SingularMatrix2x2() {
            super(1, 2, 2, 4);
        }
    }
    public static void main(String[] args) {
        Matrix2x2[] matrices = {
            new RotationMatrix2x2(Math.PI / 4),
            new SingularMatrix2x2(),
            new RotationMatrix2x2(Math.PI / 2)
        };
        for (Matrix2x2 m : matrices) {
            System.out.println("\nМатриця:");
            m.printMatrix();
            System.out.println("Визначник: " + m.determinant());
            if (m instanceof InvertibleMatrix inv) {
                System.out.println("Матриця має обернену.");
                Matrix2x2 inverse = inv.inverse();
                System.out.println("Обернена матриця:");
                inverse.printMatrix();
            } else {
                System.out.println("Матриця не має оберненої.");
            }
            if (m instanceof OrthogonalMatrix orth) {
                System.out.println(
                    "Ортогональна: " + orth.checkOrthogonality()
                );

            } else {
                System.out.println("Не підтримує перевірку ортогональності.");
            }
        }
    }
}
