package com.google.android.datatransport.runtime.scheduling.jobscheduling;

/* JADX INFO: compiled from: Uploader.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class k implements com.google.android.datatransport.runtime.synchronization.a.InterfaceC0171a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b.d.a.a.i.x.j.c f4606a;

    private k(b.d.a.a.i.x.j.c cVar) {
        this.f4606a = cVar;
    }

    public static com.google.android.datatransport.runtime.synchronization.a.InterfaceC0171a a(b.d.a.a.i.x.j.c cVar) {
        return new k(cVar);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.a.InterfaceC0171a
    public Object j() {
        return Integer.valueOf(this.f4606a.B());
    }
}
