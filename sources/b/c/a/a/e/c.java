package b.c.a.a.e;

/* JADX INFO: compiled from: Highlight.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f2205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f2206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f2207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f2208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2210f;
    private int g;
    private b.c.a.a.c.i.a h;
    private float i;
    private float j;

    public c(float f2, float f3, float f4, float f5, int i, b.c.a.a.c.i.a aVar) {
        this.f2205a = Float.NaN;
        this.f2206b = Float.NaN;
        this.f2209e = -1;
        this.g = -1;
        this.f2205a = f2;
        this.f2206b = f3;
        this.f2207c = f4;
        this.f2208d = f5;
        this.f2210f = i;
        this.h = aVar;
    }

    public boolean a(c cVar) {
        return cVar != null && this.f2210f == cVar.f2210f && this.f2205a == cVar.f2205a && this.g == cVar.g && this.f2209e == cVar.f2209e;
    }

    public b.c.a.a.c.i.a b() {
        return this.h;
    }

    public int c() {
        return this.f2210f;
    }

    public float d() {
        return this.i;
    }

    public float e() {
        return this.j;
    }

    public int f() {
        return this.g;
    }

    public float g() {
        return this.f2205a;
    }

    public float h() {
        return this.f2207c;
    }

    public float i() {
        return this.f2206b;
    }

    public float j() {
        return this.f2208d;
    }

    public void k(float f2, float f3) {
        this.i = f2;
        this.j = f3;
    }

    public String toString() {
        return "Highlight, x: " + this.f2205a + ", y: " + this.f2206b + ", dataSetIndex: " + this.f2210f + ", stackIndex (only stacked barentry): " + this.g;
    }

    public c(float f2, float f3, float f4, float f5, int i, int i2, b.c.a.a.c.i.a aVar) {
        this(f2, f3, f4, f5, i, aVar);
        this.g = i2;
    }
}
