package f;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: InflaterSource.java */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f11597f;
    private final Inflater g;
    private int h;
    private boolean i;

    k(e eVar, Inflater inflater) {
        if (eVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.f11597f = eVar;
        this.g = inflater;
    }

    private void b() throws IOException {
        int i = this.h;
        if (i == 0) {
            return;
        }
        int remaining = i - this.g.getRemaining();
        this.h -= remaining;
        this.f11597f.skip(remaining);
    }

    public final boolean a() throws IOException {
        if (!this.g.needsInput()) {
            return false;
        }
        b();
        if (this.g.getRemaining() != 0) {
            throw new IllegalStateException("?");
        }
        if (this.f11597f.x0()) {
            return true;
        }
        p pVar = this.f11597f.l().f11589f;
        int i = pVar.f11607c;
        int i2 = pVar.f11606b;
        int i3 = i - i2;
        this.h = i3;
        this.g.setInput(pVar.f11605a, i2, i3);
        return false;
    }

    @Override // f.t
    public long a1(c cVar, long j) throws IOException {
        boolean zA;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.i) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        do {
            zA = a();
            try {
                p pVarT = cVar.T(1);
                int iInflate = this.g.inflate(pVarT.f11605a, pVarT.f11607c, (int) Math.min(j, 8192 - pVarT.f11607c));
                if (iInflate > 0) {
                    pVarT.f11607c += iInflate;
                    long j2 = iInflate;
                    cVar.g += j2;
                    return j2;
                }
                if (!this.g.finished() && !this.g.needsDictionary()) {
                }
                b();
                if (pVarT.f11606b != pVarT.f11607c) {
                    return -1L;
                }
                cVar.f11589f = pVarT.b();
                q.a(pVarT);
                return -1L;
            } catch (DataFormatException e2) {
                throw new IOException(e2);
            }
        } while (!zA);
        throw new EOFException("source exhausted prematurely");
    }

    @Override // f.t, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.i) {
            return;
        }
        this.g.end();
        this.i = true;
        this.f11597f.close();
    }

    @Override // f.t
    public u r() {
        return this.f11597f.r();
    }
}
