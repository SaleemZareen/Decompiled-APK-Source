package org.apache.http.d0.h;

import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.ConnectionClosedException;
import org.apache.http.HttpException;
import org.apache.http.MalformedChunkCodingException;
import org.apache.http.TruncatedChunkException;

/* JADX INFO: compiled from: ChunkedInputStream.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends InputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.apache.http.e0.f f12586f;
    private final org.apache.http.j0.d g;
    private final org.apache.http.b0.b h;
    private int i;
    private long j;
    private long k;
    private boolean l;
    private boolean m;
    private org.apache.http.d[] n;

    public e(org.apache.http.e0.f fVar, org.apache.http.b0.b bVar) {
        this.l = false;
        this.m = false;
        this.n = new org.apache.http.d[0];
        org.apache.http.j0.a.i(fVar, "Session input buffer");
        this.f12586f = fVar;
        this.k = 0L;
        this.g = new org.apache.http.j0.d(16);
        this.h = bVar == null ? org.apache.http.b0.b.h : bVar;
        this.i = 1;
    }

    private long a() throws IOException {
        int i = this.i;
        if (i != 1) {
            if (i != 3) {
                throw new IllegalStateException("Inconsistent codec state");
            }
            this.g.h();
            if (this.f12586f.b(this.g) == -1) {
                throw new MalformedChunkCodingException("CRLF expected at end of chunk");
            }
            if (!this.g.m()) {
                throw new MalformedChunkCodingException("Unexpected content at the end of chunk");
            }
            this.i = 1;
        }
        this.g.h();
        if (this.f12586f.b(this.g) == -1) {
            throw new ConnectionClosedException("Premature end of chunk coded message body: closing chunk expected");
        }
        int iK = this.g.k(59);
        if (iK < 0) {
            iK = this.g.length();
        }
        String strO = this.g.o(0, iK);
        try {
            return Long.parseLong(strO, 16);
        } catch (NumberFormatException unused) {
            throw new MalformedChunkCodingException("Bad chunk header: " + strO);
        }
    }

    private void b() throws IOException {
        if (this.i == Integer.MAX_VALUE) {
            throw new MalformedChunkCodingException("Corrupt data stream");
        }
        try {
            long jA = a();
            this.j = jA;
            if (jA < 0) {
                throw new MalformedChunkCodingException("Negative chunk size");
            }
            this.i = 2;
            this.k = 0L;
            if (jA == 0) {
                this.l = true;
                d();
            }
        } catch (MalformedChunkCodingException e2) {
            this.i = Integer.MAX_VALUE;
            throw e2;
        }
    }

    private void d() throws IOException {
        try {
            this.n = a.c(this.f12586f, this.h.d(), this.h.e(), null);
        } catch (HttpException e2) {
            MalformedChunkCodingException malformedChunkCodingException = new MalformedChunkCodingException("Invalid footer: " + e2.getMessage());
            malformedChunkCodingException.initCause(e2);
            throw malformedChunkCodingException;
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        org.apache.http.e0.f fVar = this.f12586f;
        if (fVar instanceof org.apache.http.e0.a) {
            return (int) Math.min(((org.apache.http.e0.a) fVar).length(), this.j - this.k);
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.m) {
            return;
        }
        try {
            if (!this.l && this.i != Integer.MAX_VALUE) {
                do {
                } while (read(new byte[RecyclerView.l.FLAG_MOVED]) >= 0);
            }
        } finally {
            this.l = true;
            this.m = true;
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.m) {
            throw new IOException("Attempted read from closed stream.");
        }
        if (this.l) {
            return -1;
        }
        if (this.i != 2) {
            b();
            if (this.l) {
                return -1;
            }
        }
        int i = this.f12586f.read();
        if (i != -1) {
            long j = this.k + 1;
            this.k = j;
            if (j >= this.j) {
                this.i = 3;
            }
        }
        return i;
    }

    public e(org.apache.http.e0.f fVar) {
        this(fVar, null);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (!this.m) {
            if (this.l) {
                return -1;
            }
            if (this.i != 2) {
                b();
                if (this.l) {
                    return -1;
                }
            }
            int i3 = this.f12586f.read(bArr, i, (int) Math.min(i2, this.j - this.k));
            if (i3 != -1) {
                long j = this.k + ((long) i3);
                this.k = j;
                if (j >= this.j) {
                    this.i = 3;
                }
                return i3;
            }
            this.l = true;
            throw new TruncatedChunkException("Truncated chunk ( expected size: " + this.j + "; actual size: " + this.k + ")");
        }
        throw new IOException("Attempted read from closed stream.");
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
}
