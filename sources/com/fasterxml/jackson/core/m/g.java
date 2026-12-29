package com.fasterxml.jackson.core.m;

import com.fasterxml.jackson.core.j;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: UTF8JsonGenerator.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends c {
    protected final OutputStream q;
    protected byte r;
    protected byte[] s;
    protected int t;
    protected final int u;
    protected final int v;
    protected char[] w;
    protected final int x;
    protected boolean y;
    private static final byte[] z = com.fasterxml.jackson.core.io.a.c();
    private static final byte[] A = {110, 117, 108, 108};
    private static final byte[] B = {116, 114, 117, 101};
    private static final byte[] C = {102, 97, 108, 115, 101};

    public g(com.fasterxml.jackson.core.io.c cVar, int i, com.fasterxml.jackson.core.h hVar, OutputStream outputStream) {
        super(cVar, i, hVar);
        this.r = (byte) 34;
        this.q = outputStream;
        this.y = true;
        byte[] bArrH = cVar.h();
        this.s = bArrH;
        int length = bArrH.length;
        this.u = length;
        this.v = length >> 3;
        char[] cArrD = cVar.d();
        this.w = cArrD;
        this.x = cArrD.length;
        if (R(com.fasterxml.jackson.core.c.a.ESCAPE_NON_ASCII)) {
            W(127);
        }
    }

    private final void A0(long j) throws IOException {
        if (this.t + 23 >= this.u) {
            b0();
        }
        byte[] bArr = this.s;
        int i = this.t;
        int i2 = i + 1;
        this.t = i2;
        bArr[i] = this.r;
        int iQ = com.fasterxml.jackson.core.io.h.q(j, bArr, i2);
        this.t = iQ;
        byte[] bArr2 = this.s;
        this.t = iQ + 1;
        bArr2[iQ] = this.r;
    }

    private final void C0(String str) throws IOException {
        if (this.t >= this.u) {
            b0();
        }
        byte[] bArr = this.s;
        int i = this.t;
        this.t = i + 1;
        bArr[i] = this.r;
        D(str);
        if (this.t >= this.u) {
            b0();
        }
        byte[] bArr2 = this.s;
        int i2 = this.t;
        this.t = i2 + 1;
        bArr2[i2] = this.r;
    }

    private void D0(char[] cArr, int i, int i2) throws IOException {
        while (i < i2) {
            do {
                char c2 = cArr[i];
                if (c2 > 127) {
                    int i3 = i + 1;
                    char c3 = cArr[i];
                    if (c3 < 2048) {
                        byte[] bArr = this.s;
                        int i4 = this.t;
                        int i5 = i4 + 1;
                        this.t = i5;
                        bArr[i4] = (byte) ((c3 >> 6) | 192);
                        this.t = i5 + 1;
                        bArr[i5] = (byte) ((c3 & '?') | 128);
                        i = i3;
                    } else {
                        i = g0(c3, cArr, i3, i2);
                    }
                } else {
                    byte[] bArr2 = this.s;
                    int i6 = this.t;
                    this.t = i6 + 1;
                    bArr2[i6] = (byte) c2;
                    i++;
                }
            } while (i < i2);
            return;
        }
    }

    private final void F0(char[] cArr, int i, int i2) throws IOException {
        int i3 = this.u;
        byte[] bArr = this.s;
        int i4 = i2 + i;
        while (i < i4) {
            do {
                char c2 = cArr[i];
                if (c2 >= 128) {
                    if (this.t + 3 >= this.u) {
                        b0();
                    }
                    int i5 = i + 1;
                    char c3 = cArr[i];
                    if (c3 < 2048) {
                        int i6 = this.t;
                        int i7 = i6 + 1;
                        this.t = i7;
                        bArr[i6] = (byte) ((c3 >> 6) | 192);
                        this.t = i7 + 1;
                        bArr[i7] = (byte) ((c3 & '?') | 128);
                        i = i5;
                    } else {
                        i = g0(c3, cArr, i5, i4);
                    }
                } else {
                    if (this.t >= i3) {
                        b0();
                    }
                    int i8 = this.t;
                    this.t = i8 + 1;
                    bArr[i8] = (byte) c2;
                    i++;
                }
            } while (i < i4);
            return;
        }
    }

    private final void G0(String str, int i, int i2) throws IOException {
        int i3 = i2 + i;
        int i4 = this.t;
        byte[] bArr = this.s;
        int[] iArr = this.k;
        while (i < i3) {
            char cCharAt = str.charAt(i);
            if (cCharAt > 127 || iArr[cCharAt] != 0) {
                break;
            }
            bArr[i4] = (byte) cCharAt;
            i++;
            i4++;
        }
        this.t = i4;
        if (i < i3) {
            if (this.m != null) {
                m0(str, i, i3);
            } else if (this.l == 0) {
                K0(str, i, i3);
            } else {
                M0(str, i, i3);
            }
        }
    }

    private final void I0(char[] cArr, int i, int i2) throws IOException {
        int i3 = i2 + i;
        int i4 = this.t;
        byte[] bArr = this.s;
        int[] iArr = this.k;
        while (i < i3) {
            char c2 = cArr[i];
            if (c2 > 127 || iArr[c2] != 0) {
                break;
            }
            bArr[i4] = (byte) c2;
            i++;
            i4++;
        }
        this.t = i4;
        if (i < i3) {
            if (this.m != null) {
                n0(cArr, i, i3);
            } else if (this.l == 0) {
                L0(cArr, i, i3);
            } else {
                N0(cArr, i, i3);
            }
        }
    }

    private final void K0(String str, int i, int i2) throws IOException {
        if (this.t + ((i2 - i) * 6) > this.u) {
            b0();
        }
        int iE0 = this.t;
        byte[] bArr = this.s;
        int[] iArr = this.k;
        while (i < i2) {
            i++;
            char cCharAt = str.charAt(i);
            if (cCharAt <= 127) {
                if (iArr[cCharAt] == 0) {
                    bArr[iE0] = (byte) cCharAt;
                    iE0++;
                } else {
                    int i3 = iArr[cCharAt];
                    if (i3 > 0) {
                        int i4 = iE0 + 1;
                        bArr[iE0] = 92;
                        iE0 = i4 + 1;
                        bArr[i4] = (byte) i3;
                    } else {
                        iE0 = p0(cCharAt, iE0);
                    }
                }
            } else if (cCharAt <= 2047) {
                int i5 = iE0 + 1;
                bArr[iE0] = (byte) ((cCharAt >> 6) | 192);
                iE0 = i5 + 1;
                bArr[i5] = (byte) ((cCharAt & '?') | 128);
            } else {
                iE0 = e0(cCharAt, iE0);
            }
        }
        this.t = iE0;
    }

    private final void L0(char[] cArr, int i, int i2) throws IOException {
        if (this.t + ((i2 - i) * 6) > this.u) {
            b0();
        }
        int iE0 = this.t;
        byte[] bArr = this.s;
        int[] iArr = this.k;
        while (i < i2) {
            i++;
            char c2 = cArr[i];
            if (c2 <= 127) {
                if (iArr[c2] == 0) {
                    bArr[iE0] = (byte) c2;
                    iE0++;
                } else {
                    int i3 = iArr[c2];
                    if (i3 > 0) {
                        int i4 = iE0 + 1;
                        bArr[iE0] = 92;
                        iE0 = i4 + 1;
                        bArr[i4] = (byte) i3;
                    } else {
                        iE0 = p0(c2, iE0);
                    }
                }
            } else if (c2 <= 2047) {
                int i5 = iE0 + 1;
                bArr[iE0] = (byte) ((c2 >> 6) | 192);
                iE0 = i5 + 1;
                bArr[i5] = (byte) ((c2 & '?') | 128);
            } else {
                iE0 = e0(c2, iE0);
            }
        }
        this.t = iE0;
    }

    private final void M0(String str, int i, int i2) throws IOException {
        if (this.t + ((i2 - i) * 6) > this.u) {
            b0();
        }
        int iE0 = this.t;
        byte[] bArr = this.s;
        int[] iArr = this.k;
        int i3 = this.l;
        while (i < i2) {
            i++;
            char cCharAt = str.charAt(i);
            if (cCharAt <= 127) {
                if (iArr[cCharAt] == 0) {
                    bArr[iE0] = (byte) cCharAt;
                    iE0++;
                } else {
                    int i4 = iArr[cCharAt];
                    if (i4 > 0) {
                        int i5 = iE0 + 1;
                        bArr[iE0] = 92;
                        iE0 = i5 + 1;
                        bArr[i5] = (byte) i4;
                    } else {
                        iE0 = p0(cCharAt, iE0);
                    }
                }
            } else if (cCharAt > i3) {
                iE0 = p0(cCharAt, iE0);
            } else if (cCharAt <= 2047) {
                int i6 = iE0 + 1;
                bArr[iE0] = (byte) ((cCharAt >> 6) | 192);
                iE0 = i6 + 1;
                bArr[i6] = (byte) ((cCharAt & '?') | 128);
            } else {
                iE0 = e0(cCharAt, iE0);
            }
        }
        this.t = iE0;
    }

    private final void N0(char[] cArr, int i, int i2) throws IOException {
        if (this.t + ((i2 - i) * 6) > this.u) {
            b0();
        }
        int iE0 = this.t;
        byte[] bArr = this.s;
        int[] iArr = this.k;
        int i3 = this.l;
        while (i < i2) {
            i++;
            char c2 = cArr[i];
            if (c2 <= 127) {
                if (iArr[c2] == 0) {
                    bArr[iE0] = (byte) c2;
                    iE0++;
                } else {
                    int i4 = iArr[c2];
                    if (i4 > 0) {
                        int i5 = iE0 + 1;
                        bArr[iE0] = 92;
                        iE0 = i5 + 1;
                        bArr[i5] = (byte) i4;
                    } else {
                        iE0 = p0(c2, iE0);
                    }
                }
            } else if (c2 > i3) {
                iE0 = p0(c2, iE0);
            } else if (c2 <= 2047) {
                int i6 = iE0 + 1;
                bArr[iE0] = (byte) ((c2 >> 6) | 192);
                iE0 = i6 + 1;
                bArr[i6] = (byte) ((c2 & '?') | 128);
            } else {
                iE0 = e0(c2, iE0);
            }
        }
        this.t = iE0;
    }

    private final void P0(String str, int i, int i2) throws IOException {
        do {
            int iMin = Math.min(this.v, i2);
            if (this.t + iMin > this.u) {
                b0();
            }
            G0(str, i, iMin);
            i += iMin;
            i2 -= iMin;
        } while (i2 > 0);
    }

    private final void R0(String str, boolean z2) throws IOException {
        if (z2) {
            if (this.t >= this.u) {
                b0();
            }
            byte[] bArr = this.s;
            int i = this.t;
            this.t = i + 1;
            bArr[i] = this.r;
        }
        int length = str.length();
        int i2 = 0;
        while (length > 0) {
            int iMin = Math.min(this.v, length);
            if (this.t + iMin > this.u) {
                b0();
            }
            G0(str, i2, iMin);
            i2 += iMin;
            length -= iMin;
        }
        if (z2) {
            if (this.t >= this.u) {
                b0();
            }
            byte[] bArr2 = this.s;
            int i3 = this.t;
            this.t = i3 + 1;
            bArr2[i3] = this.r;
        }
    }

    private final void S0(char[] cArr, int i, int i2) throws IOException {
        do {
            int iMin = Math.min(this.v, i2);
            if (this.t + iMin > this.u) {
                b0();
            }
            I0(cArr, i, iMin);
            i += iMin;
            i2 -= iMin;
        } while (i2 > 0);
    }

    private final int c0(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws IOException {
        int length = bArr2.length;
        if (i + length > i2) {
            this.t = i;
            b0();
            int i4 = this.t;
            if (length > bArr.length) {
                this.q.write(bArr2, 0, length);
                return i4;
            }
            System.arraycopy(bArr2, 0, bArr, i4, length);
            i = i4 + length;
        }
        if ((i3 * 6) + i <= i2) {
            return i;
        }
        b0();
        return this.t;
    }

    private final int e0(int i, int i2) throws IOException {
        byte[] bArr = this.s;
        if (i < 55296 || i > 57343) {
            int i3 = i2 + 1;
            bArr[i2] = (byte) ((i >> 12) | 224);
            int i4 = i3 + 1;
            bArr[i3] = (byte) (((i >> 6) & 63) | 128);
            int i5 = i4 + 1;
            bArr[i4] = (byte) ((i & 63) | 128);
            return i5;
        }
        int i6 = i2 + 1;
        bArr[i2] = 92;
        int i7 = i6 + 1;
        bArr[i6] = 117;
        int i8 = i7 + 1;
        byte[] bArr2 = z;
        bArr[i7] = bArr2[(i >> 12) & 15];
        int i9 = i8 + 1;
        bArr[i8] = bArr2[(i >> 8) & 15];
        int i10 = i9 + 1;
        bArr[i9] = bArr2[(i >> 4) & 15];
        int i11 = i10 + 1;
        bArr[i10] = bArr2[i & 15];
        return i11;
    }

    private final int g0(int i, char[] cArr, int i2, int i3) throws IOException {
        if (i >= 55296 && i <= 57343) {
            if (i2 >= i3 || cArr == null) {
                a(String.format("Split surrogate on writeRaw() input (last character): first character 0x%4x", Integer.valueOf(i)));
                throw null;
            }
            h0(i, cArr[i2]);
            return i2 + 1;
        }
        byte[] bArr = this.s;
        int i4 = this.t;
        int i5 = i4 + 1;
        this.t = i5;
        bArr[i4] = (byte) ((i >> 12) | 224);
        int i6 = i5 + 1;
        this.t = i6;
        bArr[i5] = (byte) (((i >> 6) & 63) | 128);
        this.t = i6 + 1;
        bArr[i6] = (byte) ((i & 63) | 128);
        return i2;
    }

    private final void k0(byte[] bArr) throws IOException {
        int length = bArr.length;
        if (this.t + length > this.u) {
            b0();
            if (length > 512) {
                this.q.write(bArr, 0, length);
                return;
            }
        }
        System.arraycopy(bArr, 0, this.s, this.t, length);
        this.t += length;
    }

    private final int l0(byte[] bArr, int i, j jVar, int i2) throws IOException {
        byte[] bArrA = jVar.a();
        int length = bArrA.length;
        if (length > 6) {
            return c0(bArr, i, this.u, bArrA, i2);
        }
        System.arraycopy(bArrA, 0, bArr, i, length);
        return i + length;
    }

    private final void m0(String str, int i, int i2) throws IOException {
        if (this.t + ((i2 - i) * 6) > this.u) {
            b0();
        }
        int iE0 = this.t;
        byte[] bArr = this.s;
        int[] iArr = this.k;
        int i3 = this.l;
        if (i3 <= 0) {
            i3 = 65535;
        }
        com.fasterxml.jackson.core.io.b bVar = this.m;
        while (i < i2) {
            i++;
            char cCharAt = str.charAt(i);
            if (cCharAt <= 127) {
                if (iArr[cCharAt] == 0) {
                    bArr[iE0] = (byte) cCharAt;
                    iE0++;
                } else {
                    int i4 = iArr[cCharAt];
                    if (i4 > 0) {
                        int i5 = iE0 + 1;
                        bArr[iE0] = 92;
                        iE0 = i5 + 1;
                        bArr[i5] = (byte) i4;
                    } else if (i4 == -2) {
                        j jVarB = bVar.b(cCharAt);
                        if (jVarB == null) {
                            a("Invalid custom escape definitions; custom escape not found for character code 0x" + Integer.toHexString(cCharAt) + ", although was supposed to have one");
                            throw null;
                        }
                        iE0 = l0(bArr, iE0, jVarB, i2 - i);
                    } else {
                        iE0 = p0(cCharAt, iE0);
                    }
                }
            } else if (cCharAt > i3) {
                iE0 = p0(cCharAt, iE0);
            } else {
                j jVarB2 = bVar.b(cCharAt);
                if (jVarB2 != null) {
                    iE0 = l0(bArr, iE0, jVarB2, i2 - i);
                } else if (cCharAt <= 2047) {
                    int i6 = iE0 + 1;
                    bArr[iE0] = (byte) ((cCharAt >> 6) | 192);
                    iE0 = i6 + 1;
                    bArr[i6] = (byte) ((cCharAt & '?') | 128);
                } else {
                    iE0 = e0(cCharAt, iE0);
                }
            }
        }
        this.t = iE0;
    }

    private final void n0(char[] cArr, int i, int i2) throws IOException {
        if (this.t + ((i2 - i) * 6) > this.u) {
            b0();
        }
        int iE0 = this.t;
        byte[] bArr = this.s;
        int[] iArr = this.k;
        int i3 = this.l;
        if (i3 <= 0) {
            i3 = 65535;
        }
        com.fasterxml.jackson.core.io.b bVar = this.m;
        while (i < i2) {
            i++;
            char c2 = cArr[i];
            if (c2 <= 127) {
                if (iArr[c2] == 0) {
                    bArr[iE0] = (byte) c2;
                    iE0++;
                } else {
                    int i4 = iArr[c2];
                    if (i4 > 0) {
                        int i5 = iE0 + 1;
                        bArr[iE0] = 92;
                        iE0 = i5 + 1;
                        bArr[i5] = (byte) i4;
                    } else if (i4 == -2) {
                        j jVarB = bVar.b(c2);
                        if (jVarB == null) {
                            a("Invalid custom escape definitions; custom escape not found for character code 0x" + Integer.toHexString(c2) + ", although was supposed to have one");
                            throw null;
                        }
                        iE0 = l0(bArr, iE0, jVarB, i2 - i);
                    } else {
                        iE0 = p0(c2, iE0);
                    }
                }
            } else if (c2 > i3) {
                iE0 = p0(c2, iE0);
            } else {
                j jVarB2 = bVar.b(c2);
                if (jVarB2 != null) {
                    iE0 = l0(bArr, iE0, jVarB2, i2 - i);
                } else if (c2 <= 2047) {
                    int i6 = iE0 + 1;
                    bArr[iE0] = (byte) ((c2 >> 6) | 192);
                    iE0 = i6 + 1;
                    bArr[i6] = (byte) ((c2 & '?') | 128);
                } else {
                    iE0 = e0(c2, iE0);
                }
            }
        }
        this.t = iE0;
    }

    private int p0(int i, int i2) throws IOException {
        int i3;
        byte[] bArr = this.s;
        int i4 = i2 + 1;
        bArr[i2] = 92;
        int i5 = i4 + 1;
        bArr[i4] = 117;
        if (i > 255) {
            int i6 = 255 & (i >> 8);
            int i7 = i5 + 1;
            byte[] bArr2 = z;
            bArr[i5] = bArr2[i6 >> 4];
            i3 = i7 + 1;
            bArr[i7] = bArr2[i6 & 15];
            i &= 255;
        } else {
            int i8 = i5 + 1;
            bArr[i5] = 48;
            i3 = i8 + 1;
            bArr[i8] = 48;
        }
        int i9 = i3 + 1;
        byte[] bArr3 = z;
        bArr[i3] = bArr3[i >> 4];
        int i10 = i9 + 1;
        bArr[i9] = bArr3[i & 15];
        return i10;
    }

    private final void r0() throws IOException {
        if (this.t + 4 >= this.u) {
            b0();
        }
        System.arraycopy(A, 0, this.s, this.t, 4);
        this.t += 4;
    }

    private final void z0(int i) throws IOException {
        if (this.t + 13 >= this.u) {
            b0();
        }
        byte[] bArr = this.s;
        int i2 = this.t;
        int i3 = i2 + 1;
        this.t = i3;
        bArr[i2] = this.r;
        int iO = com.fasterxml.jackson.core.io.h.o(i, bArr, i3);
        this.t = iO;
        byte[] bArr2 = this.s;
        this.t = iO + 1;
        bArr2[iO] = this.r;
    }

    @Override // com.fasterxml.jackson.core.c
    public void D(String str) throws IOException {
        int length = str.length();
        char[] cArr = this.w;
        if (length > cArr.length) {
            T0(str, 0, length);
        } else {
            str.getChars(0, length, cArr, 0);
            E(cArr, 0, length);
        }
    }

    @Override // com.fasterxml.jackson.core.c
    public final void E(char[] cArr, int i, int i2) throws IOException {
        int i3 = i2 + i2 + i2;
        int i4 = this.t + i3;
        int i5 = this.u;
        if (i4 > i5) {
            if (i5 < i3) {
                F0(cArr, i, i2);
                return;
            }
            b0();
        }
        int i6 = i2 + i;
        while (i < i6) {
            do {
                char c2 = cArr[i];
                if (c2 > 127) {
                    int i7 = i + 1;
                    char c3 = cArr[i];
                    if (c3 < 2048) {
                        byte[] bArr = this.s;
                        int i8 = this.t;
                        int i9 = i8 + 1;
                        this.t = i9;
                        bArr[i8] = (byte) ((c3 >> 6) | 192);
                        this.t = i9 + 1;
                        bArr[i9] = (byte) ((c3 & '?') | 128);
                        i = i7;
                    } else {
                        i = g0(c3, cArr, i7, i6);
                    }
                } else {
                    byte[] bArr2 = this.s;
                    int i10 = this.t;
                    this.t = i10 + 1;
                    bArr2[i10] = (byte) c2;
                    i++;
                }
            } while (i < i6);
            return;
        }
    }

    @Override // com.fasterxml.jackson.core.c
    public final void F() throws IOException {
        j0("start an array");
        this.i = this.i.j();
        com.fasterxml.jackson.core.i iVar = this.f4241f;
        if (iVar != null) {
            iVar.j(this);
            return;
        }
        if (this.t >= this.u) {
            b0();
        }
        byte[] bArr = this.s;
        int i = this.t;
        this.t = i + 1;
        bArr[i] = 91;
    }

    @Override // com.fasterxml.jackson.core.c
    public final void I() throws IOException {
        j0("start an object");
        this.i = this.i.k();
        com.fasterxml.jackson.core.i iVar = this.f4241f;
        if (iVar != null) {
            iVar.a(this);
            return;
        }
        if (this.t >= this.u) {
            b0();
        }
        byte[] bArr = this.s;
        int i = this.t;
        this.t = i + 1;
        bArr[i] = 123;
    }

    @Override // com.fasterxml.jackson.core.c
    public void K(String str) throws IOException {
        j0("write a string");
        if (str == null) {
            r0();
            return;
        }
        int length = str.length();
        if (length > this.v) {
            R0(str, true);
            return;
        }
        if (this.t + length >= this.u) {
            b0();
        }
        byte[] bArr = this.s;
        int i = this.t;
        this.t = i + 1;
        bArr[i] = this.r;
        G0(str, 0, length);
        if (this.t >= this.u) {
            b0();
        }
        byte[] bArr2 = this.s;
        int i2 = this.t;
        this.t = i2 + 1;
        bArr2[i2] = this.r;
    }

    public void T0(String str, int i, int i2) throws IOException {
        char c2;
        char[] cArr = this.w;
        int length = cArr.length;
        if (i2 <= length) {
            str.getChars(i, i + i2, cArr, 0);
            E(cArr, 0, i2);
            return;
        }
        int i3 = this.u;
        int iMin = Math.min(length, (i3 >> 2) + (i3 >> 4));
        int i4 = iMin * 3;
        while (i2 > 0) {
            int iMin2 = Math.min(iMin, i2);
            str.getChars(i, i + iMin2, cArr, 0);
            if (this.t + i4 > this.u) {
                b0();
            }
            if (iMin2 > 1 && (c2 = cArr[iMin2 - 1]) >= 55296 && c2 <= 56319) {
                iMin2--;
            }
            D0(cArr, 0, iMin2);
            i += iMin2;
            i2 -= iMin2;
        }
    }

    protected final void b0() throws IOException {
        int i = this.t;
        if (i > 0) {
            this.t = 0;
            this.q.write(this.s, 0, i);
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
        b0();
        this.t = 0;
        if (this.q != null) {
            if (this.j.l() || R(com.fasterxml.jackson.core.c.a.AUTO_CLOSE_TARGET)) {
                this.q.close();
            } else if (R(com.fasterxml.jackson.core.c.a.FLUSH_PASSED_TO_STREAM)) {
                this.q.flush();
            }
        }
        i0();
    }

    @Override // com.fasterxml.jackson.core.c, java.io.Flushable
    public void flush() throws IOException {
        b0();
        if (this.q == null || !R(com.fasterxml.jackson.core.c.a.FLUSH_PASSED_TO_STREAM)) {
            return;
        }
        this.q.flush();
    }

    @Override // com.fasterxml.jackson.core.c
    public void h(boolean z2) throws IOException {
        j0("write a boolean value");
        if (this.t + 5 >= this.u) {
            b0();
        }
        byte[] bArr = z2 ? B : C;
        int length = bArr.length;
        System.arraycopy(bArr, 0, this.s, this.t, length);
        this.t += length;
    }

    protected final void h0(int i, int i2) throws IOException {
        int iP = P(i, i2);
        if (this.t + 4 > this.u) {
            b0();
        }
        byte[] bArr = this.s;
        int i3 = this.t;
        int i4 = i3 + 1;
        this.t = i4;
        bArr[i3] = (byte) ((iP >> 18) | 240);
        int i5 = i4 + 1;
        this.t = i5;
        bArr[i4] = (byte) (((iP >> 12) & 63) | 128);
        int i6 = i5 + 1;
        this.t = i6;
        bArr[i5] = (byte) (((iP >> 6) & 63) | 128);
        this.t = i6 + 1;
        bArr[i6] = (byte) ((iP & 63) | 128);
    }

    @Override // com.fasterxml.jackson.core.c
    public final void i() throws IOException {
        if (!this.i.d()) {
            a("Current context not Array but " + this.i.g());
            throw null;
        }
        com.fasterxml.jackson.core.i iVar = this.f4241f;
        if (iVar != null) {
            iVar.f(this, this.i.c());
        } else {
            if (this.t >= this.u) {
                b0();
            }
            byte[] bArr = this.s;
            int i = this.t;
            this.t = i + 1;
            bArr[i] = 93;
        }
        this.i = this.i.i();
    }

    protected void i0() {
        byte[] bArr = this.s;
        if (bArr != null && this.y) {
            this.s = null;
            this.j.q(bArr);
        }
        char[] cArr = this.w;
        if (cArr != null) {
            this.w = null;
            this.j.m(cArr);
        }
    }

    @Override // com.fasterxml.jackson.core.c
    public final void j() throws IOException {
        if (!this.i.e()) {
            a("Current context not Object but " + this.i.g());
            throw null;
        }
        com.fasterxml.jackson.core.i iVar = this.f4241f;
        if (iVar != null) {
            iVar.i(this, this.i.c());
        } else {
            if (this.t >= this.u) {
                b0();
            }
            byte[] bArr = this.s;
            int i = this.t;
            this.t = i + 1;
            bArr[i] = 125;
        }
        this.i = this.i.i();
    }

    protected final void j0(String str) throws IOException {
        byte b2;
        int iO = this.i.o();
        if (this.f4241f != null) {
            T(str, iO);
            return;
        }
        if (iO == 1) {
            b2 = 44;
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
                    byte[] bArrA = jVar.a();
                    if (bArrA.length > 0) {
                        k0(bArrA);
                        return;
                    }
                    return;
                }
                return;
            }
            b2 = 58;
        }
        if (this.t >= this.u) {
            b0();
        }
        byte[] bArr = this.s;
        int i = this.t;
        this.t = i + 1;
        bArr[i] = b2;
    }

    @Override // com.fasterxml.jackson.core.c
    public void k(String str) throws IOException {
        if (this.f4241f != null) {
            v0(str);
            return;
        }
        int iN = this.i.n(str);
        if (iN == 4) {
            a("Can not write a field name, expecting a value");
            throw null;
        }
        if (iN == 1) {
            if (this.t >= this.u) {
                b0();
            }
            byte[] bArr = this.s;
            int i = this.t;
            this.t = i + 1;
            bArr[i] = 44;
        }
        if (this.o) {
            R0(str, false);
            return;
        }
        int length = str.length();
        if (length > this.x) {
            R0(str, true);
            return;
        }
        if (this.t >= this.u) {
            b0();
        }
        byte[] bArr2 = this.s;
        int i2 = this.t;
        int i3 = i2 + 1;
        this.t = i3;
        bArr2[i2] = this.r;
        if (length <= this.v) {
            if (i3 + length > this.u) {
                b0();
            }
            G0(str, 0, length);
        } else {
            P0(str, 0, length);
        }
        if (this.t >= this.u) {
            b0();
        }
        byte[] bArr3 = this.s;
        int i4 = this.t;
        this.t = i4 + 1;
        bArr3[i4] = this.r;
    }

    @Override // com.fasterxml.jackson.core.c
    public void m() throws IOException {
        j0("write a null");
        r0();
    }

    @Override // com.fasterxml.jackson.core.c
    public void n(double d2) throws IOException {
        if (this.h || ((Double.isNaN(d2) || Double.isInfinite(d2)) && com.fasterxml.jackson.core.c.a.QUOTE_NON_NUMERIC_NUMBERS.h(this.g))) {
            K(String.valueOf(d2));
        } else {
            j0("write a number");
            D(String.valueOf(d2));
        }
    }

    @Override // com.fasterxml.jackson.core.c
    public void o(float f2) throws IOException {
        if (this.h || ((Float.isNaN(f2) || Float.isInfinite(f2)) && com.fasterxml.jackson.core.c.a.QUOTE_NON_NUMERIC_NUMBERS.h(this.g))) {
            K(String.valueOf(f2));
        } else {
            j0("write a number");
            D(String.valueOf(f2));
        }
    }

    @Override // com.fasterxml.jackson.core.c
    public void p(int i) throws IOException {
        j0("write a number");
        if (this.t + 11 >= this.u) {
            b0();
        }
        if (this.h) {
            z0(i);
        } else {
            this.t = com.fasterxml.jackson.core.io.h.o(i, this.s, this.t);
        }
    }

    @Override // com.fasterxml.jackson.core.c
    public void s(long j) throws IOException {
        j0("write a number");
        if (this.h) {
            A0(j);
            return;
        }
        if (this.t + 21 >= this.u) {
            b0();
        }
        this.t = com.fasterxml.jackson.core.io.h.q(j, this.s, this.t);
    }

    @Override // com.fasterxml.jackson.core.c
    public void u(BigDecimal bigDecimal) throws IOException {
        j0("write a number");
        if (bigDecimal == null) {
            r0();
        } else if (this.h) {
            C0(M(bigDecimal));
        } else {
            D(M(bigDecimal));
        }
    }

    @Override // com.fasterxml.jackson.core.c
    public void v(BigInteger bigInteger) throws IOException {
        j0("write a number");
        if (bigInteger == null) {
            r0();
        } else if (this.h) {
            C0(bigInteger.toString());
        } else {
            D(bigInteger.toString());
        }
    }

    protected final void v0(String str) throws IOException {
        int iN = this.i.n(str);
        if (iN == 4) {
            a("Can not write a field name, expecting a value");
            throw null;
        }
        if (iN == 1) {
            this.f4241f.e(this);
        } else {
            this.f4241f.g(this);
        }
        if (this.o) {
            R0(str, false);
            return;
        }
        int length = str.length();
        if (length > this.x) {
            R0(str, true);
            return;
        }
        if (this.t >= this.u) {
            b0();
        }
        byte[] bArr = this.s;
        int i = this.t;
        this.t = i + 1;
        bArr[i] = this.r;
        str.getChars(0, length, this.w, 0);
        if (length <= this.v) {
            if (this.t + length > this.u) {
                b0();
            }
            I0(this.w, 0, length);
        } else {
            S0(this.w, 0, length);
        }
        if (this.t >= this.u) {
            b0();
        }
        byte[] bArr2 = this.s;
        int i2 = this.t;
        this.t = i2 + 1;
        bArr2[i2] = this.r;
    }

    @Override // com.fasterxml.jackson.core.c
    public void x(char c2) throws IOException {
        if (this.t + 3 >= this.u) {
            b0();
        }
        byte[] bArr = this.s;
        if (c2 <= 127) {
            int i = this.t;
            this.t = i + 1;
            bArr[i] = (byte) c2;
        } else {
            if (c2 >= 2048) {
                g0(c2, null, 0, 0);
                return;
            }
            int i2 = this.t;
            int i3 = i2 + 1;
            this.t = i3;
            bArr[i2] = (byte) ((c2 >> 6) | 192);
            this.t = i3 + 1;
            bArr[i3] = (byte) ((c2 & '?') | 128);
        }
    }

    @Override // com.fasterxml.jackson.core.c
    public void y(j jVar) throws IOException {
        byte[] bArrA = jVar.a();
        if (bArrA.length > 0) {
            k0(bArrA);
        }
    }
}
