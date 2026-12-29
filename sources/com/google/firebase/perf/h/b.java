package com.google.firebase.perf.h;

/* JADX INFO: compiled from: FlgTransport.java */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.perf.g.a f9395d = com.google.firebase.perf.g.a.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.o.b<b.d.a.a.g> f9397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b.d.a.a.f<com.google.firebase.perf.i.i> f9398c;

    b(com.google.firebase.o.b<b.d.a.a.g> bVar, String str) {
        this.f9396a = str;
        this.f9397b = bVar;
    }

    private boolean a() {
        if (this.f9398c == null) {
            b.d.a.a.g gVar = this.f9397b.get();
            if (gVar != null) {
                this.f9398c = gVar.b(this.f9396a, com.google.firebase.perf.i.i.class, b.d.a.a.b.b("proto"), a.a());
            } else {
                f9395d.i("Flg TransportFactory is not available at the moment");
            }
        }
        return this.f9398c != null;
    }

    public void b(com.google.firebase.perf.i.i iVar) {
        if (a()) {
            this.f9398c.a(b.d.a.a.c.d(iVar));
        } else {
            f9395d.i("Unable to dispatch event because Flg Transport is not available");
        }
    }
}
