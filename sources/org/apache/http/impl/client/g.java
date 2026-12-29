package org.apache.http.impl.client;

/* JADX INFO: compiled from: ClientParamsStack.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class g extends org.apache.http.g0.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final org.apache.http.g0.e f12694f;
    protected final org.apache.http.g0.e g;
    protected final org.apache.http.g0.e h;
    protected final org.apache.http.g0.e i;

    public g(org.apache.http.g0.e eVar, org.apache.http.g0.e eVar2, org.apache.http.g0.e eVar3, org.apache.http.g0.e eVar4) {
        this.f12694f = eVar;
        this.g = eVar2;
        this.h = eVar3;
        this.i = eVar4;
    }

    @Override // org.apache.http.g0.e
    public org.apache.http.g0.e e(String str, Object obj) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Setting parameters in a stack is not supported.");
    }

    @Override // org.apache.http.g0.e
    public Object h(String str) {
        org.apache.http.g0.e eVar;
        org.apache.http.g0.e eVar2;
        org.apache.http.g0.e eVar3;
        org.apache.http.j0.a.i(str, "Parameter name");
        org.apache.http.g0.e eVar4 = this.i;
        Object objH = eVar4 != null ? eVar4.h(str) : null;
        if (objH == null && (eVar3 = this.h) != null) {
            objH = eVar3.h(str);
        }
        if (objH == null && (eVar2 = this.g) != null) {
            objH = eVar2.h(str);
        }
        return (objH != null || (eVar = this.f12694f) == null) ? objH : eVar.h(str);
    }
}
