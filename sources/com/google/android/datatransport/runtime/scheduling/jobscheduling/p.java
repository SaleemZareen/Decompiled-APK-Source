package com.google.android.datatransport.runtime.scheduling.jobscheduling;

/* JADX INFO: compiled from: WorkInitializer.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class p implements com.google.android.datatransport.runtime.synchronization.a.InterfaceC0171a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f4623a;

    private p(q qVar) {
        this.f4623a = qVar;
    }

    public static com.google.android.datatransport.runtime.synchronization.a.InterfaceC0171a a(q qVar) {
        return new p(qVar);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.a.InterfaceC0171a
    public Object j() {
        return q.b(this.f4623a);
    }
}
