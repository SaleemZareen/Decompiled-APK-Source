package com.fasterxml.jackson.core.m;

import com.fasterxml.jackson.core.JsonParseException;
import java.io.IOException;
import java.io.InputStream;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: UTF8StreamJsonParser.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends com.fasterxml.jackson.core.l.b {
    private static final int[] U = com.fasterxml.jackson.core.io.a.i();
    protected static final int[] V = com.fasterxml.jackson.core.io.a.g();
    protected static final int W = com.fasterxml.jackson.core.e.a.ALLOW_TRAILING_COMMA.i();
    protected final com.fasterxml.jackson.core.n.a M;
    protected int[] N;
    protected boolean O;
    private int P;
    protected int Q;
    protected InputStream R;
    protected byte[] S;
    protected boolean T;

    public h(com.fasterxml.jackson.core.io.c cVar, int i, InputStream inputStream, com.fasterxml.jackson.core.h hVar, com.fasterxml.jackson.core.n.a aVar, byte[] bArr, int i2, int i3, boolean z) {
        super(cVar, i);
        this.N = new int[16];
        this.R = inputStream;
        this.M = aVar;
        this.S = bArr;
        this.t = i2;
        this.u = i3;
        this.x = i2;
        this.v = -i2;
        this.T = z;
    }

    private final com.fasterxml.jackson.core.g A1() {
        com.fasterxml.jackson.core.g gVar = this.B;
        this.B = null;
        if (gVar == com.fasterxml.jackson.core.g.START_ARRAY) {
            this.A = this.A.j(this.y, this.z);
        } else if (gVar == com.fasterxml.jackson.core.g.START_OBJECT) {
            this.A = this.A.k(this.y, this.z);
        }
        this.h = gVar;
        return gVar;
    }

    private final com.fasterxml.jackson.core.g B1(int i) throws IOException {
        if (i == 34) {
            this.O = true;
            com.fasterxml.jackson.core.g gVar = com.fasterxml.jackson.core.g.VALUE_STRING;
            this.h = gVar;
            return gVar;
        }
        if (i == 45) {
            com.fasterxml.jackson.core.g gVarK1 = K1();
            this.h = gVarK1;
            return gVarK1;
        }
        if (i == 91) {
            this.A = this.A.j(this.y, this.z);
            com.fasterxml.jackson.core.g gVar2 = com.fasterxml.jackson.core.g.START_ARRAY;
            this.h = gVar2;
            return gVar2;
        }
        if (i == 102) {
            s1();
            com.fasterxml.jackson.core.g gVar3 = com.fasterxml.jackson.core.g.VALUE_FALSE;
            this.h = gVar3;
            return gVar3;
        }
        if (i == 110) {
            u1();
            com.fasterxml.jackson.core.g gVar4 = com.fasterxml.jackson.core.g.VALUE_NULL;
            this.h = gVar4;
            return gVar4;
        }
        if (i == 116) {
            y1();
            com.fasterxml.jackson.core.g gVar5 = com.fasterxml.jackson.core.g.VALUE_TRUE;
            this.h = gVar5;
            return gVar5;
        }
        if (i == 123) {
            this.A = this.A.k(this.y, this.z);
            com.fasterxml.jackson.core.g gVar6 = com.fasterxml.jackson.core.g.START_OBJECT;
            this.h = gVar6;
            return gVar6;
        }
        switch (i) {
            case R.styleable.AppCompatTheme_colorAccent /* 48 */:
            case R.styleable.AppCompatTheme_colorBackgroundFloating /* 49 */:
            case R.styleable.AppCompatTheme_colorButtonNormal /* 50 */:
            case R.styleable.AppCompatTheme_colorControlActivated /* 51 */:
            case R.styleable.AppCompatTheme_colorControlHighlight /* 52 */:
            case R.styleable.AppCompatTheme_colorControlNormal /* 53 */:
            case R.styleable.AppCompatTheme_colorError /* 54 */:
            case R.styleable.AppCompatTheme_colorPrimary /* 55 */:
            case R.styleable.AppCompatTheme_colorPrimaryDark /* 56 */:
            case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 57 */:
                com.fasterxml.jackson.core.g gVarN1 = N1(i);
                this.h = gVarN1;
                return gVarN1;
            default:
                com.fasterxml.jackson.core.g gVarO1 = o1(i);
                this.h = gVarO1;
                return gVarO1;
        }
    }

    private final String C2(int i, int i2, int i3) throws IOException {
        return y2(this.N, 0, i, i2, i3);
    }

    private final String D2(int i, int i2, int i3, int i4) throws IOException {
        int[] iArr = this.N;
        iArr[0] = i;
        return y2(iArr, 1, i2, i3, i4);
    }

    private final String E2(int i, int i2, int i3, int i4, int i5) throws IOException {
        int[] iArr = this.N;
        iArr[0] = i;
        iArr[1] = i2;
        return y2(iArr, 2, i3, i4, i5);
    }

    private static final int F1(int i, int i2) {
        return i2 == 4 ? i : i | ((-1) << (i2 << 3));
    }

    private final com.fasterxml.jackson.core.g H1(char[] cArr, int i, int i2, boolean z, int i3) throws IOException {
        int i4;
        boolean z2;
        int i5 = 0;
        if (i2 == 46) {
            if (i >= cArr.length) {
                cArr = this.C.n();
                i = 0;
            }
            cArr[i] = (char) i2;
            i++;
            i4 = 0;
            while (true) {
                if (this.t >= this.u && !q1()) {
                    z2 = true;
                    break;
                }
                byte[] bArr = this.S;
                int i6 = this.t;
                this.t = i6 + 1;
                i2 = bArr[i6] & 255;
                if (i2 < 48 || i2 > 57) {
                    z2 = false;
                    break;
                }
                i4++;
                if (i >= cArr.length) {
                    cArr = this.C.n();
                    i = 0;
                }
                cArr[i] = (char) i2;
                i++;
            }
            if (i4 == 0) {
                e0(i2, "Decimal point not followed by a digit");
                throw null;
            }
        } else {
            i4 = 0;
            z2 = false;
        }
        if (i2 == 101 || i2 == 69) {
            if (i >= cArr.length) {
                cArr = this.C.n();
                i = 0;
            }
            int i7 = i + 1;
            cArr[i] = (char) i2;
            if (this.t >= this.u) {
                r1();
            }
            byte[] bArr2 = this.S;
            int i8 = this.t;
            this.t = i8 + 1;
            int i9 = bArr2[i8] & 255;
            if (i9 == 45 || i9 == 43) {
                if (i7 >= cArr.length) {
                    cArr = this.C.n();
                    i7 = 0;
                }
                int i10 = i7 + 1;
                cArr[i7] = (char) i9;
                if (this.t >= this.u) {
                    r1();
                }
                byte[] bArr3 = this.S;
                int i11 = this.t;
                this.t = i11 + 1;
                i9 = bArr3[i11] & 255;
                i7 = i10;
            }
            i2 = i9;
            int i12 = 0;
            while (true) {
                if (i2 >= 48 && i2 <= 57) {
                    i12++;
                    if (i7 >= cArr.length) {
                        cArr = this.C.n();
                        i7 = 0;
                    }
                    int i13 = i7 + 1;
                    cArr[i7] = (char) i2;
                    if (this.t >= this.u && !q1()) {
                        i5 = i12;
                        i = i13;
                        z2 = true;
                        break;
                    }
                    byte[] bArr4 = this.S;
                    int i14 = this.t;
                    this.t = i14 + 1;
                    i2 = bArr4[i14] & 255;
                    i7 = i13;
                } else {
                    i5 = i12;
                    i = i7;
                    break;
                }
            }
            if (i5 == 0) {
                e0(i2, "Exponent indicator not followed by a digit");
                throw null;
            }
        }
        if (!z2) {
            this.t--;
            if (this.A.f()) {
                r2(i2);
            }
        }
        this.C.z(i);
        return K0(z, i3, i4, i5);
    }

    private final void M0(String str, int i, int i2) throws IOException {
        if (Character.isJavaIdentifierPart((char) S0(i2))) {
            X1(str.substring(0, i));
            throw null;
        }
    }

    private final com.fasterxml.jackson.core.g M1(char[] cArr, int i, boolean z, int i2) throws IOException {
        char[] cArrN = cArr;
        int i3 = i;
        int i4 = i2;
        while (true) {
            if (this.t >= this.u && !q1()) {
                this.C.z(i3);
                return L0(z, i4);
            }
            byte[] bArr = this.S;
            int i5 = this.t;
            int i6 = i5 + 1;
            this.t = i6;
            int i7 = bArr[i5] & 255;
            if (i7 > 57 || i7 < 48) {
                if (i7 == 46 || i7 == 101 || i7 == 69) {
                    return H1(cArrN, i3, i7, z, i4);
                }
                this.t = i6 - 1;
                this.C.z(i3);
                if (this.A.f()) {
                    byte[] bArr2 = this.S;
                    int i8 = this.t;
                    this.t = i8 + 1;
                    r2(bArr2[i8] & 255);
                }
                return L0(z, i4);
            }
            if (i3 >= cArrN.length) {
                i3 = 0;
                cArrN = this.C.n();
            }
            cArrN[i3] = (char) i7;
            i4++;
            i3++;
        }
    }

    private final void N0() throws JsonParseException {
        o2();
        if (this.A.d()) {
            this.A = this.A.i();
        } else {
            p0(93, '}');
            throw null;
        }
    }

    private final void P0() throws JsonParseException {
        o2();
        if (this.A.e()) {
            this.A = this.A.i();
        } else {
            p0(125, ']');
            throw null;
        }
    }

    private final com.fasterxml.jackson.core.g R0(int i) throws JsonParseException {
        if (i == 125) {
            P0();
            com.fasterxml.jackson.core.g gVar = com.fasterxml.jackson.core.g.END_OBJECT;
            this.h = gVar;
            return gVar;
        }
        N0();
        com.fasterxml.jackson.core.g gVar2 = com.fasterxml.jackson.core.g.END_ARRAY;
        this.h = gVar2;
        return gVar2;
    }

    private final int U0(int i) throws IOException {
        if (this.t >= this.u) {
            r1();
        }
        byte[] bArr = this.S;
        int i2 = this.t;
        int i3 = i2 + 1;
        this.t = i3;
        byte b2 = bArr[i2];
        if ((b2 & 192) == 128) {
            return ((i & 31) << 6) | (b2 & 63);
        }
        W1(b2 & 255, i3);
        throw null;
    }

    private final int W0(int i) throws IOException {
        if (this.t >= this.u) {
            r1();
        }
        int i2 = i & 15;
        byte[] bArr = this.S;
        int i3 = this.t;
        int i4 = i3 + 1;
        this.t = i4;
        byte b2 = bArr[i3];
        if ((b2 & 192) != 128) {
            W1(b2 & 255, i4);
            throw null;
        }
        int i5 = (i2 << 6) | (b2 & 63);
        if (i4 >= this.u) {
            r1();
        }
        byte[] bArr2 = this.S;
        int i6 = this.t;
        int i7 = i6 + 1;
        this.t = i7;
        byte b3 = bArr2[i6];
        if ((b3 & 192) == 128) {
            return (i5 << 6) | (b3 & 63);
        }
        W1(b3 & 255, i7);
        throw null;
    }

    private final void Z1() throws IOException {
        int[] iArrF = com.fasterxml.jackson.core.io.a.f();
        while (true) {
            if (this.t >= this.u && !q1()) {
                break;
            }
            byte[] bArr = this.S;
            int i = this.t;
            int i2 = i + 1;
            this.t = i2;
            int i3 = bArr[i] & 255;
            int i4 = iArrF[i3];
            if (i4 != 0) {
                if (i4 == 2) {
                    g2();
                } else if (i4 == 3) {
                    h2();
                } else if (i4 == 4) {
                    i2(i3);
                } else if (i4 == 10) {
                    this.w++;
                    this.x = i2;
                } else if (i4 == 13) {
                    a2();
                } else {
                    if (i4 != 42) {
                        R1(i3);
                        throw null;
                    }
                    if (i2 >= this.u && !q1()) {
                        break;
                    }
                    byte[] bArr2 = this.S;
                    int i5 = this.t;
                    if (bArr2[i5] == 47) {
                        this.t = i5 + 1;
                        return;
                    }
                }
            }
        }
        N(" in a comment", null);
        throw null;
    }

    private final int b2() throws IOException {
        int i = this.t;
        if (i + 4 >= this.u) {
            return c2(false);
        }
        byte[] bArr = this.S;
        byte b2 = bArr[i];
        if (b2 == 58) {
            int i2 = i + 1;
            this.t = i2;
            byte b3 = bArr[i2];
            if (b3 > 32) {
                if (b3 == 47 || b3 == 35) {
                    return c2(true);
                }
                this.t = i2 + 1;
                return b3;
            }
            if (b3 == 32 || b3 == 9) {
                int i3 = i2 + 1;
                this.t = i3;
                byte b4 = bArr[i3];
                if (b4 > 32) {
                    if (b4 == 47 || b4 == 35) {
                        return c2(true);
                    }
                    this.t = i3 + 1;
                    return b4;
                }
            }
            return c2(true);
        }
        if (b2 == 32 || b2 == 9) {
            int i4 = i + 1;
            this.t = i4;
            b2 = bArr[i4];
        }
        if (b2 != 58) {
            return c2(false);
        }
        int i5 = this.t + 1;
        this.t = i5;
        byte b5 = bArr[i5];
        if (b5 > 32) {
            if (b5 == 47 || b5 == 35) {
                return c2(true);
            }
            this.t = i5 + 1;
            return b5;
        }
        if (b5 == 32 || b5 == 9) {
            int i6 = i5 + 1;
            this.t = i6;
            byte b6 = bArr[i6];
            if (b6 > 32) {
                if (b6 == 47 || b6 == 35) {
                    return c2(true);
                }
                this.t = i6 + 1;
                return b6;
            }
        }
        return c2(true);
    }

    private final int c1(int i) throws IOException {
        int i2 = i & 15;
        byte[] bArr = this.S;
        int i3 = this.t;
        int i4 = i3 + 1;
        this.t = i4;
        byte b2 = bArr[i3];
        if ((b2 & 192) != 128) {
            W1(b2 & 255, i4);
            throw null;
        }
        int i5 = (i2 << 6) | (b2 & 63);
        int i6 = i4 + 1;
        this.t = i6;
        byte b3 = bArr[i4];
        if ((b3 & 192) == 128) {
            return (i5 << 6) | (b3 & 63);
        }
        W1(b3 & 255, i6);
        throw null;
    }

    private final int c2(boolean z) throws IOException {
        while (true) {
            if (this.t >= this.u && !q1()) {
                N(" within/between " + this.A.g() + " entries", null);
                throw null;
            }
            byte[] bArr = this.S;
            int i = this.t;
            int i2 = i + 1;
            this.t = i2;
            int i3 = bArr[i] & 255;
            if (i3 > 32) {
                if (i3 == 47) {
                    d2();
                } else if (i3 != 35 || !n2()) {
                    if (z) {
                        return i3;
                    }
                    if (i3 != 58) {
                        R(i3, "was expecting a colon to separate field name and value");
                        throw null;
                    }
                    z = true;
                }
            } else if (i3 == 32) {
                continue;
            } else if (i3 == 10) {
                this.w++;
                this.x = i2;
            } else if (i3 == 13) {
                a2();
            } else if (i3 != 9) {
                T(i3);
                throw null;
            }
        }
    }

    private final int d1(int i) throws IOException {
        if (this.t >= this.u) {
            r1();
        }
        byte[] bArr = this.S;
        int i2 = this.t;
        int i3 = i2 + 1;
        this.t = i3;
        byte b2 = bArr[i2];
        if ((b2 & 192) != 128) {
            W1(b2 & 255, i3);
            throw null;
        }
        int i4 = ((i & 7) << 6) | (b2 & 63);
        if (i3 >= this.u) {
            r1();
        }
        byte[] bArr2 = this.S;
        int i5 = this.t;
        int i6 = i5 + 1;
        this.t = i6;
        byte b3 = bArr2[i5];
        if ((b3 & 192) != 128) {
            W1(b3 & 255, i6);
            throw null;
        }
        int i7 = (i4 << 6) | (b3 & 63);
        if (i6 >= this.u) {
            r1();
        }
        byte[] bArr3 = this.S;
        int i8 = this.t;
        int i9 = i8 + 1;
        this.t = i9;
        byte b4 = bArr3[i8];
        if ((b4 & 192) == 128) {
            return ((i7 << 6) | (b4 & 63)) - 65536;
        }
        W1(b4 & 255, i9);
        throw null;
    }

    private final void d2() throws IOException {
        if (!s(com.fasterxml.jackson.core.e.a.ALLOW_COMMENTS)) {
            R(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
            throw null;
        }
        if (this.t >= this.u && !q1()) {
            N(" in a comment", null);
            throw null;
        }
        byte[] bArr = this.S;
        int i = this.t;
        this.t = i + 1;
        int i2 = bArr[i] & 255;
        if (i2 == 47) {
            e2();
        } else if (i2 == 42) {
            Z1();
        } else {
            R(i2, "was expecting either '*' or '/' for a comment");
            throw null;
        }
    }

    private final void e2() throws IOException {
        int[] iArrF = com.fasterxml.jackson.core.io.a.f();
        while (true) {
            if (this.t >= this.u && !q1()) {
                return;
            }
            byte[] bArr = this.S;
            int i = this.t;
            int i2 = i + 1;
            this.t = i2;
            int i3 = bArr[i] & 255;
            int i4 = iArrF[i3];
            if (i4 != 0) {
                if (i4 == 2) {
                    g2();
                } else if (i4 == 3) {
                    h2();
                } else if (i4 == 4) {
                    i2(i3);
                } else if (i4 == 10) {
                    this.w++;
                    this.x = i2;
                    return;
                } else if (i4 == 13) {
                    a2();
                    return;
                } else if (i4 != 42 && i4 < 0) {
                    R1(i3);
                    throw null;
                }
            }
        }
    }

    private final void g1(char[] cArr, int i) throws IOException {
        int[] iArr = U;
        byte[] bArr = this.S;
        while (true) {
            int i2 = this.t;
            if (i2 >= this.u) {
                r1();
                i2 = this.t;
            }
            int i3 = 0;
            if (i >= cArr.length) {
                cArr = this.C.n();
                i = 0;
            }
            int iMin = Math.min(this.u, (cArr.length - i) + i2);
            while (true) {
                if (i2 >= iMin) {
                    this.t = i2;
                    break;
                }
                int i4 = i2 + 1;
                int iT0 = bArr[i2] & 255;
                if (iArr[iT0] != 0) {
                    this.t = i4;
                    if (iT0 != 34) {
                        int i5 = iArr[iT0];
                        if (i5 == 1) {
                            iT0 = T0();
                        } else if (i5 == 2) {
                            iT0 = U0(iT0);
                        } else if (i5 == 3) {
                            iT0 = this.u - i4 >= 2 ? c1(iT0) : W0(iT0);
                        } else if (i5 == 4) {
                            int iD1 = d1(iT0);
                            int i6 = i + 1;
                            cArr[i] = (char) (55296 | (iD1 >> 10));
                            if (i6 >= cArr.length) {
                                cArr = this.C.n();
                                i = 0;
                            } else {
                                i = i6;
                            }
                            iT0 = (iD1 & 1023) | 56320;
                        } else {
                            if (iT0 >= 32) {
                                R1(iT0);
                                throw null;
                            }
                            V(iT0, "string value");
                        }
                        if (i >= cArr.length) {
                            cArr = this.C.n();
                        } else {
                            i3 = i;
                        }
                        i = i3 + 1;
                        cArr[i3] = (char) iT0;
                        break;
                    }
                    this.C.z(i);
                    return;
                }
                cArr[i] = (char) iT0;
                i2 = i4;
                i++;
            }
        }
    }

    private final void g2() throws IOException {
        if (this.t >= this.u) {
            r1();
        }
        byte[] bArr = this.S;
        int i = this.t;
        int i2 = i + 1;
        this.t = i2;
        byte b2 = bArr[i];
        if ((b2 & 192) == 128) {
            return;
        }
        W1(b2 & 255, i2);
        throw null;
    }

    private final void h2() throws IOException {
        if (this.t >= this.u) {
            r1();
        }
        byte[] bArr = this.S;
        int i = this.t;
        int i2 = i + 1;
        this.t = i2;
        byte b2 = bArr[i];
        if ((b2 & 192) != 128) {
            W1(b2 & 255, i2);
            throw null;
        }
        if (i2 >= this.u) {
            r1();
        }
        byte[] bArr2 = this.S;
        int i3 = this.t;
        int i4 = i3 + 1;
        this.t = i4;
        byte b3 = bArr2[i3];
        if ((b3 & 192) == 128) {
            return;
        }
        W1(b3 & 255, i4);
        throw null;
    }

    private final void i2(int i) throws IOException {
        if (this.t >= this.u) {
            r1();
        }
        byte[] bArr = this.S;
        int i2 = this.t;
        int i3 = i2 + 1;
        this.t = i3;
        byte b2 = bArr[i2];
        if ((b2 & 192) != 128) {
            W1(b2 & 255, i3);
            throw null;
        }
        if (i3 >= this.u) {
            r1();
        }
        byte[] bArr2 = this.S;
        int i4 = this.t;
        int i5 = i4 + 1;
        this.t = i5;
        byte b3 = bArr2[i4];
        if ((b3 & 192) != 128) {
            W1(b3 & 255, i5);
            throw null;
        }
        if (i5 >= this.u) {
            r1();
        }
        byte[] bArr3 = this.S;
        int i6 = this.t;
        int i7 = i6 + 1;
        this.t = i7;
        byte b4 = bArr3[i6];
        if ((b4 & 192) == 128) {
            return;
        }
        W1(b4 & 255, i7);
        throw null;
    }

    private final int j2() throws IOException {
        while (true) {
            int i = this.t;
            if (i >= this.u) {
                return k2();
            }
            byte[] bArr = this.S;
            int i2 = i + 1;
            this.t = i2;
            int i3 = bArr[i] & 255;
            if (i3 > 32) {
                if (i3 != 47 && i3 != 35) {
                    return i3;
                }
                this.t = i2 - 1;
                return k2();
            }
            if (i3 != 32) {
                if (i3 == 10) {
                    this.w++;
                    this.x = i2;
                } else if (i3 == 13) {
                    a2();
                } else if (i3 != 9) {
                    T(i3);
                    throw null;
                }
            }
        }
    }

    private final int k2() throws IOException {
        while (true) {
            if (this.t >= this.u && !q1()) {
                throw a("Unexpected end-of-input within/between " + this.A.g() + " entries");
            }
            byte[] bArr = this.S;
            int i = this.t;
            int i2 = i + 1;
            this.t = i2;
            int i3 = bArr[i] & 255;
            if (i3 > 32) {
                if (i3 == 47) {
                    d2();
                } else if (i3 != 35 || !n2()) {
                    return i3;
                }
            } else if (i3 == 32) {
                continue;
            } else if (i3 == 10) {
                this.w++;
                this.x = i2;
            } else if (i3 == 13) {
                a2();
            } else if (i3 != 9) {
                T(i3);
                throw null;
            }
        }
    }

    private final int l2() throws IOException {
        if (this.t >= this.u && !q1()) {
            return h0();
        }
        byte[] bArr = this.S;
        int i = this.t;
        int i2 = i + 1;
        this.t = i2;
        int i3 = bArr[i] & 255;
        if (i3 > 32) {
            if (i3 != 47 && i3 != 35) {
                return i3;
            }
            this.t = i2 - 1;
            return m2();
        }
        if (i3 != 32) {
            if (i3 == 10) {
                this.w++;
                this.x = i2;
            } else if (i3 == 13) {
                a2();
            } else if (i3 != 9) {
                T(i3);
                throw null;
            }
        }
        while (true) {
            int i4 = this.t;
            if (i4 >= this.u) {
                return m2();
            }
            byte[] bArr2 = this.S;
            int i5 = i4 + 1;
            this.t = i5;
            int i6 = bArr2[i4] & 255;
            if (i6 > 32) {
                if (i6 != 47 && i6 != 35) {
                    return i6;
                }
                this.t = i5 - 1;
                return m2();
            }
            if (i6 != 32) {
                if (i6 == 10) {
                    this.w++;
                    this.x = i5;
                } else if (i6 == 13) {
                    a2();
                } else if (i6 != 9) {
                    T(i6);
                    throw null;
                }
            }
        }
    }

    private final int m2() throws IOException {
        while (true) {
            if (this.t >= this.u && !q1()) {
                return h0();
            }
            byte[] bArr = this.S;
            int i = this.t;
            int i2 = i + 1;
            this.t = i2;
            int i3 = bArr[i] & 255;
            if (i3 > 32) {
                if (i3 == 47) {
                    d2();
                } else if (i3 != 35 || !n2()) {
                    return i3;
                }
            } else if (i3 == 32) {
                continue;
            } else if (i3 == 10) {
                this.w++;
                this.x = i2;
            } else if (i3 == 13) {
                a2();
            } else if (i3 != 9) {
                T(i3);
                throw null;
            }
        }
    }

    private final boolean n2() throws IOException {
        if (!s(com.fasterxml.jackson.core.e.a.ALLOW_YAML_COMMENTS)) {
            return false;
        }
        e2();
        return true;
    }

    private final void o2() {
        this.y = this.w;
        this.z = this.t - this.x;
    }

    private final void p2() {
        this.Q = this.t;
    }

    private final int q2() throws IOException {
        int i;
        if ((this.t >= this.u && !q1()) || (i = this.S[this.t] & 255) < 48 || i > 57) {
            return 48;
        }
        if (!s(com.fasterxml.jackson.core.e.a.ALLOW_NUMERIC_LEADING_ZEROS)) {
            a0("Leading zeroes not allowed");
            throw null;
        }
        this.t++;
        if (i == 48) {
            do {
                if (this.t >= this.u && !q1()) {
                    break;
                }
                byte[] bArr = this.S;
                int i2 = this.t;
                i = bArr[i2] & 255;
                if (i < 48 || i > 57) {
                    return 48;
                }
                this.t = i2 + 1;
            } while (i == 48);
        }
        return i;
    }

    private final void r2(int i) throws IOException {
        int i2 = this.t + 1;
        this.t = i2;
        if (i != 9) {
            if (i == 10) {
                this.w++;
                this.x = i2;
            } else if (i == 13) {
                a2();
            } else {
                if (i == 32) {
                    return;
                }
                Q(i);
                throw null;
            }
        }
    }

    private final String s2(int[] iArr, int i, int i2) throws JsonParseException {
        int i3;
        int i4;
        int i5;
        int i6 = ((i << 2) - 4) + i2;
        if (i2 < 4) {
            int i7 = i - 1;
            i3 = iArr[i7];
            iArr[i7] = i3 << ((4 - i2) << 3);
        } else {
            i3 = 0;
        }
        char[] cArrK = this.C.k();
        int i8 = 0;
        int i9 = 0;
        while (i8 < i6) {
            int i10 = (iArr[i8 >> 2] >> ((3 - (i8 & 3)) << 3)) & 255;
            i8++;
            if (i10 > 127) {
                if ((i10 & 224) == 192) {
                    i4 = i10 & 31;
                    i5 = 1;
                } else if ((i10 & 240) == 224) {
                    i4 = i10 & 15;
                    i5 = 2;
                } else {
                    if ((i10 & 248) != 240) {
                        S1(i10);
                        throw null;
                    }
                    i4 = i10 & 7;
                    i5 = 3;
                }
                if (i8 + i5 > i6) {
                    N(" in field name", com.fasterxml.jackson.core.g.FIELD_NAME);
                    throw null;
                }
                int i11 = iArr[i8 >> 2] >> ((3 - (i8 & 3)) << 3);
                i8++;
                if ((i11 & 192) != 128) {
                    U1(i11);
                    throw null;
                }
                i10 = (i4 << 6) | (i11 & 63);
                if (i5 > 1) {
                    int i12 = iArr[i8 >> 2] >> ((3 - (i8 & 3)) << 3);
                    i8++;
                    if ((i12 & 192) != 128) {
                        U1(i12);
                        throw null;
                    }
                    int i13 = (i12 & 63) | (i10 << 6);
                    if (i5 > 2) {
                        int i14 = iArr[i8 >> 2] >> ((3 - (i8 & 3)) << 3);
                        i8++;
                        if ((i14 & 192) != 128) {
                            U1(i14 & 255);
                            throw null;
                        }
                        i10 = (i13 << 6) | (i14 & 63);
                    } else {
                        i10 = i13;
                    }
                }
                if (i5 > 2) {
                    int i15 = i10 - 65536;
                    if (i9 >= cArrK.length) {
                        cArrK = this.C.m();
                    }
                    cArrK[i9] = (char) ((i15 >> 10) + 55296);
                    i10 = (i15 & 1023) | 56320;
                    i9++;
                }
            }
            if (i9 >= cArrK.length) {
                cArrK = this.C.m();
            }
            cArrK[i9] = (char) i10;
            i9++;
        }
        String str = new String(cArrK, 0, i9);
        if (i2 < 4) {
            iArr[i - 1] = i3;
        }
        return this.M.v(str, iArr, i);
    }

    private final String t2(int i, int i2) throws JsonParseException {
        int iF1 = F1(i, i2);
        String strC = this.M.C(iF1);
        if (strC != null) {
            return strC;
        }
        int[] iArr = this.N;
        iArr[0] = iF1;
        return s2(iArr, 1, i2);
    }

    private final String u2(int i, int i2, int i3) throws JsonParseException {
        int iF1 = F1(i2, i3);
        String strD = this.M.D(i, iF1);
        if (strD != null) {
            return strD;
        }
        int[] iArr = this.N;
        iArr[0] = i;
        iArr[1] = iF1;
        return s2(iArr, 2, i3);
    }

    private final String v2(int i, int i2, int i3, int i4) throws JsonParseException {
        int iF1 = F1(i3, i4);
        String strE = this.M.E(i, i2, iF1);
        if (strE != null) {
            return strE;
        }
        int[] iArr = this.N;
        iArr[0] = i;
        iArr[1] = i2;
        iArr[2] = F1(iF1, i4);
        return s2(iArr, 3, i4);
    }

    private final String w2(int[] iArr, int i, int i2, int i3) throws JsonParseException {
        if (i >= iArr.length) {
            iArr = com.fasterxml.jackson.core.l.b.F0(iArr, iArr.length);
            this.N = iArr;
        }
        int i4 = i + 1;
        iArr[i] = F1(i2, i3);
        String strF = this.M.F(iArr, i4);
        return strF == null ? s2(iArr, i4, i3) : strF;
    }

    private final void x1(String str, int i) throws IOException {
        int i2;
        int i3;
        int length = str.length();
        do {
            if ((this.t >= this.u && !q1()) || this.S[this.t] != str.charAt(i)) {
                X1(str.substring(0, i));
                throw null;
            }
            i2 = this.t + 1;
            this.t = i2;
            i++;
        } while (i < length);
        if ((i2 < this.u || q1()) && (i3 = this.S[this.t] & 255) >= 48 && i3 != 93 && i3 != 125) {
            M0(str, i, i3);
        }
    }

    private int x2() throws IOException {
        if (this.t >= this.u) {
            r1();
        }
        byte[] bArr = this.S;
        int i = this.t;
        this.t = i + 1;
        return bArr[i] & 255;
    }

    protected final String A2(int i) throws IOException {
        byte[] bArr = this.S;
        int[] iArr = V;
        int i2 = this.t;
        int i3 = i2 + 1;
        this.t = i3;
        int i4 = bArr[i2] & 255;
        if (iArr[i4] != 0) {
            return i4 == 34 ? u2(this.P, i, 1) : D2(this.P, i, i4, 1);
        }
        int i5 = (i << 8) | i4;
        int i6 = i3 + 1;
        this.t = i6;
        int i7 = bArr[i3] & 255;
        if (iArr[i7] != 0) {
            return i7 == 34 ? u2(this.P, i5, 2) : D2(this.P, i5, i7, 2);
        }
        int i8 = (i5 << 8) | i7;
        int i9 = i6 + 1;
        this.t = i9;
        int i10 = bArr[i6] & 255;
        if (iArr[i10] != 0) {
            return i10 == 34 ? u2(this.P, i8, 3) : D2(this.P, i8, i10, 3);
        }
        int i11 = (i8 << 8) | i10;
        this.t = i9 + 1;
        int i12 = bArr[i9] & 255;
        if (iArr[i12] != 0) {
            return i12 == 34 ? u2(this.P, i11, 4) : D2(this.P, i11, i12, 4);
        }
        return B2(i12, i11);
    }

    protected final String B2(int i, int i2) throws IOException {
        byte[] bArr = this.S;
        int[] iArr = V;
        int i3 = this.t;
        int i4 = i3 + 1;
        this.t = i4;
        int i5 = bArr[i3] & 255;
        if (iArr[i5] != 0) {
            return i5 == 34 ? v2(this.P, i2, i, 1) : E2(this.P, i2, i, i5, 1);
        }
        int i6 = (i << 8) | i5;
        int i7 = i4 + 1;
        this.t = i7;
        int i8 = bArr[i4] & 255;
        if (iArr[i8] != 0) {
            return i8 == 34 ? v2(this.P, i2, i6, 2) : E2(this.P, i2, i6, i8, 2);
        }
        int i9 = (i6 << 8) | i8;
        int i10 = i7 + 1;
        this.t = i10;
        int i11 = bArr[i7] & 255;
        if (iArr[i11] != 0) {
            return i11 == 34 ? v2(this.P, i2, i9, 3) : E2(this.P, i2, i9, i11, 3);
        }
        int i12 = (i9 << 8) | i11;
        this.t = i10 + 1;
        int i13 = bArr[i10] & 255;
        if (iArr[i13] != 0) {
            return i13 == 34 ? v2(this.P, i2, i12, 4) : E2(this.P, i2, i12, i13, 4);
        }
        return z2(i13, i2, i12);
    }

    protected String F2() throws IOException {
        if (this.t >= this.u && !q1()) {
            N(": was expecting closing '\"' for name", com.fasterxml.jackson.core.g.FIELD_NAME);
            throw null;
        }
        byte[] bArr = this.S;
        int i = this.t;
        this.t = i + 1;
        int i2 = bArr[i] & 255;
        return i2 == 34 ? BuildConfig.FLAVOR : y2(this.N, 0, 0, i2, 0);
    }

    protected String G1() throws IOException {
        if (this.t >= this.u && !q1()) {
            N(": was expecting closing ''' for field name", com.fasterxml.jackson.core.g.FIELD_NAME);
            throw null;
        }
        byte[] bArr = this.S;
        int i = this.t;
        this.t = i + 1;
        int iT0 = bArr[i] & 255;
        if (iT0 == 39) {
            return BuildConfig.FLAVOR;
        }
        int[] iArrF0 = this.N;
        int[] iArr = V;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (iT0 != 39) {
            if (iArr[iT0] != 0 && iT0 != 34) {
                if (iT0 != 92) {
                    V(iT0, "name");
                } else {
                    iT0 = T0();
                }
                if (iT0 > 127) {
                    if (i2 >= 4) {
                        if (i3 >= iArrF0.length) {
                            iArrF0 = com.fasterxml.jackson.core.l.b.F0(iArrF0, iArrF0.length);
                            this.N = iArrF0;
                        }
                        iArrF0[i3] = i4;
                        i3++;
                        i2 = 0;
                        i4 = 0;
                    }
                    if (iT0 < 2048) {
                        i4 = (i4 << 8) | (iT0 >> 6) | 192;
                        i2++;
                    } else {
                        int i5 = (i4 << 8) | (iT0 >> 12) | 224;
                        int i6 = i2 + 1;
                        if (i6 >= 4) {
                            if (i3 >= iArrF0.length) {
                                iArrF0 = com.fasterxml.jackson.core.l.b.F0(iArrF0, iArrF0.length);
                                this.N = iArrF0;
                            }
                            iArrF0[i3] = i5;
                            i3++;
                            i6 = 0;
                            i5 = 0;
                        }
                        i4 = (i5 << 8) | ((iT0 >> 6) & 63) | 128;
                        i2 = i6 + 1;
                    }
                    iT0 = (iT0 & 63) | 128;
                }
            }
            if (i2 < 4) {
                i2++;
                i4 = iT0 | (i4 << 8);
            } else {
                if (i3 >= iArrF0.length) {
                    iArrF0 = com.fasterxml.jackson.core.l.b.F0(iArrF0, iArrF0.length);
                    this.N = iArrF0;
                }
                iArrF0[i3] = i4;
                i4 = iT0;
                i3++;
                i2 = 1;
            }
            if (this.t >= this.u && !q1()) {
                N(" in field name", com.fasterxml.jackson.core.g.FIELD_NAME);
                throw null;
            }
            byte[] bArr2 = this.S;
            int i7 = this.t;
            this.t = i7 + 1;
            iT0 = bArr2[i7] & 255;
        }
        if (i2 > 0) {
            if (i3 >= iArrF0.length) {
                int[] iArrF1 = com.fasterxml.jackson.core.l.b.F0(iArrF0, iArrF0.length);
                this.N = iArrF1;
                iArrF0 = iArrF1;
            }
            iArrF0[i3] = F1(i4, i2);
            i3++;
        }
        String strF = this.M.F(iArrF0, i3);
        return strF == null ? s2(iArrF0, i3, i2) : strF;
    }

    protected final String I1(int i) throws IOException {
        if (i != 34) {
            return n1(i);
        }
        int i2 = this.t;
        if (i2 + 13 > this.u) {
            return F2();
        }
        byte[] bArr = this.S;
        int[] iArr = V;
        int i3 = i2 + 1;
        this.t = i3;
        int i4 = bArr[i2] & 255;
        if (iArr[i4] != 0) {
            return i4 == 34 ? BuildConfig.FLAVOR : C2(0, i4, 0);
        }
        int i5 = i3 + 1;
        this.t = i5;
        int i6 = bArr[i3] & 255;
        if (iArr[i6] != 0) {
            return i6 == 34 ? t2(i4, 1) : C2(i4, i6, 1);
        }
        int i7 = (i4 << 8) | i6;
        int i8 = i5 + 1;
        this.t = i8;
        int i9 = bArr[i5] & 255;
        if (iArr[i9] != 0) {
            return i9 == 34 ? t2(i7, 2) : C2(i7, i9, 2);
        }
        int i10 = (i7 << 8) | i9;
        int i11 = i8 + 1;
        this.t = i11;
        int i12 = bArr[i8] & 255;
        if (iArr[i12] != 0) {
            return i12 == 34 ? t2(i10, 3) : C2(i10, i12, 3);
        }
        int i13 = (i10 << 8) | i12;
        this.t = i11 + 1;
        int i14 = bArr[i11] & 255;
        if (iArr[i14] != 0) {
            return i14 == 34 ? t2(i13, 4) : C2(i13, i14, 4);
        }
        this.P = i13;
        return A2(i14);
    }

    protected com.fasterxml.jackson.core.g K1() throws IOException {
        char[] cArrK = this.C.k();
        cArrK[0] = '-';
        if (this.t >= this.u) {
            r1();
        }
        byte[] bArr = this.S;
        int i = this.t;
        this.t = i + 1;
        int iQ2 = bArr[i] & 255;
        if (iQ2 <= 48) {
            if (iQ2 != 48) {
                return k1(iQ2, true);
            }
            iQ2 = q2();
        } else if (iQ2 > 57) {
            return k1(iQ2, true);
        }
        int i2 = 2;
        cArrK[1] = (char) iQ2;
        int iMin = Math.min(this.u, (this.t + cArrK.length) - 2);
        int i3 = 1;
        while (true) {
            int i4 = this.t;
            if (i4 >= iMin) {
                return M1(cArrK, i2, true, i3);
            }
            byte[] bArr2 = this.S;
            int i5 = i4 + 1;
            this.t = i5;
            int i6 = bArr2[i4] & 255;
            if (i6 < 48 || i6 > 57) {
                if (i6 == 46 || i6 == 101 || i6 == 69) {
                    return H1(cArrK, i2, i6, true, i3);
                }
                this.t = i5 - 1;
                this.C.z(i2);
                if (this.A.f()) {
                    r2(i6);
                }
                return L0(true, i3);
            }
            i3++;
            cArrK[i2] = (char) i6;
            i2++;
        }
    }

    protected com.fasterxml.jackson.core.g N1(int i) throws IOException {
        char[] cArrK = this.C.k();
        if (i == 48) {
            i = q2();
        }
        cArrK[0] = (char) i;
        int iMin = Math.min(this.u, (this.t + cArrK.length) - 1);
        int i2 = 1;
        int i3 = 1;
        while (true) {
            int i4 = this.t;
            if (i4 >= iMin) {
                return M1(cArrK, i2, false, i3);
            }
            byte[] bArr = this.S;
            int i5 = i4 + 1;
            this.t = i5;
            int i6 = bArr[i4] & 255;
            if (i6 < 48 || i6 > 57) {
                if (i6 == 46 || i6 == 101 || i6 == 69) {
                    return H1(cArrK, i2, i6, false, i3);
                }
                this.t = i5 - 1;
                this.C.z(i2);
                if (this.A.f()) {
                    r2(i6);
                }
                return L0(false, i3);
            }
            i3++;
            cArrK[i2] = (char) i6;
            i2++;
        }
    }

    protected void R1(int i) throws JsonParseException {
        if (i < 32) {
            T(i);
            throw null;
        }
        S1(i);
        throw null;
    }

    protected int S0(int i) throws IOException {
        int i2;
        char c2;
        int i3 = i & 255;
        if (i3 <= 127) {
            return i3;
        }
        if ((i3 & 224) == 192) {
            i2 = i3 & 31;
            c2 = 1;
        } else if ((i3 & 240) == 224) {
            i2 = i3 & 15;
            c2 = 2;
        } else {
            if ((i3 & 248) != 240) {
                S1(i3 & 255);
                throw null;
            }
            i2 = i3 & 7;
            c2 = 3;
        }
        int iX2 = x2();
        if ((iX2 & 192) != 128) {
            U1(iX2 & 255);
            throw null;
        }
        int i4 = (i2 << 6) | (iX2 & 63);
        if (c2 <= 1) {
            return i4;
        }
        int iX3 = x2();
        if ((iX3 & 192) != 128) {
            U1(iX3 & 255);
            throw null;
        }
        int i5 = (i4 << 6) | (iX3 & 63);
        if (c2 <= 2) {
            return i5;
        }
        int iX4 = x2();
        if ((iX4 & 192) == 128) {
            return (i5 << 6) | (iX4 & 63);
        }
        U1(iX4 & 255);
        throw null;
    }

    protected void S1(int i) throws JsonParseException {
        F("Invalid UTF-8 start byte 0x" + Integer.toHexString(i));
        throw null;
    }

    protected char T0() throws IOException {
        if (this.t >= this.u && !q1()) {
            N(" in character escape sequence", com.fasterxml.jackson.core.g.VALUE_STRING);
            throw null;
        }
        byte[] bArr = this.S;
        int i = this.t;
        this.t = i + 1;
        byte b2 = bArr[i];
        if (b2 == 34 || b2 == 47 || b2 == 92) {
            return (char) b2;
        }
        if (b2 == 98) {
            return '\b';
        }
        if (b2 == 102) {
            return '\f';
        }
        if (b2 == 110) {
            return '\n';
        }
        if (b2 == 114) {
            return '\r';
        }
        if (b2 == 116) {
            return '\t';
        }
        if (b2 != 117) {
            char cS0 = (char) S0(b2);
            E(cS0);
            return cS0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            if (this.t >= this.u && !q1()) {
                N(" in character escape sequence", com.fasterxml.jackson.core.g.VALUE_STRING);
                throw null;
            }
            byte[] bArr2 = this.S;
            int i4 = this.t;
            this.t = i4 + 1;
            byte b3 = bArr2[i4];
            int iB = com.fasterxml.jackson.core.io.a.b(b3);
            if (iB < 0) {
                R(b3, "expected a hex-digit for character escape sequence");
                throw null;
            }
            i2 = (i2 << 4) | iB;
        }
        return (char) i2;
    }

    protected void U1(int i) throws JsonParseException {
        F("Invalid UTF-8 middle byte 0x" + Integer.toHexString(i));
        throw null;
    }

    protected void W1(int i, int i2) throws JsonParseException {
        this.t = i2;
        U1(i);
        throw null;
    }

    protected void X1(String str) throws IOException {
        Y1(str, "'null', 'true', 'false' or NaN");
        throw null;
    }

    protected void Y1(String str, String str2) throws IOException {
        StringBuilder sb = new StringBuilder(str);
        do {
            if (this.t < this.u || q1()) {
                byte[] bArr = this.S;
                int i = this.t;
                this.t = i + 1;
                char cS0 = (char) S0(bArr[i]);
                if (Character.isJavaIdentifierPart(cS0)) {
                    sb.append(cS0);
                }
            }
            K("Unrecognized token '%s': was expecting %s", sb, str2);
            throw null;
        } while (sb.length() < 256);
        sb.append("...");
        K("Unrecognized token '%s': was expecting %s", sb, str2);
        throw null;
    }

    protected final void a2() throws IOException {
        if (this.t < this.u || q1()) {
            byte[] bArr = this.S;
            int i = this.t;
            if (bArr[i] == 10) {
                this.t = i + 1;
            }
        }
        this.w++;
        this.x = this.t;
    }

    protected String e1() throws IOException {
        int i = this.t;
        if (i >= this.u) {
            r1();
            i = this.t;
        }
        int i2 = 0;
        char[] cArrK = this.C.k();
        int[] iArr = U;
        int iMin = Math.min(this.u, cArrK.length + i);
        byte[] bArr = this.S;
        while (i < iMin) {
            int i3 = bArr[i] & 255;
            if (iArr[i3] != 0) {
                if (i3 != 34) {
                    break;
                }
                this.t = i + 1;
                return this.C.y(i2);
            }
            i++;
            cArrK[i2] = (char) i3;
            i2++;
        }
        this.t = i;
        g1(cArrK, i2);
        return this.C.j();
    }

    @Override // com.fasterxml.jackson.core.e
    public com.fasterxml.jackson.core.d f() {
        return new com.fasterxml.jackson.core.d(i0(), this.v + ((long) this.t), -1L, this.w, (this.t - this.x) + 1);
    }

    protected void f2() throws IOException {
        this.O = false;
        int[] iArr = U;
        byte[] bArr = this.S;
        while (true) {
            int i = this.t;
            int i2 = this.u;
            if (i >= i2) {
                r1();
                i = this.t;
                i2 = this.u;
            }
            while (true) {
                if (i >= i2) {
                    this.t = i;
                    break;
                }
                int i3 = i + 1;
                int i4 = bArr[i] & 255;
                if (iArr[i4] != 0) {
                    this.t = i3;
                    if (i4 != 34) {
                        int i5 = iArr[i4];
                        if (i5 == 1) {
                            T0();
                            break;
                        }
                        if (i5 == 2) {
                            g2();
                            break;
                        }
                        if (i5 == 3) {
                            h2();
                            break;
                        }
                        if (i5 == 4) {
                            i2(i4);
                            break;
                        } else if (i4 < 32) {
                            V(i4, "string value");
                            break;
                        } else {
                            R1(i4);
                            throw null;
                        }
                    }
                    return;
                }
                i = i3;
            }
        }
    }

    @Override // com.fasterxml.jackson.core.l.b
    protected void g0() throws IOException {
        if (this.R != null) {
            if (this.r.l() || s(com.fasterxml.jackson.core.e.a.AUTO_CLOSE_SOURCE)) {
                this.R.close();
            }
            this.R = null;
        }
    }

    protected final String h1(com.fasterxml.jackson.core.g gVar) {
        if (gVar == null) {
            return null;
        }
        int iG = gVar.g();
        if (iG != 5) {
            return (iG == 6 || iG == 7 || iG == 8) ? this.C.j() : gVar.a();
        }
        return this.A.b();
    }

    protected com.fasterxml.jackson.core.g i1() throws IOException {
        int iT0;
        char[] cArrK = this.C.k();
        int[] iArr = U;
        byte[] bArr = this.S;
        int i = 0;
        while (true) {
            if (this.t >= this.u) {
                r1();
            }
            if (i >= cArrK.length) {
                cArrK = this.C.n();
                i = 0;
            }
            int i2 = this.u;
            int length = this.t + (cArrK.length - i);
            if (length < i2) {
                i2 = length;
            }
            while (true) {
                int i3 = this.t;
                if (i3 >= i2) {
                    break;
                }
                int i4 = i3 + 1;
                this.t = i4;
                int i5 = bArr[i3] & 255;
                if (i5 == 39 || iArr[i5] != 0) {
                    if (i5 != 39) {
                        int i6 = iArr[i5];
                        if (i6 == 1) {
                            iT0 = T0();
                        } else if (i6 == 2) {
                            iT0 = U0(i5);
                        } else if (i6 == 3) {
                            iT0 = this.u - i4 >= 2 ? c1(i5) : W0(i5);
                        } else {
                            if (i6 != 4) {
                                if (i5 < 32) {
                                    V(i5, "string value");
                                }
                                R1(i5);
                                throw null;
                            }
                            int iD1 = d1(i5);
                            int i7 = i + 1;
                            cArrK[i] = (char) (55296 | (iD1 >> 10));
                            if (i7 >= cArrK.length) {
                                cArrK = this.C.n();
                                i = 0;
                            } else {
                                i = i7;
                            }
                            iT0 = (iD1 & 1023) | 56320;
                        }
                        if (i >= cArrK.length) {
                            cArrK = this.C.n();
                            i = 0;
                        }
                        cArrK[i] = (char) iT0;
                        i++;
                        break;
                    }
                    this.C.z(i);
                    return com.fasterxml.jackson.core.g.VALUE_STRING;
                }
                cArrK[i] = (char) i5;
                i++;
            }
        }
    }

    protected com.fasterxml.jackson.core.g k1(int i, boolean z) throws IOException {
        String str;
        if (i == 73) {
            if (this.t >= this.u && !q1()) {
                P(com.fasterxml.jackson.core.g.VALUE_NUMBER_FLOAT);
                throw null;
            }
            byte[] bArr = this.S;
            int i2 = this.t;
            this.t = i2 + 1;
            i = bArr[i2];
            if (i == 78) {
                str = z ? "-INF" : "+INF";
            } else if (i == 110) {
                str = z ? "-Infinity" : "+Infinity";
            }
            w1(str, 3);
            if (s(com.fasterxml.jackson.core.e.a.ALLOW_NON_NUMERIC_NUMBERS)) {
                return I0(str, z ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY);
            }
            I("Non-standard token '%s': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow", str);
            throw null;
        }
        e0(i, "expected digit (0-9) to follow minus sign, for valid numeric value");
        throw null;
    }

    @Override // com.fasterxml.jackson.core.l.b
    protected void n0() throws IOException {
        byte[] bArr;
        super.n0();
        this.M.M();
        if (!this.T || (bArr = this.S) == null) {
            return;
        }
        this.S = com.fasterxml.jackson.core.l.c.i;
        this.r.o(bArr);
    }

    protected String n1(int i) throws IOException {
        if (i == 39 && s(com.fasterxml.jackson.core.e.a.ALLOW_SINGLE_QUOTES)) {
            return G1();
        }
        if (!s(com.fasterxml.jackson.core.e.a.ALLOW_UNQUOTED_FIELD_NAMES)) {
            R((char) S0(i), "was expecting double-quote to start field name");
            throw null;
        }
        int[] iArrJ = com.fasterxml.jackson.core.io.a.j();
        if (iArrJ[i] != 0) {
            R(i, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
            throw null;
        }
        int[] iArrF0 = this.N;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i2 < 4) {
                i2++;
                i4 = i | (i4 << 8);
            } else {
                if (i3 >= iArrF0.length) {
                    iArrF0 = com.fasterxml.jackson.core.l.b.F0(iArrF0, iArrF0.length);
                    this.N = iArrF0;
                }
                iArrF0[i3] = i4;
                i4 = i;
                i3++;
                i2 = 1;
            }
            if (this.t >= this.u && !q1()) {
                N(" in field name", com.fasterxml.jackson.core.g.FIELD_NAME);
                throw null;
            }
            byte[] bArr = this.S;
            int i5 = this.t;
            i = bArr[i5] & 255;
            if (iArrJ[i] != 0) {
                if (i2 > 0) {
                    if (i3 >= iArrF0.length) {
                        int[] iArrF1 = com.fasterxml.jackson.core.l.b.F0(iArrF0, iArrF0.length);
                        this.N = iArrF1;
                        iArrF0 = iArrF1;
                    }
                    iArrF0[i3] = i4;
                    i3++;
                }
                String strF = this.M.F(iArrF0, i3);
                return strF == null ? s2(iArrF0, i3, i2) : strF;
            }
            this.t = i5 + 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x001c, code lost:
    
        if (r4 != 44) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004b, code lost:
    
        if (r3.A.d() == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0054, code lost:
    
        if (s(com.fasterxml.jackson.core.e.a.ALLOW_MISSING_VALUES) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        r3.t--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
    
        return com.fasterxml.jackson.core.g.VALUE_NULL;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.fasterxml.jackson.core.g o1(int r4) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.m.h.o1(int):com.fasterxml.jackson.core.g");
    }

    @Override // com.fasterxml.jackson.core.e
    public String p() throws IOException {
        com.fasterxml.jackson.core.g gVar = this.h;
        if (gVar != com.fasterxml.jackson.core.g.VALUE_STRING) {
            return h1(gVar);
        }
        if (!this.O) {
            return this.C.j();
        }
        this.O = false;
        return e1();
    }

    protected final boolean q1() throws IOException {
        byte[] bArr;
        int length;
        int i = this.u;
        this.v += (long) i;
        this.x -= i;
        this.Q -= i;
        InputStream inputStream = this.R;
        if (inputStream == null || (length = (bArr = this.S).length) == 0) {
            return false;
        }
        int i2 = inputStream.read(bArr, 0, length);
        if (i2 > 0) {
            this.t = 0;
            this.u = i2;
            return true;
        }
        g0();
        if (i2 == 0) {
            throw new IOException("InputStream.read() returned 0 characters when trying to read " + this.S.length + " bytes");
        }
        return false;
    }

    protected void r1() throws IOException {
        if (q1()) {
            return;
        }
        M();
        throw null;
    }

    protected final void s1() throws IOException {
        int i;
        int i2 = this.t;
        if (i2 + 4 < this.u) {
            byte[] bArr = this.S;
            int i3 = i2 + 1;
            if (bArr[i2] == 97) {
                int i4 = i3 + 1;
                if (bArr[i3] == 108) {
                    int i5 = i4 + 1;
                    if (bArr[i4] == 115) {
                        int i6 = i5 + 1;
                        if (bArr[i5] == 101 && ((i = bArr[i6] & 255) < 48 || i == 93 || i == 125)) {
                            this.t = i6;
                            return;
                        }
                    }
                }
            }
        }
        x1("false", 1);
    }

    @Override // com.fasterxml.jackson.core.e
    public com.fasterxml.jackson.core.g u() throws IOException {
        com.fasterxml.jackson.core.g gVarK1;
        com.fasterxml.jackson.core.g gVar = this.h;
        com.fasterxml.jackson.core.g gVar2 = com.fasterxml.jackson.core.g.FIELD_NAME;
        if (gVar == gVar2) {
            return A1();
        }
        this.E = 0;
        if (this.O) {
            f2();
        }
        int iL2 = l2();
        if (iL2 < 0) {
            close();
            this.h = null;
            return null;
        }
        if (iL2 == 93) {
            N0();
            com.fasterxml.jackson.core.g gVar3 = com.fasterxml.jackson.core.g.END_ARRAY;
            this.h = gVar3;
            return gVar3;
        }
        if (iL2 == 125) {
            P0();
            com.fasterxml.jackson.core.g gVar4 = com.fasterxml.jackson.core.g.END_OBJECT;
            this.h = gVar4;
            return gVar4;
        }
        if (this.A.m()) {
            if (iL2 != 44) {
                R(iL2, "was expecting comma to separate " + this.A.g() + " entries");
                throw null;
            }
            iL2 = j2();
            if ((this.f4244f & W) != 0 && (iL2 == 93 || iL2 == 125)) {
                return R0(iL2);
            }
        }
        if (!this.A.e()) {
            o2();
            return B1(iL2);
        }
        p2();
        this.A.q(I1(iL2));
        this.h = gVar2;
        int iB2 = b2();
        o2();
        if (iB2 == 34) {
            this.O = true;
            this.B = com.fasterxml.jackson.core.g.VALUE_STRING;
            return this.h;
        }
        if (iB2 == 45) {
            gVarK1 = K1();
        } else if (iB2 == 91) {
            gVarK1 = com.fasterxml.jackson.core.g.START_ARRAY;
        } else if (iB2 == 102) {
            s1();
            gVarK1 = com.fasterxml.jackson.core.g.VALUE_FALSE;
        } else if (iB2 == 110) {
            u1();
            gVarK1 = com.fasterxml.jackson.core.g.VALUE_NULL;
        } else if (iB2 == 116) {
            y1();
            gVarK1 = com.fasterxml.jackson.core.g.VALUE_TRUE;
        } else if (iB2 != 123) {
            switch (iB2) {
                case R.styleable.AppCompatTheme_colorAccent /* 48 */:
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 49 */:
                case R.styleable.AppCompatTheme_colorButtonNormal /* 50 */:
                case R.styleable.AppCompatTheme_colorControlActivated /* 51 */:
                case R.styleable.AppCompatTheme_colorControlHighlight /* 52 */:
                case R.styleable.AppCompatTheme_colorControlNormal /* 53 */:
                case R.styleable.AppCompatTheme_colorError /* 54 */:
                case R.styleable.AppCompatTheme_colorPrimary /* 55 */:
                case R.styleable.AppCompatTheme_colorPrimaryDark /* 56 */:
                case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 57 */:
                    gVarK1 = N1(iB2);
                    break;
                default:
                    gVarK1 = o1(iB2);
                    break;
            }
        } else {
            gVarK1 = com.fasterxml.jackson.core.g.START_OBJECT;
        }
        this.B = gVarK1;
        return this.h;
    }

    protected final void u1() throws IOException {
        int i;
        int i2 = this.t;
        if (i2 + 3 < this.u) {
            byte[] bArr = this.S;
            int i3 = i2 + 1;
            if (bArr[i2] == 117) {
                int i4 = i3 + 1;
                if (bArr[i3] == 108) {
                    int i5 = i4 + 1;
                    if (bArr[i4] == 108 && ((i = bArr[i5] & 255) < 48 || i == 93 || i == 125)) {
                        this.t = i5;
                        return;
                    }
                }
            }
        }
        x1("null", 1);
    }

    protected final void w1(String str, int i) throws IOException {
        int length = str.length();
        if (this.t + length >= this.u) {
            x1(str, i);
            return;
        }
        while (this.S[this.t] == str.charAt(i)) {
            int i2 = this.t + 1;
            this.t = i2;
            i++;
            if (i >= length) {
                int i3 = this.S[i2] & 255;
                if (i3 < 48 || i3 == 93 || i3 == 125) {
                    return;
                }
                M0(str, i, i3);
                return;
            }
        }
        X1(str.substring(0, i));
        throw null;
    }

    protected final void y1() throws IOException {
        int i;
        int i2 = this.t;
        if (i2 + 3 < this.u) {
            byte[] bArr = this.S;
            int i3 = i2 + 1;
            if (bArr[i2] == 114) {
                int i4 = i3 + 1;
                if (bArr[i3] == 117) {
                    int i5 = i4 + 1;
                    if (bArr[i4] == 101 && ((i = bArr[i5] & 255) < 48 || i == 93 || i == 125)) {
                        this.t = i5;
                        return;
                    }
                }
            }
        }
        x1("true", 1);
    }

    protected final String y2(int[] iArr, int i, int i2, int i3, int i4) throws IOException {
        int[] iArr2 = V;
        while (true) {
            if (iArr2[i3] != 0) {
                if (i3 == 34) {
                    if (i4 > 0) {
                        if (i >= iArr.length) {
                            iArr = com.fasterxml.jackson.core.l.b.F0(iArr, iArr.length);
                            this.N = iArr;
                        }
                        iArr[i] = F1(i2, i4);
                        i++;
                    }
                    String strF = this.M.F(iArr, i);
                    return strF == null ? s2(iArr, i, i4) : strF;
                }
                if (i3 != 92) {
                    V(i3, "name");
                } else {
                    i3 = T0();
                }
                if (i3 > 127) {
                    int i5 = 0;
                    if (i4 >= 4) {
                        if (i >= iArr.length) {
                            iArr = com.fasterxml.jackson.core.l.b.F0(iArr, iArr.length);
                            this.N = iArr;
                        }
                        iArr[i] = i2;
                        i++;
                        i2 = 0;
                        i4 = 0;
                    }
                    if (i3 < 2048) {
                        i2 = (i2 << 8) | (i3 >> 6) | 192;
                        i4++;
                    } else {
                        int i6 = (i2 << 8) | (i3 >> 12) | 224;
                        int i7 = i4 + 1;
                        if (i7 >= 4) {
                            if (i >= iArr.length) {
                                iArr = com.fasterxml.jackson.core.l.b.F0(iArr, iArr.length);
                                this.N = iArr;
                            }
                            iArr[i] = i6;
                            i++;
                            i7 = 0;
                        } else {
                            i5 = i6;
                        }
                        i2 = (i5 << 8) | ((i3 >> 6) & 63) | 128;
                        i4 = i7 + 1;
                    }
                    i3 = (i3 & 63) | 128;
                }
            }
            if (i4 < 4) {
                i4++;
                i2 = (i2 << 8) | i3;
            } else {
                if (i >= iArr.length) {
                    iArr = com.fasterxml.jackson.core.l.b.F0(iArr, iArr.length);
                    this.N = iArr;
                }
                iArr[i] = i2;
                i2 = i3;
                i++;
                i4 = 1;
            }
            if (this.t >= this.u && !q1()) {
                N(" in field name", com.fasterxml.jackson.core.g.FIELD_NAME);
                throw null;
            }
            byte[] bArr = this.S;
            int i8 = this.t;
            this.t = i8 + 1;
            i3 = bArr[i8] & 255;
        }
    }

    protected final String z2(int i, int i2, int i3) throws IOException {
        int[] iArr = this.N;
        iArr[0] = this.P;
        iArr[1] = i2;
        iArr[2] = i3;
        byte[] bArr = this.S;
        int[] iArr2 = V;
        int i4 = i;
        int i5 = 3;
        while (true) {
            int i6 = this.t;
            if (i6 + 4 > this.u) {
                return y2(this.N, i5, 0, i4, 0);
            }
            int i7 = i6 + 1;
            this.t = i7;
            int i8 = bArr[i6] & 255;
            if (iArr2[i8] != 0) {
                return i8 == 34 ? w2(this.N, i5, i4, 1) : y2(this.N, i5, i4, i8, 1);
            }
            int i9 = (i4 << 8) | i8;
            int i10 = i7 + 1;
            this.t = i10;
            int i11 = bArr[i7] & 255;
            if (iArr2[i11] != 0) {
                return i11 == 34 ? w2(this.N, i5, i9, 2) : y2(this.N, i5, i9, i11, 2);
            }
            int i12 = (i9 << 8) | i11;
            int i13 = i10 + 1;
            this.t = i13;
            int i14 = bArr[i10] & 255;
            if (iArr2[i14] != 0) {
                return i14 == 34 ? w2(this.N, i5, i12, 3) : y2(this.N, i5, i12, i14, 3);
            }
            int i15 = (i12 << 8) | i14;
            this.t = i13 + 1;
            int i16 = bArr[i13] & 255;
            if (iArr2[i16] != 0) {
                return i16 == 34 ? w2(this.N, i5, i15, 4) : y2(this.N, i5, i15, i16, 4);
            }
            int[] iArr3 = this.N;
            if (i5 >= iArr3.length) {
                this.N = com.fasterxml.jackson.core.l.b.F0(iArr3, i5);
            }
            this.N[i5] = i15;
            i4 = i16;
            i5++;
        }
    }
}
