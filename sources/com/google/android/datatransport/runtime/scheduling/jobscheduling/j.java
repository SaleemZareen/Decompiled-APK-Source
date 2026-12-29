package com.google.android.datatransport.runtime.scheduling.jobscheduling;

/* JADX INFO: compiled from: Uploader.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class j implements com.google.android.datatransport.runtime.synchronization.a.InterfaceC0171a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f4601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.backends.g f4602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Iterable f4603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b.d.a.a.i.m f4604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4605e;

    private j(m mVar, com.google.android.datatransport.runtime.backends.g gVar, Iterable iterable, b.d.a.a.i.m mVar2, int i) {
        this.f4601a = mVar;
        this.f4602b = gVar;
        this.f4603c = iterable;
        this.f4604d = mVar2;
        this.f4605e = i;
    }

    public static com.google.android.datatransport.runtime.synchronization.a.InterfaceC0171a a(m mVar, com.google.android.datatransport.runtime.backends.g gVar, Iterable iterable, b.d.a.a.i.m mVar2, int i) {
        return new j(mVar, gVar, iterable, mVar2, i);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.a.InterfaceC0171a
    public Object j() {
        return m.c(this.f4601a, this.f4602b, this.f4603c, this.f4604d, this.f4605e);
    }
}
