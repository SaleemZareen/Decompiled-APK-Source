package com.google.android.gms.tasks;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class k<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o0<TResult> f7219a = new o0<>();

    public k() {
    }

    public k(a aVar) {
        aVar.b(new k0(this));
    }

    public j<TResult> a() {
        return this.f7219a;
    }

    public void b(Exception exc) {
        this.f7219a.v(exc);
    }

    public void c(TResult tresult) {
        this.f7219a.w(tresult);
    }

    public boolean d(Exception exc) {
        return this.f7219a.y(exc);
    }

    public boolean e(TResult tresult) {
        return this.f7219a.z(tresult);
    }
}
