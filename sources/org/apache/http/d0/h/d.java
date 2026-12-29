package org.apache.http.d0.h;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: compiled from: AbstractSessionOutputBuffer.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class d implements org.apache.http.e0.g, org.apache.http.e0.a {
    private static final byte[] k = {13, 10};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f12580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private org.apache.http.j0.c f12581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Charset f12582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f12585f;
    private CodingErrorAction g;
    private CodingErrorAction h;
    private CharsetEncoder i;
    private ByteBuffer j;

    private void h(CoderResult coderResult) throws IOException {
        if (coderResult.isError()) {
            coderResult.throwException();
        }
        this.j.flip();
        while (this.j.hasRemaining()) {
            d(this.j.get());
        }
        this.j.compact();
    }

    private void k(CharBuffer charBuffer) throws IOException {
        if (charBuffer.hasRemaining()) {
            if (this.i == null) {
                CharsetEncoder charsetEncoderNewEncoder = this.f12582c.newEncoder();
                this.i = charsetEncoderNewEncoder;
                charsetEncoderNewEncoder.onMalformedInput(this.g);
                this.i.onUnmappableCharacter(this.h);
            }
            if (this.j == null) {
                this.j = ByteBuffer.allocate(1024);
            }
            this.i.reset();
            while (charBuffer.hasRemaining()) {
                h(this.i.encode(charBuffer, this.j, true));
            }
            h(this.i.flush(this.j));
            this.j.clear();
        }
    }

    @Override // org.apache.http.e0.g
    public org.apache.http.e0.e a() {
        return this.f12585f;
    }

    @Override // org.apache.http.e0.g
    public void b(String str) throws IOException {
        if (str == null) {
            return;
        }
        if (str.length() > 0) {
            if (this.f12583d) {
                for (int i = 0; i < str.length(); i++) {
                    d(str.charAt(i));
                }
            } else {
                k(CharBuffer.wrap(str));
            }
        }
        j(k);
    }

    @Override // org.apache.http.e0.g
    public void c(org.apache.http.j0.d dVar) throws IOException {
        if (dVar == null) {
            return;
        }
        int i = 0;
        if (this.f12583d) {
            int length = dVar.length();
            while (length > 0) {
                int iMin = Math.min(this.f12581b.g() - this.f12581b.l(), length);
                if (iMin > 0) {
                    this.f12581b.b(dVar, i, iMin);
                }
                if (this.f12581b.k()) {
                    g();
                }
                i += iMin;
                length -= iMin;
            }
        } else {
            k(CharBuffer.wrap(dVar.g(), 0, dVar.length()));
        }
        j(k);
    }

    @Override // org.apache.http.e0.g
    public void d(int i) throws IOException {
        if (this.f12581b.k()) {
            g();
        }
        this.f12581b.a(i);
    }

    @Override // org.apache.http.e0.g
    public void e(byte[] bArr, int i, int i2) throws IOException {
        if (bArr == null) {
            return;
        }
        if (i2 > this.f12584e || i2 > this.f12581b.g()) {
            g();
            this.f12580a.write(bArr, i, i2);
            this.f12585f.a(i2);
        } else {
            if (i2 > this.f12581b.g() - this.f12581b.l()) {
                g();
            }
            this.f12581b.c(bArr, i, i2);
        }
    }

    protected k f() {
        return new k();
    }

    @Override // org.apache.http.e0.g
    public void flush() throws IOException {
        g();
        this.f12580a.flush();
    }

    protected void g() throws IOException {
        int iL = this.f12581b.l();
        if (iL > 0) {
            this.f12580a.write(this.f12581b.e(), 0, iL);
            this.f12581b.h();
            this.f12585f.a(iL);
        }
    }

    protected void i(OutputStream outputStream, int i, org.apache.http.g0.e eVar) {
        org.apache.http.j0.a.i(outputStream, "Input stream");
        org.apache.http.j0.a.g(i, "Buffer size");
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        this.f12580a = outputStream;
        this.f12581b = new org.apache.http.j0.c(i);
        String str = (String) eVar.h("http.protocol.element-charset");
        Charset charsetForName = str != null ? Charset.forName(str) : org.apache.http.b.f12437b;
        this.f12582c = charsetForName;
        this.f12583d = charsetForName.equals(org.apache.http.b.f12437b);
        this.i = null;
        this.f12584e = eVar.c("http.connection.min-chunk-limit", 512);
        this.f12585f = f();
        CodingErrorAction codingErrorAction = (CodingErrorAction) eVar.h("http.malformed.input.action");
        if (codingErrorAction == null) {
            codingErrorAction = CodingErrorAction.REPORT;
        }
        this.g = codingErrorAction;
        CodingErrorAction codingErrorAction2 = (CodingErrorAction) eVar.h("http.unmappable.input.action");
        if (codingErrorAction2 == null) {
            codingErrorAction2 = CodingErrorAction.REPORT;
        }
        this.h = codingErrorAction2;
    }

    public void j(byte[] bArr) throws IOException {
        if (bArr == null) {
            return;
        }
        e(bArr, 0, bArr.length);
    }

    @Override // org.apache.http.e0.a
    public int length() {
        return this.f12581b.l();
    }
}
