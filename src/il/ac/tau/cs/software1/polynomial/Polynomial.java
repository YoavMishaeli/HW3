package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coefficients = new double[] {0.0};
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = copyPoly(coefficients);
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return this.coefficients.length - 1;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if ( n >= this.coefficients.length){
			return 0.0;
		}
		return this.coefficients[n];
		
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n >= this.coefficients.length){
			if (c == 0.0){
				return;
			}
			double[] newCoeffs = new double[n + 1];
			for ( int i =0; i < this.coefficients.length; i++){
				newCoeffs[i] = this.coefficients[i];
			}
			newCoeffs[n] = c;
			this.coefficients = newCoeffs;
			return;
		}

		this.coefficients[n] = c;
		if ( n > 0 && n == this.coefficients.length - 1 && c == 0.0){
			this.coefficients = copyPoly(this.coefficients);
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int maxLength = Math.max(this.coefficients.length, polynomial.coefficients.length);
		double[] sumCoef = new double[maxLength];
		for (int i = 0; i< maxLength; i++){
			sumCoef[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(sumCoef);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		if (a == 0.0){
			return new Polynomial();
		}
		double[] newCoef = new double[this.coefficients.length];
		for ( int i = 0; i< this.coefficients.length; i++){
			newCoef[i] = this.getCoefficient(i) * a;
		}
		return new Polynomial(newCoef);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double result = 0.0;
		for (int i = this.coefficients.length - 1; i >= 0; i--){
			result = result * x + this.coefficients[i];
		}

		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.coefficients.length == 1){
			return new Polynomial(); // edge case for const
		}
		double[] derivCoeff = new double[this.coefficients.length - 1];
		for (int i = 1; i< this.coefficients.length; i++){
			derivCoeff[i-1] = i * this.coefficients[i];
		}
		return new Polynomial(derivCoeff);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDeriv = this.getFirstDerivation();
		if (firstDeriv.computePolynomial(x) != 0.0){
			return false;
		}
		Polynomial secondDeriv = firstDeriv.getFirstDerivation();
		return secondDeriv.computePolynomial(x) != 0.0;
	}

	private static double[] copyPoly(double[] originalPoly){
		int lstIndex = originalPoly.length - 1;
		while (lstIndex > 0 && originalPoly[lstIndex] == 0){
			lstIndex--;
		}
		double[] result = new double[lstIndex + 1];
		for (int i = 0; i <= lstIndex; i++){
			result[i] = originalPoly[i];
		}
		return result;
	}
}
