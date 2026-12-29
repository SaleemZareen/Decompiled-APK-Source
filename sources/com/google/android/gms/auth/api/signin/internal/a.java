package com.google.android.gms.auth.api.signin.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static int f4648b = 31;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4649a = 1;

    public a a(Object obj) {
        this.f4649a = (f4648b * this.f4649a) + (obj == null ? 0 : obj.hashCode());
        return this;
    }

    public int b() {
        return this.f4649a;
    }

    public final a c(boolean z) {
        this.f4649a = (f4648b * this.f4649a) + (z ? 1 : 0);
        return this;
    }
}
