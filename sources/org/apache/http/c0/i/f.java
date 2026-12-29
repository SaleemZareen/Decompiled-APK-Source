package org.apache.http.c0.i;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: HttpRFC6532Multipart.java */
/* JADX INFO: loaded from: classes2.dex */
class f extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<b> f12456f;

    public f(String str, Charset charset, String str2, List<b> list) {
        super(str, charset, str2);
        this.f12456f = list;
    }

    @Override // org.apache.http.c0.i.a
    protected void c(b bVar, OutputStream outputStream) throws IOException {
        Iterator<i> it = bVar.f().iterator();
        while (it.hasNext()) {
            a.k(it.next(), h.f12459b, outputStream);
        }
    }

    @Override // org.apache.http.c0.i.a
    public List<b> d() {
        return this.f12456f;
    }
}
