package b.d.a.d.u;

import android.content.Context;
import android.graphics.Color;
import b.d.a.d.y.b;

/* JADX INFO: compiled from: ElevationOverlayProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f2657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f2660d;

    public a(Context context) {
        this.f2657a = b.b(context, b.d.a.d.b.q, false);
        this.f2658b = b.d.a.d.r.a.b(context, b.d.a.d.b.p, 0);
        this.f2659c = b.d.a.d.r.a.b(context, b.d.a.d.b.n, 0);
        this.f2660d = context.getResources().getDisplayMetrics().density;
    }

    private boolean e(int i) {
        return a.h.e.a.i(i, 255) == this.f2659c;
    }

    public float a(float f2) {
        float f3 = this.f2660d;
        if (f3 <= 0.0f || f2 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f2 / f3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i, float f2) {
        float fA = a(f2);
        return a.h.e.a.i(b.d.a.d.r.a.g(a.h.e.a.i(i, 255), this.f2658b, fA), Color.alpha(i));
    }

    public int c(int i, float f2) {
        return (this.f2657a && e(i)) ? b(i, f2) : i;
    }

    public boolean d() {
        return this.f2657a;
    }
}
