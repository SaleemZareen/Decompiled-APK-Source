package b.d.a.a.i.x;

import b.d.a.a.i.m;

/* JADX INFO: compiled from: DefaultScheduler.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f2340f;
    private final m g;
    private final b.d.a.a.h h;
    private final b.d.a.a.i.h i;

    private a(c cVar, m mVar, b.d.a.a.h hVar, b.d.a.a.i.h hVar2) {
        this.f2340f = cVar;
        this.g = mVar;
        this.h = hVar;
        this.i = hVar2;
    }

    public static Runnable a(c cVar, m mVar, b.d.a.a.h hVar, b.d.a.a.i.h hVar2) {
        return new a(cVar, mVar, hVar, hVar2);
    }

    @Override // java.lang.Runnable
    public void run() {
        c.c(this.f2340f, this.g, this.h, this.i);
    }
}
