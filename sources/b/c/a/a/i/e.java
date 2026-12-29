package b.c.a.a.i;

/* JADX INFO: compiled from: MPPointF.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends f.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static f<e> f2249e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f2251d;

    static {
        f<e> fVarA = f.a(32, new e(0.0f, 0.0f));
        f2249e = fVarA;
        fVarA.g(0.5f);
    }

    public e() {
    }

    public static e b() {
        return (e) f2249e.b();
    }

    public static e c(float f2, float f3) {
        e eVar = (e) f2249e.b();
        eVar.f2250c = f2;
        eVar.f2251d = f3;
        return eVar;
    }

    public static e d(e eVar) {
        e eVar2 = (e) f2249e.b();
        eVar2.f2250c = eVar.f2250c;
        eVar2.f2251d = eVar.f2251d;
        return eVar2;
    }

    public static void e(e eVar) {
        f2249e.c(eVar);
    }

    @Override // b.c.a.a.i.f.a
    protected f.a a() {
        return new e(0.0f, 0.0f);
    }

    public e(float f2, float f3) {
        this.f2250c = f2;
        this.f2251d = f3;
    }
}
