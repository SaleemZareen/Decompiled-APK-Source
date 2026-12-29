package com.google.firebase.perf.internal;

/* JADX INFO: compiled from: FirebasePerfApplicationInfoValidator.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.perf.g.a f9447b = com.google.firebase.perf.g.a.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.perf.i.c f9448a;

    c(com.google.firebase.perf.i.c cVar) {
        this.f9448a = cVar;
    }

    private boolean g() {
        com.google.firebase.perf.i.c cVar = this.f9448a;
        if (cVar == null) {
            f9447b.i("ApplicationInfo is null");
            return false;
        }
        if (!cVar.c0()) {
            f9447b.i("GoogleAppId is null");
            return false;
        }
        if (!this.f9448a.a0()) {
            f9447b.i("AppInstanceId is null");
            return false;
        }
        if (!this.f9448a.b0()) {
            f9447b.i("ApplicationProcessState is null");
            return false;
        }
        if (!this.f9448a.Z()) {
            return true;
        }
        if (!this.f9448a.W().V()) {
            f9447b.i("AndroidAppInfo.packageName is null");
            return false;
        }
        if (this.f9448a.W().W()) {
            return true;
        }
        f9447b.i("AndroidAppInfo.sdkVersion is null");
        return false;
    }

    @Override // com.google.firebase.perf.internal.j
    public boolean c() {
        if (g()) {
            return true;
        }
        f9447b.i("ApplicationInfo is invalid");
        return false;
    }
}
