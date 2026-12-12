package il.ac.tau.cs.software1.polynomial;

public class Polynomial {

	private double[] coefficients;

	public Polynomial() {
		coefficients = new double[]{0.0};
	}

	public Polynomial(double[] coefficients) {
		this.coefficients = new double[coefficients.length];
        for (int i = 0; i < coefficients.length; i++) {
            this.coefficients[i] = coefficients[i];
        }
	}

	public int getDegree() {
		for (int i = coefficients.length - 1; i > 0; i--) {
            if (coefficients[i] != 0.0) {
                return i;
            }
        }
        return 0;
	}

	public double getCoefficient(int n) {
		if (n >= 0 && n < coefficients.length) {
            return coefficients[n];
        }
        return 0.0;
	}

	public void setCoefficient(int n, double c) {
		if (n >= coefficients.length) {
            if (c == 0.0) {
                return; 
            }
            double[] newCoeffs = new double[n + 1];
            for (int i = 0; i < coefficients.length; i++) {
                newCoeffs[i] = coefficients[i];
            }
            newCoeffs[n] = c;
            coefficients = newCoeffs;
        } else {
            coefficients[n] = c;
        }
	}

	public Polynomial adds(Polynomial polynomial) {
		int maxDegree = Math.max(getDegree(), polynomial.getDegree());
        double[] newCoeffs = new double[maxDegree + 1];
        
        for (int i = 0; i <= maxDegree; i++) {
            newCoeffs[i] = getCoefficient(i) + polynomial.getCoefficient(i);
        }
        return new Polynomial(newCoeffs);
	}

	public Polynomial multiply(double a) {
		int degree = getDegree();
        double[] newCoeffs = new double[degree + 1];
        
        for (int i = 0; i <= degree; i++) {
            newCoeffs[i] = getCoefficient(i) * a;
        }
        return new Polynomial(newCoeffs);
	}

	public double computePolynomial(double x) {
		double result = 0.0;
        double currentXPower = 1.0;
        int degree = getDegree();
        
        for (int i = 0; i <= degree; i++) {
            result += getCoefficient(i) * currentXPower;
            currentXPower *= x;
        }
        return result;
	}

	public Polynomial getFirstDerivation() {
		int degree = getDegree();
        if (degree == 0)
            return new Polynomial();
        double[] derivCoeffs = new double[degree];
        for (int i = 1; i <= degree; i++) {
            derivCoeffs[i - 1] = getCoefficient(i) * i;
        }
        return new Polynomial(derivCoeffs);
	}

	public boolean isExtrema(double x) {
		Polynomial firstDeriv = getFirstDerivation();
        Polynomial secondDeriv = firstDeriv.getFirstDerivation();

        double firstVal = firstDeriv.computePolynomial(x);
        double secondVal = secondDeriv.computePolynomial(x);

        return (firstVal == 0.0) && (secondVal != 0.0);
	}
}
