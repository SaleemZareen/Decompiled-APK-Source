package com.fasterxml.jackson.core.io;

import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

/* JADX INFO: compiled from: UTF32Reader.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends Reader {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final c f4274f;
    protected InputStream g;
    protected byte[] h;
    protected int i;
    protected int j;
    protected final boolean k;
    protected char l = 0;
    protected int m;
    protected int n;
    protected final boolean o;
    protected char[] p;

    public k(c cVar, InputStream inputStream, byte[] bArr, int i, int i2, boolean z) {
        this.f4274f = cVar;
        this.g = inputStream;
        this.h = bArr;
        this.i = i;
        this.j = i2;
        this.k = z;
        this.o = inputStream != null;
    }

    private void a() {
        byte[] bArr = this.h;
        if (bArr != null) {
            this.h = null;
            this.f4274f.o(bArr);
        }
    }

    private boolean b(int i) throws IOException {
        int i2;
        this.n += this.j - i;
        if (i > 0) {
            int i3 = this.i;
            if (i3 > 0) {
                byte[] bArr = this.h;
                System.arraycopy(bArr, i3, bArr, 0, i);
                this.i = 0;
            }
            this.j = i;
        } else {
            this.i = 0;
            InputStream inputStream = this.g;
            int i4 = inputStream == null ? -1 : inputStream.read(this.h);
            if (i4 < 1) {
                this.j = 0;
                if (i4 >= 0) {
                    g();
                    throw null;
                }
                if (this.o) {
                    a();
                }
                return false;
            }
            this.j = i4;
        }
        while (true) {
            int i5 = this.j;
            if (i5 >= 4) {
                return true;
            }
            InputStream inputStream2 = this.g;
            if (inputStream2 == null) {
                i2 = -1;
            } else {
                byte[] bArr2 = this.h;
                i2 = inputStream2.read(bArr2, i5, bArr2.length - i5);
            }
            if (i2 < 1) {
                if (i2 >= 0) {
                    g();
                    throw null;
                }
                if (this.o) {
                    a();
                }
                h(this.j, 4);
                throw null;
            }
            this.j += i2;
        }
    }

    private void d(char[] cArr, int i, int i2) throws IOException {
        throw new ArrayIndexOutOfBoundsException("read(buf," + i + "," + i2 + "), cbuf[" + cArr.length + "]");
    }

    private void f(int i, int i2, String str) throws IOException {
        int i3 = (this.n + this.i) - 1;
        throw new CharConversionException("Invalid UTF-32 character 0x" + Integer.toHexString(i) + str + " at char #" + (this.m + i2) + ", byte #" + i3 + ")");
    }

    private void g() throws IOException {
        throw new IOException("Strange I/O stream, returned 0 bytes on read");
    }

    private void h(int i, int i2) throws IOException {
        int i3 = this.n + i;
        throw new CharConversionException("Unexpected EOF in the middle of a 4-byte UTF-32 char: got " + i + ", needed " + i2 + ", at char #" + this.m + ", byte #" + i3 + ")");
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.g;
        if (inputStream != null) {
            this.g = null;
            a();
            inputStream.close();
        }
    }

    @Override // java.io.Reader
    public int read() throws IOException {
        if (this.p == null) {
            this.p = new char[1];
        }
        if (read(this.p, 0, 1) < 1) {
            return -1;
        }
        return this.p[0];
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00cc A[LOOP:0: B:25:0x003d->B:43:0x00cc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ca A[SYNTHETIC] */
    @Override // java.io.Reader
    public int read(char[] cArr, int i, int i2) throws IOException {
        int i3;
        int i4;
        int i5;
        int i6;
        if (this.h == null) {
            return -1;
        }
        if (i2 < 1) {
            return i2;
        }
        if (i >= 0 && i + i2 <= cArr.length) {
            int i7 = i2 + i;
            char c2 = this.l;
            if (c2 != 0) {
                i3 = i + 1;
                cArr[i] = c2;
                this.l = (char) 0;
            } else {
                int i8 = this.j - this.i;
                if (i8 < 4 && !b(i8)) {
                    if (i8 == 0) {
                        return -1;
                    }
                    h(this.j - this.i, 4);
                    throw null;
                }
                i3 = i;
            }
            int i9 = this.j - 4;
            while (i3 < i7) {
                int i10 = this.i;
                if (this.k) {
                    byte[] bArr = this.h;
                    i4 = (bArr[i10] << 8) | (bArr[i10 + 1] & 255);
                    i5 = (bArr[i10 + 3] & 255) | ((bArr[i10 + 2] & 255) << 8);
                } else {
                    byte[] bArr2 = this.h;
                    int i11 = (bArr2[i10] & 255) | ((bArr2[i10 + 1] & 255) << 8);
                    i4 = (bArr2[i10 + 3] << 8) | (bArr2[i10 + 2] & 255);
                    i5 = i11;
                }
                int i12 = i10 + 4;
                this.i = i12;
                if (i4 != 0) {
                    int i13 = i4 & 65535;
                    int i14 = i5 | ((i13 - 1) << 16);
                    if (i13 > 16) {
                        f(i14, i3 - i, String.format(" (above 0x%08x)", 1114111));
                        throw null;
                    }
                    i6 = i3 + 1;
                    cArr[i3] = (char) ((i14 >> 10) + 55296);
                    int i15 = 56320 | (i14 & 1023);
                    if (i6 >= i7) {
                        this.l = (char) i14;
                    } else {
                        i5 = i15;
                        i3 = i6;
                        i6 = i3 + 1;
                        cArr[i3] = (char) i5;
                        if (i12 > i9) {
                            i3 = i6;
                        }
                    }
                } else {
                    i6 = i3 + 1;
                    cArr[i3] = (char) i5;
                    if (i12 > i9) {
                        i3 = i6;
                    }
                }
                i3 = i6;
                break;
            }
            int i16 = i3 - i;
            this.m += i16;
            return i16;
        }
        d(cArr, i, i2);
        throw null;
    }
}
