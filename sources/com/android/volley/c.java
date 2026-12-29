package com.android.volley;

/* JADX INFO: compiled from: DefaultRetryPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f3036d;

    public c() {
        this(2500, 1, 1.0f);
    }

    @Override // com.android.volley.m
    public void a(VolleyError volleyError) throws VolleyError {
        this.f3034b++;
        int i = this.f3033a;
        this.f3033a = i + ((int) (i * this.f3036d));
        if (!d()) {
            throw volleyError;
        }
    }

    @Override // com.android.volley.m
    public int b() {
        return this.f3033a;
    }

    @Override // com.android.volley.m
    public int c() {
        return this.f3034b;
    }

    protected boolean d() {
        return this.f3034b <= this.f3035c;
    }

    public c(int i, int i2, float f2) {
        this.f3033a = i;
        this.f3035c = i2;
        this.f3036d = f2;
    }
}
