package r0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f4736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f4737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f4739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f4740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f4741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f4742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f4743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f4744i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b.h f4745j;

    public e() {
        this.f4736a = Math.sqrt(1500.0d);
        this.f4737b = 0.5d;
        this.f4738c = false;
        this.f4744i = Double.MAX_VALUE;
        this.f4745j = new b.h();
    }

    public e a(float f4) {
        if (f4 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f4736a = Math.sqrt(f4);
        this.f4738c = false;
        return this;
    }

    public b.h b(double d4, double d5, long j3) {
        double dCos;
        double dPow;
        if (!this.f4738c) {
            if (this.f4744i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d6 = this.f4737b;
            if (d6 > 1.0d) {
                double d7 = this.f4736a;
                this.f4741f = (Math.sqrt((d6 * d6) - 1.0d) * d7) + ((-d6) * d7);
                double d8 = this.f4737b;
                double d9 = this.f4736a;
                this.f4742g = ((-d8) * d9) - (Math.sqrt((d8 * d8) - 1.0d) * d9);
            } else if (d6 >= 0.0d && d6 < 1.0d) {
                this.f4743h = Math.sqrt(1.0d - (d6 * d6)) * this.f4736a;
            }
            this.f4738c = true;
        }
        double d10 = j3 / 1000.0d;
        double d11 = d4 - this.f4744i;
        double d12 = this.f4737b;
        if (d12 > 1.0d) {
            double d13 = this.f4742g;
            double d14 = this.f4741f;
            double d15 = d11 - (((d13 * d11) - d5) / (d13 - d14));
            double d16 = ((d11 * d13) - d5) / (d13 - d14);
            dPow = (Math.pow(2.718281828459045d, this.f4741f * d10) * d16) + (Math.pow(2.718281828459045d, d13 * d10) * d15);
            double d17 = this.f4742g;
            double dPow2 = Math.pow(2.718281828459045d, d17 * d10) * d15 * d17;
            double d18 = this.f4741f;
            dCos = (Math.pow(2.718281828459045d, d18 * d10) * d16 * d18) + dPow2;
        } else if (d12 == 1.0d) {
            double d19 = this.f4736a;
            double d20 = (d19 * d11) + d5;
            double d21 = (d20 * d10) + d11;
            double dPow3 = Math.pow(2.718281828459045d, (-d19) * d10) * d21;
            double dPow4 = Math.pow(2.718281828459045d, (-this.f4736a) * d10) * d21;
            double d22 = this.f4736a;
            dCos = (Math.pow(2.718281828459045d, (-d22) * d10) * d20) + (dPow4 * (-d22));
            dPow = dPow3;
        } else {
            double d23 = 1.0d / this.f4743h;
            double d24 = this.f4736a;
            double d25 = ((d12 * d24 * d11) + d5) * d23;
            double dSin = ((Math.sin(this.f4743h * d10) * d25) + (Math.cos(this.f4743h * d10) * d11)) * Math.pow(2.718281828459045d, (-d12) * d24 * d10);
            double d26 = this.f4736a;
            double d27 = this.f4737b;
            double d28 = (-d26) * dSin * d27;
            double dPow5 = Math.pow(2.718281828459045d, (-d27) * d26 * d10);
            double d29 = this.f4743h;
            double dSin2 = Math.sin(d29 * d10) * (-d29) * d11;
            double d30 = this.f4743h;
            dCos = (((Math.cos(d30 * d10) * d25 * d30) + dSin2) * dPow5) + d28;
            dPow = dSin;
        }
        b.h hVar = this.f4745j;
        hVar.f4732a = (float) (dPow + this.f4744i);
        hVar.f4733b = (float) dCos;
        return hVar;
    }

    public e(float f4) {
        this.f4736a = Math.sqrt(1500.0d);
        this.f4737b = 0.5d;
        this.f4738c = false;
        this.f4744i = Double.MAX_VALUE;
        this.f4745j = new b.h();
        this.f4744i = f4;
    }
}
