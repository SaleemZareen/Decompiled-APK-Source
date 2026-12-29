package org.apache.http.d0.h;

import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.ConnectionClosedException;

/* JADX INFO: compiled from: ContentLengthInputStream.java */
/* JADX INFO: loaded from: classes2.dex */
public class g extends InputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f12588f;
    private long g = 0;
    private boolean h = false;
    private org.apache.http.e0.f i;

    public g(org.apache.http.e0.f fVar, long j) {
        this.i = null;
        org.apache.http.j0.a.i(fVar, "Session input buffer");
        this.i = fVar;
        org.apache.http.j0.a.h(j, "Content length");
        this.f12588f = j;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        org.apache.http.e0.f fVar = this.i;
        if (fVar instanceof org.apache.http.e0.a) {
            return Math.min(((org.apache.http.e0.a) fVar).length(), (int) (this.f12588f - this.g));
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.h) {
            return;
        }
        try {
            if (this.g < this.f12588f) {
                do {
                } while (read(new byte[RecyclerView.l.FLAG_MOVED]) >= 0);
            }
        } finally {
            this.h = true;
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.h) {
            throw new IOException("Attempted read from closed stream.");
        }
        if (this.g >= this.f12588f) {
            return -1;
        }
        int i = this.i.read();
        if (i != -1) {
            this.g++;
        } else if (this.g < this.f12588f) {
            throw new ConnectionClosedException("Premature end of Content-Length delimited message body (expected: " + this.f12588f + "; received: " + this.g);
        }
        return i;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        int i;
        if (j <= 0) {
            return 0L;
        }
        byte[] bArr = new byte[RecyclerView.l.FLAG_MOVED];
        long jMin = Math.min(j, this.f12588f - this.g);
        long j2 = 0;
        while (jMin > 0 && (i = read(bArr, 0, (int) Math.min(2048L, jMin))) != -1) {
            long j3 = i;
            j2 += j3;
            jMin -= j3;
        }
        return j2;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (!this.h) {
            long j = this.g;
            long j2 = this.f12588f;
            if (j >= j2) {
                return -1;
            }
            if (((long) i2) + j > j2) {
                i2 = (int) (j2 - j);
            }
            int i3 = this.i.read(bArr, i, i2);
            if (i3 != -1 || this.g >= this.f12588f) {
                if (i3 > 0) {
                    this.g += (long) i3;
                }
                return i3;
            }
            throw new ConnectionClosedException("Premature end of Content-Length delimited message body (expected: " + this.f12588f + "; received: " + this.g);
        }
        throw new IOException("Attempted read from closed stream.");
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
}
