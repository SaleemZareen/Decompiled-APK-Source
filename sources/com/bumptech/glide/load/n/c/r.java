package com.bumptech.glide.load.n.c;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: RecyclableBufferedInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class r extends FilterInputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile byte[] f3496f;
    private int g;
    private int h;
    private int i;
    private int j;
    private final com.bumptech.glide.load.engine.z.b k;

    /* JADX INFO: compiled from: RecyclableBufferedInputStream.java */
    static class a extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        a(String str) {
            super(str);
        }
    }

    public r(InputStream inputStream, com.bumptech.glide.load.engine.z.b bVar) {
        this(inputStream, bVar, 65536);
    }

    private int a(InputStream inputStream, byte[] bArr) throws IOException {
        int i = this.i;
        if (i != -1) {
            int i2 = this.j - i;
            int i3 = this.h;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.g == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i3) {
                        i3 = length;
                    }
                    byte[] bArr2 = (byte[]) this.k.e(i3, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f3496f = bArr2;
                    this.k.d(bArr);
                    bArr = bArr2;
                } else if (i > 0) {
                    System.arraycopy(bArr, i, bArr, 0, bArr.length - i);
                }
                int i4 = this.j - this.i;
                this.j = i4;
                this.i = 0;
                this.g = 0;
                int i5 = inputStream.read(bArr, i4, bArr.length - i4);
                int i6 = this.j;
                if (i5 > 0) {
                    i6 += i5;
                }
                this.g = i6;
                return i5;
            }
        }
        int i7 = inputStream.read(bArr);
        if (i7 > 0) {
            this.i = -1;
            this.j = 0;
            this.g = i7;
        }
        return i7;
    }

    private static IOException f() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f3496f == null || inputStream == null) {
            f();
            throw null;
        }
        return (this.g - this.j) + inputStream.available();
    }

    public synchronized void b() {
        this.h = this.f3496f.length;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f3496f != null) {
            this.k.d(this.f3496f);
            this.f3496f = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public synchronized void d() {
        if (this.f3496f != null) {
            this.k.d(this.f3496f);
            this.f3496f = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        this.h = Math.max(this.h, i);
        this.i = this.j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        byte[] bArr = this.f3496f;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            f();
            throw null;
        }
        if (this.j >= this.g && a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f3496f && (bArr = this.f3496f) == null) {
            f();
            throw null;
        }
        int i = this.g;
        int i2 = this.j;
        if (i - i2 <= 0) {
            return -1;
        }
        this.j = i2 + 1;
        return bArr[i2] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f3496f == null) {
            throw new IOException("Stream is closed");
        }
        int i = this.i;
        if (-1 == i) {
            throw new a("Mark has been invalidated, pos: " + this.j + " markLimit: " + this.h);
        }
        this.j = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) throws IOException {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.f3496f;
        if (bArr == null) {
            f();
            throw null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            f();
            throw null;
        }
        int i = this.g;
        int i2 = this.j;
        if (i - i2 >= j) {
            this.j = (int) (((long) i2) + j);
            return j;
        }
        long j2 = ((long) i) - ((long) i2);
        this.j = i;
        if (this.i == -1 || j > this.h) {
            return j2 + inputStream.skip(j - j2);
        }
        if (a(inputStream, bArr) == -1) {
            return j2;
        }
        int i3 = this.g;
        int i4 = this.j;
        if (i3 - i4 >= j - j2) {
            this.j = (int) ((((long) i4) + j) - j2);
            return j;
        }
        long j3 = (j2 + ((long) i3)) - ((long) i4);
        this.j = i3;
        return j3;
    }

    r(InputStream inputStream, com.bumptech.glide.load.engine.z.b bVar, int i) {
        super(inputStream);
        this.i = -1;
        this.k = bVar;
        this.f3496f = (byte[]) bVar.e(i, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4;
        byte[] bArr2 = this.f3496f;
        if (bArr2 == null) {
            f();
            throw null;
        }
        if (i2 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i5 = this.j;
            int i6 = this.g;
            if (i5 < i6) {
                int i7 = i6 - i5 >= i2 ? i2 : i6 - i5;
                System.arraycopy(bArr2, i5, bArr, i, i7);
                this.j += i7;
                if (i7 == i2 || inputStream.available() == 0) {
                    return i7;
                }
                i += i7;
                i3 = i2 - i7;
            } else {
                i3 = i2;
            }
            while (true) {
                if (this.i == -1 && i3 >= bArr2.length) {
                    i4 = inputStream.read(bArr, i, i3);
                    if (i4 == -1) {
                        return i3 != i2 ? i2 - i3 : -1;
                    }
                } else {
                    if (a(inputStream, bArr2) == -1) {
                        return i3 != i2 ? i2 - i3 : -1;
                    }
                    if (bArr2 != this.f3496f && (bArr2 = this.f3496f) == null) {
                        f();
                        throw null;
                    }
                    int i8 = this.g;
                    int i9 = this.j;
                    i4 = i8 - i9 >= i3 ? i3 : i8 - i9;
                    System.arraycopy(bArr2, i9, bArr, i, i4);
                    this.j += i4;
                }
                i3 -= i4;
                if (i3 == 0) {
                    return i2;
                }
                if (inputStream.available() == 0) {
                    return i2 - i3;
                }
                i += i4;
            }
        } else {
            f();
            throw null;
        }
    }
}
