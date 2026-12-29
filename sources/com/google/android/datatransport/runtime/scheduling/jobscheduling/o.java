package com.google.android.datatransport.runtime.scheduling.jobscheduling;

/* JADX INFO: compiled from: WorkInitializer.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q f4622f;

    private o(q qVar) {
        this.f4622f = qVar;
    }

    public static Runnable a(q qVar) {
        return new o(qVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = this.f4622f;
        qVar.f4627d.a(p.a(qVar));
    }
}
