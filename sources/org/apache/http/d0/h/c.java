package org.apache.http.d0.h;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: compiled from: AbstractSessionInputBuffer.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class c implements org.apache.http.e0.f, org.apache.http.e0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f12574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f12575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private org.apache.http.j0.c f12576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Charset f12577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f12578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12579f;
    private int g;
    private k h;
    private CodingErrorAction i;
    private CodingErrorAction j;
    private int k;
    private int l;
    private CharsetDecoder m;
    private CharBuffer n;

    private int e(org.apache.http.j0.d dVar, ByteBuffer byteBuffer) throws IOException {
        int iH = 0;
        if (!byteBuffer.hasRemaining()) {
            return 0;
        }
        if (this.m == null) {
            CharsetDecoder charsetDecoderNewDecoder = this.f12577d.newDecoder();
            this.m = charsetDecoderNewDecoder;
            charsetDecoderNewDecoder.onMalformedInput(this.i);
            this.m.onUnmappableCharacter(this.j);
        }
        if (this.n == null) {
            this.n = CharBuffer.allocate(1024);
        }
        this.m.reset();
        while (byteBuffer.hasRemaining()) {
            iH += h(this.m.decode(byteBuffer, this.n, true), dVar, byteBuffer);
        }
        int iH2 = iH + h(this.m.flush(this.n), dVar, byteBuffer);
        this.n.clear();
        return iH2;
    }

    private int h(CoderResult coderResult, org.apache.http.j0.d dVar, ByteBuffer byteBuffer) throws IOException {
        if (coderResult.isError()) {
            coderResult.throwException();
        }
        this.n.flip();
        int iRemaining = this.n.remaining();
        while (this.n.hasRemaining()) {
            dVar.a(this.n.get());
        }
        this.n.compact();
        return iRemaining;
    }

    private int k(org.apache.http.j0.d dVar) throws IOException {
        int iL = this.f12576c.l();
        if (iL > 0) {
            if (this.f12576c.f(iL - 1) == 10) {
                iL--;
            }
            if (iL > 0 && this.f12576c.f(iL - 1) == 13) {
                iL--;
            }
        }
        if (this.f12578e) {
            dVar.c(this.f12576c, 0, iL);
        } else {
            iL = e(dVar, ByteBuffer.wrap(this.f12576c.e(), 0, iL));
        }
        this.f12576c.h();
        return iL;
    }

    private int l(org.apache.http.j0.d dVar, int i) throws IOException {
        int i2 = this.k;
        this.k = i + 1;
        if (i > i2 && this.f12575b[i - 1] == 13) {
            i--;
        }
        int i3 = i - i2;
        if (!this.f12578e) {
            return e(dVar, ByteBuffer.wrap(this.f12575b, i2, i3));
        }
        dVar.e(this.f12575b, i2, i3);
        return i3;
    }

    private int m() {
        for (int i = this.k; i < this.l; i++) {
            if (this.f12575b[i] == 10) {
                return i;
            }
        }
        return -1;
    }

    @Override // org.apache.http.e0.f
    public org.apache.http.e0.e a() {
        return this.h;
    }

    @Override // org.apache.http.e0.f
    public int b(org.apache.http.j0.d dVar) throws IOException {
        org.apache.http.j0.a.i(dVar, "Char array buffer");
        boolean z = true;
        int iG = 0;
        while (z) {
            int iM = m();
            if (iM == -1) {
                if (i()) {
                    int i = this.l;
                    int i2 = this.k;
                    this.f12576c.c(this.f12575b, i2, i - i2);
                    this.k = this.l;
                }
                iG = g();
                if (iG == -1) {
                }
                if (this.f12579f <= 0 && this.f12576c.l() >= this.f12579f) {
                    throw new IOException("Maximum line length limit exceeded");
                }
            } else {
                if (this.f12576c.j()) {
                    return l(dVar, iM);
                }
                int i3 = iM + 1;
                int i4 = this.k;
                this.f12576c.c(this.f12575b, i4, i3 - i4);
                this.k = i3;
            }
            z = false;
            if (this.f12579f <= 0) {
            }
        }
        if (iG == -1 && this.f12576c.j()) {
            return -1;
        }
        return k(dVar);
    }

    protected k f() {
        return new k();
    }

    protected int g() throws IOException {
        int i = this.k;
        if (i > 0) {
            int i2 = this.l - i;
            if (i2 > 0) {
                byte[] bArr = this.f12575b;
                System.arraycopy(bArr, i, bArr, 0, i2);
            }
            this.k = 0;
            this.l = i2;
        }
        int i3 = this.l;
        byte[] bArr2 = this.f12575b;
        int i4 = this.f12574a.read(bArr2, i3, bArr2.length - i3);
        if (i4 == -1) {
            return -1;
        }
        this.l = i3 + i4;
        this.h.a(i4);
        return i4;
    }

    protected boolean i() {
        return this.k < this.l;
    }

    protected void j(InputStream inputStream, int i, org.apache.http.g0.e eVar) {
        org.apache.http.j0.a.i(inputStream, "Input stream");
        org.apache.http.j0.a.g(i, "Buffer size");
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        this.f12574a = inputStream;
        this.f12575b = new byte[i];
        this.k = 0;
        this.l = 0;
        this.f12576c = new org.apache.http.j0.c(i);
        String str = (String) eVar.h("http.protocol.element-charset");
        Charset charsetForName = str != null ? Charset.forName(str) : org.apache.http.b.f12437b;
        this.f12577d = charsetForName;
        this.f12578e = charsetForName.equals(org.apache.http.b.f12437b);
        this.m = null;
        this.f12579f = eVar.c("http.connection.max-line-length", -1);
        this.g = eVar.c("http.connection.min-chunk-limit", 512);
        this.h = f();
        CodingErrorAction codingErrorAction = (CodingErrorAction) eVar.h("http.malformed.input.action");
        if (codingErrorAction == null) {
            codingErrorAction = CodingErrorAction.REPORT;
        }
        this.i = codingErrorAction;
        CodingErrorAction codingErrorAction2 = (CodingErrorAction) eVar.h("http.unmappable.input.action");
        if (codingErrorAction2 == null) {
            codingErrorAction2 = CodingErrorAction.REPORT;
        }
        this.j = codingErrorAction2;
    }

    @Override // org.apache.http.e0.a
    public int length() {
        return this.l - this.k;
    }

    @Override // org.apache.http.e0.f
    public int read() throws IOException {
        while (!i()) {
            if (g() == -1) {
                return -1;
            }
        }
        byte[] bArr = this.f12575b;
        int i = this.k;
        this.k = i + 1;
        return bArr[i] & 255;
    }

    @Override // org.apache.http.e0.f
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (bArr == null) {
            return 0;
        }
        if (i()) {
            int iMin = Math.min(i2, this.l - this.k);
            System.arraycopy(this.f12575b, this.k, bArr, i, iMin);
            this.k += iMin;
            return iMin;
        }
        if (i2 > this.g) {
            int i3 = this.f12574a.read(bArr, i, i2);
            if (i3 > 0) {
                this.h.a(i3);
            }
            return i3;
        }
        while (!i()) {
            if (g() == -1) {
                return -1;
            }
        }
        int iMin2 = Math.min(i2, this.l - this.k);
        System.arraycopy(this.f12575b, this.k, bArr, i, iMin2);
        this.k += iMin2;
        return iMin2;
    }
}
