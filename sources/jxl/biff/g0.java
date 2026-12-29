package jxl.biff;

/* JADX INFO: compiled from: SheetRangeImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class g0 implements jxl.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private jxl.g f11846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11850e;

    @Override // jxl.f
    public jxl.a a() {
        return (this.f11849d >= this.f11846a.d() || this.f11850e >= this.f11846a.e()) ? new v(this.f11849d, this.f11850e) : this.f11846a.c(this.f11849d, this.f11850e);
    }

    @Override // jxl.f
    public jxl.a b() {
        return (this.f11847b >= this.f11846a.d() || this.f11848c >= this.f11846a.e()) ? new v(this.f11847b, this.f11848c) : this.f11846a.c(this.f11847b, this.f11848c);
    }

    public boolean c(g0 g0Var) {
        if (g0Var == this) {
            return true;
        }
        return this.f11850e >= g0Var.f11848c && this.f11848c <= g0Var.f11850e && this.f11849d >= g0Var.f11847b && this.f11847b <= g0Var.f11849d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f11847b == g0Var.f11847b && this.f11849d == g0Var.f11849d && this.f11848c == g0Var.f11848c && this.f11850e == g0Var.f11850e;
    }

    public int hashCode() {
        return (((this.f11848c ^ 65535) ^ this.f11850e) ^ this.f11847b) ^ this.f11849d;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        i.c(this.f11847b, this.f11848c, stringBuffer);
        stringBuffer.append('-');
        i.c(this.f11849d, this.f11850e, stringBuffer);
        return stringBuffer.toString();
    }
}
