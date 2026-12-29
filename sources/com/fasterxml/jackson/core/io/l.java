package com.fasterxml.jackson.core.io;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;

/* JADX INFO: compiled from: UTF8Writer.java */
/* JADX INFO: loaded from: classes.dex */
public final class l extends Writer {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f4275f;
    private OutputStream g;
    private byte[] h;
    private final int i;
    private int j;
    private int k;

    public l(c cVar, OutputStream outputStream) {
        this.f4275f = cVar;
        this.g = outputStream;
        byte[] bArrH = cVar.h();
        this.h = bArrH;
        this.i = bArrH.length - 4;
        this.j = 0;
    }

    protected static void b(int i) throws IOException {
        throw new IOException(d(i));
    }

    protected static String d(int i) {
        if (i > 1114111) {
            return "Illegal character point (0x" + Integer.toHexString(i) + ") to output; max is 0x10FFFF as per RFC 4627";
        }
        if (i < 55296) {
            return "Illegal character point (0x" + Integer.toHexString(i) + ") to output";
        }
        if (i <= 56319) {
            return "Unmatched first part of surrogate pair (0x" + Integer.toHexString(i) + ")";
        }
        return "Unmatched second part of surrogate pair (0x" + Integer.toHexString(i) + ")";
    }

    protected int a(int i) throws IOException {
        int i2 = this.k;
        this.k = 0;
        if (i >= 56320 && i <= 57343) {
            return ((i2 - 55296) << 10) + 65536 + (i - 56320);
        }
        throw new IOException("Broken surrogate pair: first char 0x" + Integer.toHexString(i2) + ", second 0x" + Integer.toHexString(i) + "; illegal combination");
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(char c2) throws IOException {
        append(c2);
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        OutputStream outputStream = this.g;
        if (outputStream != null) {
            int i = this.j;
            if (i > 0) {
                outputStream.write(this.h, 0, i);
                this.j = 0;
            }
            OutputStream outputStream2 = this.g;
            this.g = null;
            byte[] bArr = this.h;
            if (bArr != null) {
                this.h = null;
                this.f4275f.q(bArr);
            }
            outputStream2.close();
            int i2 = this.k;
            this.k = 0;
            if (i2 <= 0) {
                return;
            }
            b(i2);
            throw null;
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        OutputStream outputStream = this.g;
        if (outputStream != null) {
            int i = this.j;
            if (i > 0) {
                outputStream.write(this.h, 0, i);
                this.j = 0;
            }
            this.g.flush();
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        write(cArr, 0, cArr.length);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c2) throws IOException {
        write(c2);
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) throws IOException {
        if (i2 < 2) {
            if (i2 == 1) {
                write(cArr[i]);
                return;
            }
            return;
        }
        if (this.k > 0) {
            i2--;
            write(a(cArr[i]));
            i++;
        }
        int i3 = this.j;
        byte[] bArr = this.h;
        int i4 = this.i;
        int i5 = i2 + i;
        while (i < i5) {
            if (i3 >= i4) {
                this.g.write(bArr, 0, i3);
                i3 = 0;
            }
            int i6 = i + 1;
            char c2 = cArr[i];
            if (c2 < 128) {
                int i7 = i3 + 1;
                bArr[i3] = (byte) c2;
                int i8 = i5 - i6;
                int i9 = i4 - i7;
                if (i8 > i9) {
                    i8 = i9;
                }
                int i10 = i8 + i6;
                while (true) {
                    i = i6;
                    i3 = i7;
                    if (i >= i10) {
                        continue;
                    } else {
                        i6 = i + 1;
                        c2 = cArr[i];
                        if (c2 < 128) {
                            i7 = i3 + 1;
                            bArr[i3] = (byte) c2;
                        }
                    }
                }
            }
            if (c2 < 2048) {
                int i11 = i3 + 1;
                bArr[i3] = (byte) ((c2 >> 6) | 192);
                i3 = i11 + 1;
                bArr[i11] = (byte) ((c2 & '?') | 128);
                i = i6;
            } else if (c2 < 55296 || c2 > 57343) {
                int i12 = i3 + 1;
                bArr[i3] = (byte) ((c2 >> '\f') | 224);
                int i13 = i12 + 1;
                bArr[i12] = (byte) (((c2 >> 6) & 63) | 128);
                bArr[i13] = (byte) ((c2 & '?') | 128);
                i = i6;
                i3 = i13 + 1;
            } else {
                if (c2 > 56319) {
                    this.j = i3;
                    b(c2);
                    throw null;
                }
                this.k = c2;
                if (i6 >= i5) {
                    break;
                }
                i = i6 + 1;
                int iA = a(cArr[i6]);
                if (iA > 1114111) {
                    this.j = i3;
                    b(iA);
                    throw null;
                }
                int i14 = i3 + 1;
                bArr[i3] = (byte) ((iA >> 18) | 240);
                int i15 = i14 + 1;
                bArr[i14] = (byte) (((iA >> 12) & 63) | 128);
                int i16 = i15 + 1;
                bArr[i15] = (byte) (((iA >> 6) & 63) | 128);
                i3 = i16 + 1;
                bArr[i16] = (byte) ((iA & 63) | 128);
            }
        }
        this.j = i3;
    }

    @Override // java.io.Writer
    public void write(int i) throws IOException {
        int i2;
        if (this.k > 0) {
            i = a(i);
        } else if (i >= 55296 && i <= 57343) {
            if (i <= 56319) {
                this.k = i;
                return;
            } else {
                b(i);
                throw null;
            }
        }
        int i3 = this.j;
        if (i3 >= this.i) {
            this.g.write(this.h, 0, i3);
            this.j = 0;
        }
        if (i < 128) {
            byte[] bArr = this.h;
            int i4 = this.j;
            this.j = i4 + 1;
            bArr[i4] = (byte) i;
            return;
        }
        int i5 = this.j;
        if (i < 2048) {
            byte[] bArr2 = this.h;
            int i6 = i5 + 1;
            bArr2[i5] = (byte) ((i >> 6) | 192);
            i2 = i6 + 1;
            bArr2[i6] = (byte) ((i & 63) | 128);
        } else if (i <= 65535) {
            byte[] bArr3 = this.h;
            int i7 = i5 + 1;
            bArr3[i5] = (byte) ((i >> 12) | 224);
            int i8 = i7 + 1;
            bArr3[i7] = (byte) (((i >> 6) & 63) | 128);
            bArr3[i8] = (byte) ((i & 63) | 128);
            i2 = i8 + 1;
        } else if (i <= 1114111) {
            byte[] bArr4 = this.h;
            int i9 = i5 + 1;
            bArr4[i5] = (byte) ((i >> 18) | 240);
            int i10 = i9 + 1;
            bArr4[i9] = (byte) (((i >> 12) & 63) | 128);
            int i11 = i10 + 1;
            bArr4[i10] = (byte) (((i >> 6) & 63) | 128);
            i2 = i11 + 1;
            bArr4[i11] = (byte) ((i & 63) | 128);
        } else {
            b(i);
            throw null;
        }
        this.j = i2;
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        write(str, 0, str.length());
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) throws IOException {
        if (i2 < 2) {
            if (i2 == 1) {
                write(str.charAt(i));
                return;
            }
            return;
        }
        if (this.k > 0) {
            i2--;
            write(a(str.charAt(i)));
            i++;
        }
        int i3 = this.j;
        byte[] bArr = this.h;
        int i4 = this.i;
        int i5 = i2 + i;
        while (i < i5) {
            if (i3 >= i4) {
                this.g.write(bArr, 0, i3);
                i3 = 0;
            }
            int i6 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                int i7 = i3 + 1;
                bArr[i3] = (byte) cCharAt;
                int i8 = i5 - i6;
                int i9 = i4 - i7;
                if (i8 > i9) {
                    i8 = i9;
                }
                int i10 = i8 + i6;
                while (true) {
                    i = i6;
                    i3 = i7;
                    if (i >= i10) {
                        continue;
                    } else {
                        i6 = i + 1;
                        cCharAt = str.charAt(i);
                        if (cCharAt < 128) {
                            i7 = i3 + 1;
                            bArr[i3] = (byte) cCharAt;
                        }
                    }
                }
            }
            if (cCharAt < 2048) {
                int i11 = i3 + 1;
                bArr[i3] = (byte) ((cCharAt >> 6) | 192);
                i3 = i11 + 1;
                bArr[i11] = (byte) ((cCharAt & '?') | 128);
                i = i6;
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                int i12 = i3 + 1;
                bArr[i3] = (byte) ((cCharAt >> '\f') | 224);
                int i13 = i12 + 1;
                bArr[i12] = (byte) (((cCharAt >> 6) & 63) | 128);
                bArr[i13] = (byte) ((cCharAt & '?') | 128);
                i = i6;
                i3 = i13 + 1;
            } else if (cCharAt <= 56319) {
                this.k = cCharAt;
                if (i6 >= i5) {
                    break;
                }
                i = i6 + 1;
                int iA = a(str.charAt(i6));
                if (iA <= 1114111) {
                    int i14 = i3 + 1;
                    bArr[i3] = (byte) ((iA >> 18) | 240);
                    int i15 = i14 + 1;
                    bArr[i14] = (byte) (((iA >> 12) & 63) | 128);
                    int i16 = i15 + 1;
                    bArr[i15] = (byte) (((iA >> 6) & 63) | 128);
                    i3 = i16 + 1;
                    bArr[i16] = (byte) ((iA & 63) | 128);
                } else {
                    this.j = i3;
                    b(iA);
                    throw null;
                }
            } else {
                this.j = i3;
                b(cCharAt);
                throw null;
            }
        }
        this.j = i3;
    }
}
