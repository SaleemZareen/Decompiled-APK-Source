package com.android.volley;

/* JADX INFO: loaded from: classes.dex */
public class VolleyError extends Exception {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f3022f;

    public VolleyError() {
        this.f3022f = null;
    }

    void a(long j) {
    }

    public VolleyError(h hVar) {
        this.f3022f = hVar;
    }

    public VolleyError(Throwable th) {
        super(th);
        this.f3022f = null;
    }
}
