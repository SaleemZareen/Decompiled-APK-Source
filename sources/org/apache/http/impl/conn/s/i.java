package org.apache.http.impl.conn.s;

/* JADX INFO: compiled from: WaitingThreadAborter.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f12773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f12774b;

    public void a() {
        this.f12774b = true;
        h hVar = this.f12773a;
        if (hVar != null) {
            hVar.b();
        }
    }

    public void b(h hVar) {
        this.f12773a = hVar;
        if (this.f12774b) {
            hVar.b();
        }
    }
}
