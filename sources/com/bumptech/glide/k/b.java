package com.bumptech.glide.k;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: StrictLineReader.java */
/* JADX INFO: loaded from: classes.dex */
class b implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InputStream f3145f;
    private final Charset g;
    private byte[] h;
    private int i;
    private int j;

    /* JADX INFO: compiled from: StrictLineReader.java */
    class a extends ByteArrayOutputStream {
        a(int i) {
            super(i);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i = ((ByteArrayOutputStream) this).count;
            if (i > 0 && ((ByteArrayOutputStream) this).buf[i - 1] == 13) {
                i--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i, b.this.g.name());
            } catch (UnsupportedEncodingException e2) {
                throw new AssertionError(e2);
            }
        }
    }

    public b(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    private void b() throws IOException {
        InputStream inputStream = this.f3145f;
        byte[] bArr = this.h;
        int i = inputStream.read(bArr, 0, bArr.length);
        if (i == -1) {
            throw new EOFException();
        }
        this.i = 0;
        this.j = i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f3145f) {
            if (this.h != null) {
                this.h = null;
                this.f3145f.close();
            }
        }
    }

    public boolean d() {
        return this.j == -1;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002b  */
    public String f() throws IOException {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.f3145f) {
            if (this.h == null) {
                throw new IOException("LineReader is closed");
            }
            if (this.i >= this.j) {
                b();
            }
            int i3 = this.i;
            while (true) {
                if (i3 == this.j) {
                    a aVar = new a((this.j - this.i) + 80);
                    loop1: while (true) {
                        byte[] bArr2 = this.h;
                        int i4 = this.i;
                        aVar.write(bArr2, i4, this.j - i4);
                        this.j = -1;
                        b();
                        i = this.i;
                        while (i != this.j) {
                            bArr = this.h;
                            if (bArr[i] == 10) {
                                break loop1;
                            }
                            i++;
                        }
                    }
                    int i5 = this.i;
                    if (i != i5) {
                        aVar.write(bArr, i5, i - i5);
                    }
                    this.i = i + 1;
                    return aVar.toString();
                }
                byte[] bArr3 = this.h;
                if (bArr3[i3] == 10) {
                    if (i3 != this.i) {
                        i2 = i3 - 1;
                        if (bArr3[i2] != 13) {
                            i2 = i3;
                        }
                    } else {
                        i2 = i3;
                    }
                    byte[] bArr4 = this.h;
                    int i6 = this.i;
                    String str = new String(bArr4, i6, i2 - i6, this.g.name());
                    this.i = i3 + 1;
                    return str;
                }
                i3++;
            }
        }
    }

    public b(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(c.f3147a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f3145f = inputStream;
        this.g = charset;
        this.h = new byte[i];
    }
}
