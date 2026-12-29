package org.apache.http.i0;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.o;
import org.apache.http.p;
import org.apache.http.t;
import org.apache.http.v;

/* JADX INFO: compiled from: RequestExpectContinue.java */
/* JADX INFO: loaded from: classes2.dex */
public class k implements p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f12633f;

    @Deprecated
    public k() {
        this(false);
    }

    @Override // org.apache.http.p
    public void a(o oVar, e eVar) throws HttpException, IOException {
        org.apache.http.j0.a.i(oVar, "HTTP request");
        if (oVar.t("Expect") || !(oVar instanceof org.apache.http.k)) {
            return;
        }
        v vVarA = oVar.l().a();
        org.apache.http.j jVarC = ((org.apache.http.k) oVar).c();
        if (jVarC == null || jVarC.c() == 0 || vVarA.i(t.j) || !oVar.getParams().g("http.protocol.expect-continue", this.f12633f)) {
            return;
        }
        oVar.k("Expect", "100-continue");
    }

    public k(boolean z) {
        this.f12633f = z;
    }
}
