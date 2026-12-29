package b.c.a.a.i;

/* JADX INFO: compiled from: MPPointD.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends f.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static f<d> f2246e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f2247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f2248d;

    static {
        f<d> fVarA = f.a(64, new d(0.0d, 0.0d));
        f2246e = fVarA;
        fVarA.g(0.5f);
    }

    private d(double d2, double d3) {
        this.f2247c = d2;
        this.f2248d = d3;
    }

    public static d b(double d2, double d3) {
        d dVar = (d) f2246e.b();
        dVar.f2247c = d2;
        dVar.f2248d = d3;
        return dVar;
    }

    public static void c(d dVar) {
        f2246e.c(dVar);
    }

    @Override // b.c.a.a.i.f.a
    protected f.a a() {
        return new d(0.0d, 0.0d);
    }

    public String toString() {
        return "MPPointD, x: " + this.f2247c + ", y: " + this.f2248d;
    }
}
