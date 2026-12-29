package a.k.a;

/* JADX INFO: compiled from: SpringForce.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    double f555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    double f556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f560f;
    private double g;
    private double h;
    private double i;
    private final b.h j;

    public e() {
        this.f555a = Math.sqrt(1500.0d);
        this.f556b = 0.5d;
        this.f557c = false;
        this.i = Double.MAX_VALUE;
        this.j = new b.h();
    }

    private void b() {
        if (this.f557c) {
            return;
        }
        if (this.i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d2 = this.f556b;
        if (d2 > 1.0d) {
            double d3 = this.f555a;
            this.f560f = ((-d2) * d3) + (d3 * Math.sqrt((d2 * d2) - 1.0d));
            double d4 = this.f556b;
            double d5 = this.f555a;
            this.g = ((-d4) * d5) - (d5 * Math.sqrt((d4 * d4) - 1.0d));
        } else if (d2 >= 0.0d && d2 < 1.0d) {
            this.h = this.f555a * Math.sqrt(1.0d - (d2 * d2));
        }
        this.f557c = true;
    }

    public float a() {
        return (float) this.i;
    }

    public boolean c(float f2, float f3) {
        return ((double) Math.abs(f3)) < this.f559e && ((double) Math.abs(f2 - a())) < this.f558d;
    }

    public e d(float f2) {
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f556b = f2;
        this.f557c = false;
        return this;
    }

    public e e(float f2) {
        this.i = f2;
        return this;
    }

    public e f(float f2) {
        if (f2 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f555a = Math.sqrt(f2);
        this.f557c = false;
        return this;
    }

    void g(double d2) {
        double dAbs = Math.abs(d2);
        this.f558d = dAbs;
        this.f559e = dAbs * 62.5d;
    }

    b.h h(double d2, double d3, long j) {
        double dCos;
        double dPow;
        b();
        double d4 = j;
        Double.isNaN(d4);
        double d5 = d4 / 1000.0d;
        double d6 = d2 - this.i;
        double d7 = this.f556b;
        if (d7 > 1.0d) {
            double d8 = this.g;
            double d9 = this.f560f;
            double d10 = d6 - (((d8 * d6) - d3) / (d8 - d9));
            double d11 = ((d6 * d8) - d3) / (d8 - d9);
            dPow = (Math.pow(2.718281828459045d, d8 * d5) * d10) + (Math.pow(2.718281828459045d, this.f560f * d5) * d11);
            double d12 = this.g;
            double dPow2 = d10 * d12 * Math.pow(2.718281828459045d, d12 * d5);
            double d13 = this.f560f;
            dCos = dPow2 + (d11 * d13 * Math.pow(2.718281828459045d, d13 * d5));
        } else if (d7 == 1.0d) {
            double d14 = this.f555a;
            double d15 = d3 + (d14 * d6);
            double d16 = d6 + (d15 * d5);
            dPow = Math.pow(2.718281828459045d, (-d14) * d5) * d16;
            double dPow3 = d16 * Math.pow(2.718281828459045d, (-this.f555a) * d5);
            double d17 = this.f555a;
            dCos = (d15 * Math.pow(2.718281828459045d, (-d17) * d5)) + (dPow3 * (-d17));
        } else {
            double d18 = 1.0d / this.h;
            double d19 = this.f555a;
            double d20 = d18 * ((d7 * d19 * d6) + d3);
            double dPow4 = Math.pow(2.718281828459045d, (-d7) * d19 * d5) * ((Math.cos(this.h * d5) * d6) + (Math.sin(this.h * d5) * d20));
            double d21 = this.f555a;
            double d22 = this.f556b;
            double d23 = (-d21) * dPow4 * d22;
            double dPow5 = Math.pow(2.718281828459045d, (-d22) * d21 * d5);
            double d24 = this.h;
            double dSin = (-d24) * d6 * Math.sin(d24 * d5);
            double d25 = this.h;
            dCos = d23 + (dPow5 * (dSin + (d20 * d25 * Math.cos(d25 * d5))));
            dPow = dPow4;
        }
        b.h hVar = this.j;
        hVar.f553a = (float) (dPow + this.i);
        hVar.f554b = (float) dCos;
        return hVar;
    }

    public e(float f2) {
        this.f555a = Math.sqrt(1500.0d);
        this.f556b = 0.5d;
        this.f557c = false;
        this.i = Double.MAX_VALUE;
        this.j = new b.h();
        this.i = f2;
    }
}
