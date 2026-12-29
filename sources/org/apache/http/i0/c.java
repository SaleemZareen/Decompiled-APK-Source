package org.apache.http.i0;

/* JADX INFO: compiled from: DefaultedHttpContext.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f12626f;
    private final e g;

    public c(e eVar, e eVar2) {
        org.apache.http.j0.a.i(eVar, "HTTP context");
        this.f12626f = eVar;
        this.g = eVar2;
    }

    @Override // org.apache.http.i0.e
    public Object a(String str) {
        Object objA = this.f12626f.a(str);
        return objA == null ? this.g.a(str) : objA;
    }

    @Override // org.apache.http.i0.e
    public void b(String str, Object obj) {
        this.f12626f.b(str, obj);
    }

    public String toString() {
        return "[local: " + this.f12626f + "defaults: " + this.g + "]";
    }
}
