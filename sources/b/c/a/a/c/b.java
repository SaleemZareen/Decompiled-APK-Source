package b.c.a.a.c;

import android.graphics.Typeface;

/* JADX INFO: compiled from: ComponentBase.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f2176a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected float f2177b = 5.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected float f2178c = 5.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Typeface f2179d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected float f2180e = b.c.a.a.i.i.e(10.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f2181f = -16777216;

    public int a() {
        return this.f2181f;
    }

    public float b() {
        return this.f2180e;
    }

    public Typeface c() {
        return this.f2179d;
    }

    public float d() {
        return this.f2177b;
    }

    public float e() {
        return this.f2178c;
    }

    public boolean f() {
        return this.f2176a;
    }

    public void g(boolean z) {
        this.f2176a = z;
    }

    public void h(float f2) {
        if (f2 > 24.0f) {
            f2 = 24.0f;
        }
        if (f2 < 6.0f) {
            f2 = 6.0f;
        }
        this.f2180e = b.c.a.a.i.i.e(f2);
    }
}
