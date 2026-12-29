package com.google.android.datatransport.runtime.scheduling.jobscheduling;

/* JADX INFO: compiled from: Uploader.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class l implements com.google.android.datatransport.runtime.synchronization.a.InterfaceC0171a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f4607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.d.a.a.i.m f4608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4609c;

    private l(m mVar, b.d.a.a.i.m mVar2, int i) {
        this.f4607a = mVar;
        this.f4608b = mVar2;
        this.f4609c = i;
    }

    public static com.google.android.datatransport.runtime.synchronization.a.InterfaceC0171a a(m mVar, b.d.a.a.i.m mVar2, int i) {
        return new l(mVar, mVar2, i);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.a.InterfaceC0171a
    public Object j() {
        return m.d(this.f4607a, this.f4608b, this.f4609c);
    }
}
