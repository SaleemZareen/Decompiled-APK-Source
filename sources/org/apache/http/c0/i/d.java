package org.apache.http.c0.i;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: compiled from: HttpBrowserCompatibleMultipart.java */
/* JADX INFO: loaded from: classes2.dex */
class d extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<b> f12454f;

    public d(String str, Charset charset, String str2, List<b> list) {
        super(str, charset, str2);
        this.f12454f = list;
    }

    @Override // org.apache.http.c0.i.a
    protected void c(b bVar, OutputStream outputStream) throws IOException {
        c cVarF = bVar.f();
        a.k(cVarF.c("Content-Disposition"), this.f12448a, outputStream);
        if (bVar.e().f() != null) {
            a.k(cVarF.c("Content-Type"), this.f12448a, outputStream);
        }
    }

    @Override // org.apache.http.c0.i.a
    public List<b> d() {
        return this.f12454f;
    }
}
