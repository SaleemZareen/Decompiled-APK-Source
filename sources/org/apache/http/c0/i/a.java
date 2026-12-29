package org.apache.http.c0.i;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: AbstractMultipartForm.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final org.apache.http.j0.c f12445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final org.apache.http.j0.c f12446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final org.apache.http.j0.c f12447e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Charset f12448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12449b;

    static {
        Charset charset = h.f12458a;
        f12445c = b(charset, ": ");
        f12446d = b(charset, "\r\n");
        f12447e = b(charset, "--");
    }

    public a(String str, Charset charset, String str2) {
        org.apache.http.j0.a.i(str, "Multipart subtype");
        org.apache.http.j0.a.i(str2, "Multipart boundary");
        this.f12448a = charset == null ? h.f12458a : charset;
        this.f12449b = str2;
    }

    private static org.apache.http.j0.c b(Charset charset, String str) {
        ByteBuffer byteBufferEncode = charset.encode(CharBuffer.wrap(str));
        org.apache.http.j0.c cVar = new org.apache.http.j0.c(byteBufferEncode.remaining());
        cVar.c(byteBufferEncode.array(), byteBufferEncode.position(), byteBufferEncode.remaining());
        return cVar;
    }

    private static void g(String str, OutputStream outputStream) throws IOException {
        i(b(h.f12458a, str), outputStream);
    }

    private static void h(String str, Charset charset, OutputStream outputStream) throws IOException {
        i(b(charset, str), outputStream);
    }

    private static void i(org.apache.http.j0.c cVar, OutputStream outputStream) throws IOException {
        outputStream.write(cVar.e(), 0, cVar.l());
    }

    protected static void j(i iVar, OutputStream outputStream) throws IOException {
        g(iVar.b(), outputStream);
        i(f12445c, outputStream);
        g(iVar.a(), outputStream);
        i(f12446d, outputStream);
    }

    protected static void k(i iVar, Charset charset, OutputStream outputStream) throws IOException {
        h(iVar.b(), charset, outputStream);
        i(f12445c, outputStream);
        h(iVar.a(), charset, outputStream);
        i(f12446d, outputStream);
    }

    void a(OutputStream outputStream, boolean z) throws IOException {
        org.apache.http.j0.c cVarB = b(this.f12448a, e());
        for (b bVar : d()) {
            i(f12447e, outputStream);
            i(cVarB, outputStream);
            org.apache.http.j0.c cVar = f12446d;
            i(cVar, outputStream);
            c(bVar, outputStream);
            i(cVar, outputStream);
            if (z) {
                bVar.e().a(outputStream);
            }
            i(cVar, outputStream);
        }
        org.apache.http.j0.c cVar2 = f12447e;
        i(cVar2, outputStream);
        i(cVarB, outputStream);
        i(cVar2, outputStream);
        i(f12446d, outputStream);
    }

    protected abstract void c(b bVar, OutputStream outputStream) throws IOException;

    public abstract List<b> d();

    public String e() {
        return this.f12449b;
    }

    public long f() {
        Iterator<b> it = d().iterator();
        long j = 0;
        while (it.hasNext()) {
            long jC = it.next().e().c();
            if (jC < 0) {
                return -1L;
            }
            j += jC;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            a(byteArrayOutputStream, false);
            return j + ((long) byteArrayOutputStream.toByteArray().length);
        } catch (IOException unused) {
            return -1L;
        }
    }

    public void l(OutputStream outputStream) throws IOException {
        a(outputStream, true);
    }
}
