package com.android.volley;

/* JADX INFO: compiled from: Response.java */
/* JADX INFO: loaded from: classes.dex */
public class k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f3056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.android.volley.a.C0110a f3057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final VolleyError f3058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3059d;

    /* JADX INFO: compiled from: Response.java */
    public interface a {
        void onErrorResponse(VolleyError volleyError);
    }

    /* JADX INFO: compiled from: Response.java */
    public interface b<T> {
        void onResponse(T t);
    }

    private k(T t, com.android.volley.a.C0110a c0110a) {
        this.f3059d = false;
        this.f3056a = t;
        this.f3057b = c0110a;
        this.f3058c = null;
    }

    public static <T> k<T> a(VolleyError volleyError) {
        return new k<>(volleyError);
    }

    public static <T> k<T> c(T t, com.android.volley.a.C0110a c0110a) {
        return new k<>(t, c0110a);
    }

    public boolean b() {
        return this.f3058c == null;
    }

    private k(VolleyError volleyError) {
        this.f3059d = false;
        this.f3056a = null;
        this.f3057b = null;
        this.f3058c = volleyError;
    }
}
