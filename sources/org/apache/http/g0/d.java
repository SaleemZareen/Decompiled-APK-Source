package org.apache.http.g0;

/* JADX INFO: compiled from: HttpParamConfig.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class d {
    public static org.apache.http.b0.b a(e eVar) {
        org.apache.http.b0.b.a aVarC = org.apache.http.b0.b.c();
        aVarC.b(eVar.c("http.connection.max-header-count", -1));
        aVarC.c(eVar.c("http.connection.max-line-length", -1));
        return aVarC.a();
    }
}
