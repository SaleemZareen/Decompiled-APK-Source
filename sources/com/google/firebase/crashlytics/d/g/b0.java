package com.google.firebase.crashlytics.d.g;

/* JADX INFO: compiled from: SessionReportingCoordinator.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class b0 implements com.google.android.gms.tasks.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f8131a;

    private b0(d0 d0Var) {
        this.f8131a = d0Var;
    }

    public static com.google.android.gms.tasks.c a(d0 d0Var) {
        return new b0(d0Var);
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(com.google.android.gms.tasks.j jVar) {
        return Boolean.valueOf(this.f8131a.j(jVar));
    }
}
