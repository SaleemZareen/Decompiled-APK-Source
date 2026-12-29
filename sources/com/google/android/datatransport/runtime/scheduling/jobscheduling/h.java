package com.google.android.datatransport.runtime.scheduling.jobscheduling;

/* JADX INFO: compiled from: Uploader.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m f4598f;
    private final b.d.a.a.i.m g;
    private final int h;
    private final Runnable i;

    private h(m mVar, b.d.a.a.i.m mVar2, int i, Runnable runnable) {
        this.f4598f = mVar;
        this.g = mVar2;
        this.h = i;
        this.i = runnable;
    }

    public static Runnable a(m mVar, b.d.a.a.i.m mVar2, int i, Runnable runnable) {
        return new h(mVar, mVar2, i, runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        m.e(this.f4598f, this.g, this.h, this.i);
    }
}
