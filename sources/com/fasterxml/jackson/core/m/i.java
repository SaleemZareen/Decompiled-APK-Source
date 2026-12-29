package com.fasterxml.jackson.core.m;

import com.fasterxml.jackson.core.j;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: WriterBasedJsonGenerator.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends c {
    protected static final char[] z = com.fasterxml.jackson.core.io.a.d();
    protected final Writer q;
    protected char r;
    protected char[] s;
    protected int t;
    protected int u;
    protected int v;
    protected char[] w;
    protected j x;
    protected char[] y;

    public i(com.fasterxml.jackson.core.io.c cVar, int i, com.fasterxml.jackson.core.h hVar, Writer writer) {
        super(cVar, i, hVar);
        this.r = '\"';
        this.q = writer;
        char[] cArrD = cVar.d();
        this.s = cArrD;
        this.v = cArrD.length;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0031 A[PHI: r6
      0x0031: PHI (r6v6 int) = (r6v2 int), (r6v7 int) binds: [B:15:0x002d, B:10:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    private void A0(int i) throws IOException {
        char c2;
        int[] iArr = this.k;
        int i2 = this.l;
        if (i2 < 1) {
            i2 = 65535;
        }
        int iMin = Math.min(iArr.length, i2 + 1);
        com.fasterxml.jackson.core.io.b bVar = this.m;
        int i3 = 0;
        int iE0 = 0;
        int i4 = 0;
        while (i3 < i) {
            do {
                c2 = this.s[i3];
                if (c2 < iMin) {
                    i4 = iArr[c2];
                    if (i4 != 0) {
                        break;
                    } else {
                        i3++;
                    }
                } else {
                    if (c2 > i2) {
                        i4 = -1;
                        break;
                    }
                    j jVarB = bVar.b(c2);
                    this.x = jVarB;
                    if (jVarB != null) {
                        i4 = -2;
                        break;
                    }
                    i3++;
                }
            } while (i3 < i);
            int i5 = i3 - iE0;
            if (i5 > 0) {
                this.q.write(this.s, iE0, i5);
                if (i3 >= i) {
                    return;
                }
            }
            i3++;
            iE0 = e0(this.s, i3, i, c2, i4);
        }
    }

    private void C0(String str) throws IOException {
        int length = str.length();
        int i = this.v;
        if (length > i) {
            k0(str);
            return;
        }
        if (this.u + length > i) {
            c0();
        }
        str.getChars(0, length, this.s, this.u);
        if (this.m != null) {
            G0(length);
            return;
        }
        int i2 = this.l;
        if (i2 != 0) {
            F0(length, i2);
        } else {
            D0(length);
        }
    }

    private void D0(int i) throws IOException {
        int i2;
        int i3 = this.u + i;
        int[] iArr = this.k;
        int length = iArr.length;
        while (this.u < i3) {
            do {
                char[] cArr = this.s;
                int i4 = this.u;
                char c2 = cArr[i4];
                if (c2 >= length || iArr[c2] == 0) {
                    i2 = i4 + 1;
                    this.u = i2;
                } else {
                    int i5 = this.t;
                    int i6 = i4 - i5;
                    if (i6 > 0) {
                        this.q.write(cArr, i5, i6);
                    }
                    char[] cArr2 = this.s;
                    int i7 = this.u;
                    this.u = i7 + 1;
                    char c3 = cArr2[i7];
                    g0(c3, iArr[c3]);
                }
            } while (i2 < i3);
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    /* JADX WARN: Code duplicated, block: B:22:0x002a A[SYNTHETIC] */
    private void F0(int i, int i2) throws IOException {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = this.u + i;
        int[] iArr = this.k;
        int iMin = Math.min(iArr.length, i2 + 1);
        while (this.u < i7) {
            do {
                char[] cArr = this.s;
                int i8 = this.u;
                char c2 = cArr[i8];
                if (c2 < iMin) {
                    i3 = iArr[c2];
                    if (i3 != 0) {
                        i4 = this.t;
                        i5 = i8 - i4;
                        if (i5 > 0) {
                            this.q.write(cArr, i4, i5);
                        }
                        this.u++;
                        g0(c2, i3);
                    }
                    i6 = i8 + 1;
                    this.u = i6;
                } else {
                    if (c2 > i2) {
                        i3 = -1;
                        i4 = this.t;
                        i5 = i8 - i4;
                        if (i5 > 0) {
                            this.q.write(cArr, i4, i5);
                        }
                        this.u++;
                        g0(c2, i3);
                    }
                    i6 = i8 + 1;
                    this.u = i6;
                }
            } while (i6 < i7);
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0042 A[SYNTHETIC] */
    private void G0(int i) throws IOException {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.u + i;
        int[] iArr = this.k;
        int i7 = this.l;
        if (i7 < 1) {
            i7 = 65535;
        }
        int iMin = Math.min(iArr.length, i7 + 1);
        com.fasterxml.jackson.core.io.b bVar = this.m;
        while (this.u < i6) {
            do {
                char c2 = this.s[this.u];
                if (c2 < iMin) {
                    i2 = iArr[c2];
                    if (i2 != 0) {
                        int i8 = this.u;
                        i3 = this.t;
                        i4 = i8 - i3;
                        if (i4 > 0) {
                            this.q.write(this.s, i3, i4);
                        }
                        this.u++;
                        g0(c2, i2);
                    }
                    i5 = this.u + 1;
                    this.u = i5;
                } else {
                    if (c2 > i7) {
                        i2 = -1;
                    } else {
                        j jVarB = bVar.b(c2);
                        this.x = jVarB;
                        if (jVarB != null) {
                            i2 = -2;
                        }
                        i5 = this.u + 1;
                        this.u = i5;
                    }
                    int i9 = this.u;
                    i3 = this.t;
                    i4 = i9 - i3;
                    if (i4 > 0) {
                        this.q.write(this.s, i3, i4);
                    }
                    this.u++;
                    g0(c2, i2);
                }
            } while (i5 < i6);
            return;
        }
    }

    private void I0(String str) throws IOException {
        int i = this.v;
        int i2 = this.u;
        int i3 = i - i2;
        str.getChars(0, i3, this.s, i2);
        this.u += i3;
        c0();
        int length = str.length() - i3;
        while (true) {
            int i4 = this.v;
            if (length <= i4) {
                str.getChars(i3, i3 + length, this.s, 0);
                this.t = 0;
                this.u = length;
                return;
            } else {
                int i5 = i3 + i4;
                str.getChars(i3, i5, this.s, 0);
                this.t = 0;
                this.u = i4;
                c0();
                length -= i4;
                i3 = i5;
            }
        }
    }

    private char[] b0() {
        char[] cArr = {'\\', 0, '\\', 'u', '0', '0', 0, 0, '\\', 'u', 0, 0, 0, 0};
        this.w = cArr;
        return cArr;
    }

    private int e0(char[] cArr, int i, int i2, char c2, int i3) throws IOException {
        String value;
        int i4;
        if (i3 >= 0) {
            if (i > 1 && i < i2) {
                int i5 = i - 2;
                cArr[i5] = '\\';
                cArr[i5 + 1] = (char) i3;
                return i5;
            }
            char[] cArrB0 = this.w;
            if (cArrB0 == null) {
                cArrB0 = b0();
            }
            cArrB0[1] = (char) i3;
            this.q.write(cArrB0, 0, 2);
            return i;
        }
        if (i3 == -2) {
            j jVar = this.x;
            if (jVar == null) {
                value = this.m.b(c2).getValue();
            } else {
                value = jVar.getValue();
                this.x = null;
            }
            int length = value.length();
            if (i < length || i >= i2) {
                this.q.write(value);
                return i;
            }
            int i6 = i - length;
            value.getChars(0, length, cArr, i6);
            return i6;
        }
        if (i <= 5 || i >= i2) {
            char[] cArrB1 = this.w;
            if (cArrB1 == null) {
                cArrB1 = b0();
            }
            this.t = this.u;
            if (c2 <= 255) {
                char[] cArr2 = z;
                cArrB1[6] = cArr2[c2 >> 4];
                cArrB1[7] = cArr2[c2 & 15];
                this.q.write(cArrB1, 2, 6);
                return i;
            }
            int i7 = (c2 >> '\b') & 255;
            int i8 = c2 & 255;
            char[] cArr3 = z;
            cArrB1[10] = cArr3[i7 >> 4];
            cArrB1[11] = cArr3[i7 & 15];
            cArrB1[12] = cArr3[i8 >> 4];
            cArrB1[13] = cArr3[i8 & 15];
            this.q.write(cArrB1, 8, 6);
            return i;
        }
        int i9 = i - 6;
        int i10 = i9 + 1;
        cArr[i9] = '\\';
        int i11 = i10 + 1;
        cArr[i10] = 'u';
        if (c2 > 255) {
            int i12 = (c2 >> '\b') & 255;
            int i13 = i11 + 1;
            char[] cArr4 = z;
            cArr[i11] = cArr4[i12 >> 4];
            i4 = i13 + 1;
            cArr[i13] = cArr4[i12 & 15];
            c2 = (char) (c2 & 255);
        } else {
            int i14 = i11 + 1;
            cArr[i11] = '0';
            i4 = i14 + 1;
            cArr[i14] = '0';
        }
        int i15 = i4 + 1;
        char[] cArr5 = z;
        cArr[i4] = cArr5[c2 >> 4];
        cArr[i15] = cArr5[c2 & 15];
        return i15 - 5;
    }

    private void g0(char c2, int i) throws IOException {
        String value;
        int i2;
        if (i >= 0) {
            int i3 = this.u;
            if (i3 >= 2) {
                int i4 = i3 - 2;
                this.t = i4;
                char[] cArr = this.s;
                cArr[i4] = '\\';
                cArr[i4 + 1] = (char) i;
                return;
            }
            char[] cArrB0 = this.w;
            if (cArrB0 == null) {
                cArrB0 = b0();
            }
            this.t = this.u;
            cArrB0[1] = (char) i;
            this.q.write(cArrB0, 0, 2);
            return;
        }
        if (i == -2) {
            j jVar = this.x;
            if (jVar == null) {
                value = this.m.b(c2).getValue();
            } else {
                value = jVar.getValue();
                this.x = null;
            }
            int length = value.length();
            int i5 = this.u;
            if (i5 < length) {
                this.t = i5;
                this.q.write(value);
                return;
            } else {
                int i6 = i5 - length;
                this.t = i6;
                value.getChars(0, length, this.s, i6);
                return;
            }
        }
        int i7 = this.u;
        if (i7 < 6) {
            char[] cArrB1 = this.w;
            if (cArrB1 == null) {
                cArrB1 = b0();
            }
            this.t = this.u;
            if (c2 <= 255) {
                char[] cArr2 = z;
                cArrB1[6] = cArr2[c2 >> 4];
                cArrB1[7] = cArr2[c2 & 15];
                this.q.write(cArrB1, 2, 6);
                return;
            }
            int i8 = (c2 >> '\b') & 255;
            int i9 = c2 & 255;
            char[] cArr3 = z;
            cArrB1[10] = cArr3[i8 >> 4];
            cArrB1[11] = cArr3[i8 & 15];
            cArrB1[12] = cArr3[i9 >> 4];
            cArrB1[13] = cArr3[i9 & 15];
            this.q.write(cArrB1, 8, 6);
            return;
        }
        char[] cArr4 = this.s;
        int i10 = i7 - 6;
        this.t = i10;
        cArr4[i10] = '\\';
        int i11 = i10 + 1;
        cArr4[i11] = 'u';
        if (c2 > 255) {
            int i12 = (c2 >> '\b') & 255;
            int i13 = i11 + 1;
            char[] cArr5 = z;
            cArr4[i13] = cArr5[i12 >> 4];
            i2 = i13 + 1;
            cArr4[i2] = cArr5[i12 & 15];
            c2 = (char) (c2 & 255);
        } else {
            int i14 = i11 + 1;
            cArr4[i14] = '0';
            i2 = i14 + 1;
            cArr4[i2] = '0';
        }
        int i15 = i2 + 1;
        char[] cArr6 = z;
        cArr4[i15] = cArr6[c2 >> 4];
        cArr4[i15 + 1] = cArr6[c2 & 15];
    }

    private void k0(String str) throws IOException {
        c0();
        int length = str.length();
        int i = 0;
        while (true) {
            int i2 = this.v;
            if (i + i2 > length) {
                i2 = length - i;
            }
            int i3 = i + i2;
            str.getChars(i, i3, this.s, 0);
            if (this.m != null) {
                A0(i2);
            } else {
                int i4 = this.l;
                if (i4 != 0) {
                    z0(i2, i4);
                } else {
                    v0(i2);
                }
            }
            if (i3 >= length) {
                return;
            } else {
                i = i3;
            }
        }
    }

    private final void l0() throws IOException {
        if (this.u + 4 >= this.v) {
            c0();
        }
        int i = this.u;
        char[] cArr = this.s;
        cArr[i] = 'n';
        int i2 = i + 1;
        cArr[i2] = 'u';
        int i3 = i2 + 1;
        cArr[i3] = 'l';
        int i4 = i3 + 1;
        cArr[i4] = 'l';
        this.u = i4 + 1;
    }

    private void n0(int i) throws IOException {
        if (this.u + 13 >= this.v) {
            c0();
        }
        char[] cArr = this.s;
        int i2 = this.u;
        int i3 = i2 + 1;
        this.u = i3;
        cArr[i2] = this.r;
        int iP = com.fasterxml.jackson.core.io.h.p(i, cArr, i3);
        this.u = iP;
        char[] cArr2 = this.s;
        this.u = iP + 1;
        cArr2[iP] = this.r;
    }

    private void p0(long j) throws IOException {
        if (this.u + 23 >= this.v) {
            c0();
        }
        char[] cArr = this.s;
        int i = this.u;
        int i2 = i + 1;
        this.u = i2;
        cArr[i] = this.r;
        int iR = com.fasterxml.jackson.core.io.h.r(j, cArr, i2);
        this.u = iR;
        char[] cArr2 = this.s;
        this.u = iR + 1;
        cArr2[iR] = this.r;
    }

    private void r0(String str) throws IOException {
        if (this.u >= this.v) {
            c0();
        }
        char[] cArr = this.s;
        int i = this.u;
        this.u = i + 1;
        cArr[i] = this.r;
        D(str);
        if (this.u >= this.v) {
            c0();
        }
        char[] cArr2 = this.s;
        int i2 = this.u;
        this.u = i2 + 1;
        cArr2[i2] = this.r;
    }

    private void v0(int i) throws IOException {
        char[] cArr;
        char c2;
        int[] iArr = this.k;
        int length = iArr.length;
        int i2 = 0;
        int iE0 = 0;
        while (i2 < i) {
            do {
                cArr = this.s;
                c2 = cArr[i2];
                if (c2 < length && iArr[c2] != 0) {
                    break;
                } else {
                    i2++;
                }
            } while (i2 < i);
            int i3 = i2 - iE0;
            if (i3 > 0) {
                this.q.write(cArr, iE0, i3);
                if (i2 >= i) {
                    return;
                }
            }
            i2++;
            iE0 = e0(this.s, i2, i, c2, iArr[c2]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d A[PHI: r4
      0x001d: PHI (r4v5 int) = (r4v2 int), (r4v6 int) binds: [B:9:0x0019, B:7:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    private void z0(int i, int i2) throws IOException {
        char[] cArr;
        char c2;
        int[] iArr = this.k;
        int iMin = Math.min(iArr.length, i2 + 1);
        int i3 = 0;
        int iE0 = 0;
        int i4 = 0;
        while (i3 < i) {
            do {
                cArr = this.s;
                c2 = cArr[i3];
                if (c2 < iMin) {
                    i4 = iArr[c2];
                    if (i4 != 0) {
                        break;
                    } else {
                        i3++;
                    }
                } else {
                    if (c2 > i2) {
                        i4 = -1;
                        break;
                    }
                    i3++;
                }
            } while (i3 < i);
            int i5 = i3 - iE0;
            if (i5 > 0) {
                this.q.write(cArr, iE0, i5);
                if (i3 >= i) {
                    return;
                }
            }
            i3++;
            iE0 = e0(this.s, i3, i, c2, i4);
        }
    }

    @Override // com.fasterxml.jackson.core.c
    public void D(String str) throws IOException {
        int length = str.length();
        int i = this.v - this.u;
        if (i == 0) {
            c0();
            i = this.v - this.u;
        }
        if (i < length) {
            I0(str);
        } else {
            str.getChars(0, length, this.s, this.u);
            this.u += length;
        }
    }

    @Override // com.fasterxml.jackson.core.c
    public void E(char[] cArr, int i, int i2) throws IOException {
        if (i2 >= 32) {
            c0();
            this.q.write(cArr, i, i2);
        } else {
            if (i2 > this.v - this.u) {
                c0();
            }
            System.arraycopy(cArr, i, this.s, this.u, i2);
            this.u += i2;
        }
    }

    @Override // com.fasterxml.jackson.core.c
    public void F() throws IOException {
        i0("start an array");
        this.i = this.i.j();
        com.fasterxml.jackson.core.i iVar = this.f4241f;
        if (iVar != null) {
            iVar.j(this);
            return;
        }
        if (this.u >= this.v) {
            c0();
        }
        char[] cArr = this.s;
        int i = this.u;
        this.u = i + 1;
        cArr[i] = '[';
    }

    @Override // com.fasterxml.jackson.core.c
    public void I() throws IOException {
        i0("start an object");
        this.i = this.i.k();
        com.fasterxml.jackson.core.i iVar = this.f4241f;
        if (iVar != null) {
            iVar.a(this);
            return;
        }
        if (this.u >= this.v) {
            c0();
        }
        char[] cArr = this.s;
        int i = this.u;
        this.u = i + 1;
        cArr[i] = '{';
    }

    @Override // com.fasterxml.jackson.core.c
    public void K(String str) throws IOException {
        i0("write a string");
        if (str == null) {
            l0();
            return;
        }
        if (this.u >= this.v) {
            c0();
        }
        char[] cArr = this.s;
        int i = this.u;
        this.u = i + 1;
        cArr[i] = this.r;
        C0(str);
        if (this.u >= this.v) {
            c0();
        }
        char[] cArr2 = this.s;
        int i2 = this.u;
        this.u = i2 + 1;
        cArr2[i2] = this.r;
    }

    protected void c0() throws IOException {
        int i = this.u;
        int i2 = this.t;
        int i3 = i - i2;
        if (i3 > 0) {
            this.t = 0;
            this.u = 0;
            this.q.write(this.s, i2, i3);
        }
    }

    @Override // com.fasterxml.jackson.core.l.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        if (this.s != null && R(com.fasterxml.jackson.core.c.a.AUTO_CLOSE_JSON_CONTENT)) {
            while (true) {
                com.fasterxml.jackson.core.f fVarQ = Q();
                if (!fVarQ.d()) {
                    if (!fVarQ.e()) {
                        break;
                    } else {
                        j();
                    }
                } else {
                    i();
                }
            }
        }
        c0();
        this.t = 0;
        this.u = 0;
        if (this.q != null) {
            if (this.j.l() || R(com.fasterxml.jackson.core.c.a.AUTO_CLOSE_TARGET)) {
                this.q.close();
            } else if (R(com.fasterxml.jackson.core.c.a.FLUSH_PASSED_TO_STREAM)) {
                this.q.flush();
            }
        }
        h0();
    }

    @Override // com.fasterxml.jackson.core.c, java.io.Flushable
    public void flush() throws IOException {
        c0();
        if (this.q == null || !R(com.fasterxml.jackson.core.c.a.FLUSH_PASSED_TO_STREAM)) {
            return;
        }
        this.q.flush();
    }

    @Override // com.fasterxml.jackson.core.c
    public void h(boolean z2) throws IOException {
        int i;
        i0("write a boolean value");
        if (this.u + 5 >= this.v) {
            c0();
        }
        int i2 = this.u;
        char[] cArr = this.s;
        if (z2) {
            cArr[i2] = 't';
            int i3 = i2 + 1;
            cArr[i3] = 'r';
            int i4 = i3 + 1;
            cArr[i4] = 'u';
            i = i4 + 1;
            cArr[i] = 'e';
        } else {
            cArr[i2] = 'f';
            int i5 = i2 + 1;
            cArr[i5] = 'a';
            int i6 = i5 + 1;
            cArr[i6] = 'l';
            int i7 = i6 + 1;
            cArr[i7] = 's';
            i = i7 + 1;
            cArr[i] = 'e';
        }
        this.u = i + 1;
    }

    protected void h0() {
        char[] cArr = this.s;
        if (cArr != null) {
            this.s = null;
            this.j.m(cArr);
        }
        char[] cArr2 = this.y;
        if (cArr2 != null) {
            this.y = null;
            this.j.n(cArr2);
        }
    }

    @Override // com.fasterxml.jackson.core.c
    public void i() throws IOException {
        if (!this.i.d()) {
            a("Current context not Array but " + this.i.g());
            throw null;
        }
        com.fasterxml.jackson.core.i iVar = this.f4241f;
        if (iVar != null) {
            iVar.f(this, this.i.c());
        } else {
            if (this.u >= this.v) {
                c0();
            }
            char[] cArr = this.s;
            int i = this.u;
            this.u = i + 1;
            cArr[i] = ']';
        }
        this.i = this.i.i();
    }

    protected final void i0(String str) throws IOException {
        char c2;
        int iO = this.i.o();
        if (this.f4241f != null) {
            T(str, iO);
            return;
        }
        if (iO == 1) {
            c2 = ',';
        } else {
            if (iO != 2) {
                if (iO != 3) {
                    if (iO != 5) {
                        return;
                    }
                    S(str);
                    throw null;
                }
                j jVar = this.n;
                if (jVar != null) {
                    D(jVar.getValue());
                    return;
                }
                return;
            }
            c2 = ':';
        }
        if (this.u >= this.v) {
            c0();
        }
        char[] cArr = this.s;
        int i = this.u;
        this.u = i + 1;
        cArr[i] = c2;
    }

    @Override // com.fasterxml.jackson.core.c
    public void j() throws IOException {
        if (!this.i.e()) {
            a("Current context not Object but " + this.i.g());
            throw null;
        }
        com.fasterxml.jackson.core.i iVar = this.f4241f;
        if (iVar != null) {
            iVar.i(this, this.i.c());
        } else {
            if (this.u >= this.v) {
                c0();
            }
            char[] cArr = this.s;
            int i = this.u;
            this.u = i + 1;
            cArr[i] = '}';
        }
        this.i = this.i.i();
    }

    protected final void j0(String str, boolean z2) throws IOException {
        if (this.f4241f != null) {
            m0(str, z2);
            return;
        }
        if (this.u + 1 >= this.v) {
            c0();
        }
        if (z2) {
            char[] cArr = this.s;
            int i = this.u;
            this.u = i + 1;
            cArr[i] = ',';
        }
        if (this.o) {
            C0(str);
            return;
        }
        char[] cArr2 = this.s;
        int i2 = this.u;
        this.u = i2 + 1;
        cArr2[i2] = this.r;
        C0(str);
        if (this.u >= this.v) {
            c0();
        }
        char[] cArr3 = this.s;
        int i3 = this.u;
        this.u = i3 + 1;
        cArr3[i3] = this.r;
    }

    @Override // com.fasterxml.jackson.core.c
    public void k(String str) throws IOException {
        int iN = this.i.n(str);
        if (iN != 4) {
            j0(str, iN == 1);
        } else {
            a("Can not write a field name, expecting a value");
            throw null;
        }
    }

    @Override // com.fasterxml.jackson.core.c
    public void m() throws IOException {
        i0("write a null");
        l0();
    }

    protected final void m0(String str, boolean z2) throws IOException {
        if (z2) {
            this.f4241f.e(this);
        } else {
            this.f4241f.g(this);
        }
        if (this.o) {
            C0(str);
            return;
        }
        if (this.u >= this.v) {
            c0();
        }
        char[] cArr = this.s;
        int i = this.u;
        this.u = i + 1;
        cArr[i] = this.r;
        C0(str);
        if (this.u >= this.v) {
            c0();
        }
        char[] cArr2 = this.s;
        int i2 = this.u;
        this.u = i2 + 1;
        cArr2[i2] = this.r;
    }

    @Override // com.fasterxml.jackson.core.c
    public void n(double d2) throws IOException {
        if (this.h || (R(com.fasterxml.jackson.core.c.a.QUOTE_NON_NUMERIC_NUMBERS) && (Double.isNaN(d2) || Double.isInfinite(d2)))) {
            K(String.valueOf(d2));
        } else {
            i0("write a number");
            D(String.valueOf(d2));
        }
    }

    @Override // com.fasterxml.jackson.core.c
    public void o(float f2) throws IOException {
        if (this.h || (R(com.fasterxml.jackson.core.c.a.QUOTE_NON_NUMERIC_NUMBERS) && (Float.isNaN(f2) || Float.isInfinite(f2)))) {
            K(String.valueOf(f2));
        } else {
            i0("write a number");
            D(String.valueOf(f2));
        }
    }

    @Override // com.fasterxml.jackson.core.c
    public void p(int i) throws IOException {
        i0("write a number");
        if (this.h) {
            n0(i);
            return;
        }
        if (this.u + 11 >= this.v) {
            c0();
        }
        this.u = com.fasterxml.jackson.core.io.h.p(i, this.s, this.u);
    }

    @Override // com.fasterxml.jackson.core.c
    public void s(long j) throws IOException {
        i0("write a number");
        if (this.h) {
            p0(j);
            return;
        }
        if (this.u + 21 >= this.v) {
            c0();
        }
        this.u = com.fasterxml.jackson.core.io.h.r(j, this.s, this.u);
    }

    @Override // com.fasterxml.jackson.core.c
    public void u(BigDecimal bigDecimal) throws IOException {
        i0("write a number");
        if (bigDecimal == null) {
            l0();
        } else if (this.h) {
            r0(M(bigDecimal));
        } else {
            D(M(bigDecimal));
        }
    }

    @Override // com.fasterxml.jackson.core.c
    public void v(BigInteger bigInteger) throws IOException {
        i0("write a number");
        if (bigInteger == null) {
            l0();
        } else if (this.h) {
            r0(bigInteger.toString());
        } else {
            D(bigInteger.toString());
        }
    }

    @Override // com.fasterxml.jackson.core.c
    public void x(char c2) throws IOException {
        if (this.u >= this.v) {
            c0();
        }
        char[] cArr = this.s;
        int i = this.u;
        this.u = i + 1;
        cArr[i] = c2;
    }

    @Override // com.fasterxml.jackson.core.c
    public void y(j jVar) throws IOException {
        D(jVar.getValue());
    }
}
