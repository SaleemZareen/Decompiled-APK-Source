package b.c.a.a.i;

/* JADX INFO: compiled from: FSize.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends f.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static f<b> f2243e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f2245d;

    static {
        f<b> fVarA = f.a(256, new b(0.0f, 0.0f));
        f2243e = fVarA;
        fVarA.g(0.5f);
    }

    public b() {
    }

    public static b b(float f2, float f3) {
        b bVar = (b) f2243e.b();
        bVar.f2244c = f2;
        bVar.f2245d = f3;
        return bVar;
    }

    public static void c(b bVar) {
        f2243e.c(bVar);
    }

    @Override // b.c.a.a.i.f.a
    protected f.a a() {
        return new b(0.0f, 0.0f);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f2244c == bVar.f2244c && this.f2245d == bVar.f2245d;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f2244c) ^ Float.floatToIntBits(this.f2245d);
    }

    public String toString() {
        return this.f2244c + "x" + this.f2245d;
    }

    public b(float f2, float f3) {
        this.f2244c = f2;
        this.f2245d = f3;
    }
}
