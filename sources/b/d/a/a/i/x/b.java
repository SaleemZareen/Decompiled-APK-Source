package b.d.a.a.i.x;

import b.d.a.a.i.m;

/* JADX INFO: compiled from: DefaultScheduler.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class b implements com.google.android.datatransport.runtime.synchronization.a.InterfaceC0171a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f2341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f2342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b.d.a.a.i.h f2343c;

    private b(c cVar, m mVar, b.d.a.a.i.h hVar) {
        this.f2341a = cVar;
        this.f2342b = mVar;
        this.f2343c = hVar;
    }

    public static com.google.android.datatransport.runtime.synchronization.a.InterfaceC0171a a(c cVar, m mVar, b.d.a.a.i.h hVar) {
        return new b(cVar, mVar, hVar);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.a.InterfaceC0171a
    public Object j() {
        return c.b(this.f2341a, this.f2342b, this.f2343c);
    }
}
