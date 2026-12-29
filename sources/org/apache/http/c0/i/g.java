package org.apache.http.c0.i;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: HttpStrictMultipart.java */
/* JADX INFO: loaded from: classes2.dex */
class g extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<b> f12457f;

    public g(String str, Charset charset, String str2, List<b> list) {
        super(str, charset, str2);
        this.f12457f = list;
    }

    @Override // org.apache.http.c0.i.a
    protected void c(b bVar, OutputStream outputStream) throws IOException {
        Iterator<i> it = bVar.f().iterator();
        while (it.hasNext()) {
            a.j(it.next(), outputStream);
        }
    }

    @Override // org.apache.http.c0.i.a
    public List<b> d() {
        return this.f12457f;
    }
}
