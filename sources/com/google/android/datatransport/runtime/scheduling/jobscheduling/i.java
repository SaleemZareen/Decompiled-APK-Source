package com.google.android.datatransport.runtime.scheduling.jobscheduling;

/* JADX INFO: compiled from: Uploader.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class i implements com.google.android.datatransport.runtime.synchronization.a.InterfaceC0171a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f4599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.d.a.a.i.m f4600b;

    private i(m mVar, b.d.a.a.i.m mVar2) {
        this.f4599a = mVar;
        this.f4600b = mVar2;
    }

    public static com.google.android.datatransport.runtime.synchronization.a.InterfaceC0171a a(m mVar, b.d.a.a.i.m mVar2) {
        return new i(mVar, mVar2);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.a.InterfaceC0171a
    public Object j() {
        return this.f4599a.f4612c.f0(this.f4600b);
    }
}
