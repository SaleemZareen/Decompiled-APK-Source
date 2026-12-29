package jxl.biff;

import java.text.DecimalFormat;
import java.text.MessageFormat;
import jxl.biff.formula.FormulaException;
import jxl.biff.formula.q0;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: DVParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class o {
    public static final a A;
    public static final a B;
    public static final a C;
    public static final a D;
    public static final a E;
    private static jxl.common.b w = jxl.common.b.a(o.class);
    public static final a x;
    public static final a y;
    public static final a z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f11878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f11879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f11880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11883f;
    private boolean g;
    private boolean h;
    private String i;
    private String j;
    private String k;
    private String l;
    private jxl.biff.formula.v m;
    private String n;
    private jxl.biff.formula.v o;
    private String p;
    private int q;
    private int r;
    private int s;
    private int t;
    private boolean u;
    private boolean v;

    /* JADX INFO: compiled from: DVParser.java */
    public static class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static a[] f11884b = new a[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f11885a;

        a(int i, String str) {
            this.f11885a = i;
            new MessageFormat(str);
            a[] aVarArr = f11884b;
            a[] aVarArr2 = new a[aVarArr.length + 1];
            f11884b = aVarArr2;
            System.arraycopy(aVarArr, 0, aVarArr2, 0, aVarArr.length);
            f11884b[aVarArr.length] = this;
        }

        static a a(int i) {
            a aVar = null;
            int i2 = 0;
            while (true) {
                a[] aVarArr = f11884b;
                if (i2 >= aVarArr.length || aVar != null) {
                    break;
                }
                if (aVarArr[i2].f11885a == i) {
                    aVar = aVarArr[i2];
                }
                i2++;
            }
            return aVar;
        }

        public int b() {
            return this.f11885a;
        }
    }

    /* JADX INFO: compiled from: DVParser.java */
    public static class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static b[] f11886b = new b[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f11887a;

        b(int i, String str) {
            this.f11887a = i;
            b[] bVarArr = f11886b;
            b[] bVarArr2 = new b[bVarArr.length + 1];
            f11886b = bVarArr2;
            System.arraycopy(bVarArr, 0, bVarArr2, 0, bVarArr.length);
            f11886b[bVarArr.length] = this;
        }

        static b a(int i) {
            b bVar = null;
            int i2 = 0;
            while (true) {
                b[] bVarArr = f11886b;
                if (i2 >= bVarArr.length || bVar != null) {
                    break;
                }
                if (bVarArr[i2].f11887a == i) {
                    bVar = bVarArr[i2];
                }
                i2++;
            }
            return bVar;
        }

        public int b() {
            return this.f11887a;
        }
    }

    /* JADX INFO: compiled from: DVParser.java */
    public static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static c[] f11888b = new c[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f11889a;

        c(int i) {
            this.f11889a = i;
            c[] cVarArr = f11888b;
            c[] cVarArr2 = new c[cVarArr.length + 1];
            f11888b = cVarArr2;
            System.arraycopy(cVarArr, 0, cVarArr2, 0, cVarArr.length);
            f11888b[cVarArr.length] = this;
        }

        static c a(int i) {
            c cVar = null;
            int i2 = 0;
            while (true) {
                c[] cVarArr = f11888b;
                if (i2 >= cVarArr.length || cVar != null) {
                    break;
                }
                if (cVarArr[i2].f11889a == i) {
                    cVar = cVarArr[i2];
                }
                i2++;
            }
            return cVar;
        }

        public int b() {
            return this.f11889a;
        }
    }

    static {
        new b(0, "any");
        new b(1, "int");
        new b(2, "dec");
        new b(3, "list");
        new b(4, "date");
        new b(5, "time");
        new b(6, "strlen");
        new b(7, "form");
        new c(0);
        new c(1);
        new c(2);
        x = new a(0, "{0} <= x <= {1}");
        y = new a(1, "!({0} <= x <= {1}");
        z = new a(2, "x == {0}");
        A = new a(3, "x != {0}");
        B = new a(4, "x > {0}");
        C = new a(5, "x < {0}");
        D = new a(6, "x >= {0}");
        E = new a(7, "x <= {0}");
        new DecimalFormat("#.#");
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00de  */
    /* JADX WARN: Code duplicated, block: B:50:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:56:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0109  */
    /* JADX WARN: Code duplicated, block: B:59:0x0116  */
    /* JADX WARN: Code duplicated, block: B:62:0x016b  */
    /* JADX WARN: Code duplicated, block: B:68:0x017b A[Catch: FormulaException -> 0x01b1, TryCatch #0 {FormulaException -> 0x01b1, blocks: (B:66:0x0172, B:68:0x017b, B:70:0x0197), top: B:75:0x0172 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0197 A[Catch: FormulaException -> 0x01b1, TRY_LEAVE, TryCatch #0 {FormulaException -> 0x01b1, blocks: (B:66:0x0172, B:68:0x017b, B:70:0x0197), top: B:75:0x0172 }] */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    public o(byte[] bArr, jxl.biff.formula.t tVar, j0 j0Var, jxl.j jVar) {
        int i;
        int iC;
        int i2;
        int iC2;
        int i3;
        int iC3;
        int i4;
        int iC4;
        int i5;
        int i6;
        v vVar;
        boolean z2 = true;
        jxl.common.a.a(j0Var != null);
        this.v = false;
        int iD = d0.d(bArr[0], bArr[1], bArr[2], bArr[3]);
        this.f11878a = b.a(iD & 15);
        this.f11879b = c.a((iD & R.styleable.AppCompatTheme_tooltipForegroundColor) >> 4);
        this.f11880c = a.a((15728640 & iD) >> 20);
        this.f11881d = (iD & 128) != 0;
        this.f11882e = (iD & 256) != 0;
        this.f11883f = (iD & 512) != 0;
        this.g = (262144 & iD) != 0;
        this.h = (iD & 524288) != 0;
        int iC5 = d0.c(bArr[4], bArr[5]);
        int i7 = 7;
        if (iC5 > 0 && bArr[6] == 0) {
            this.i = h0.d(bArr, iC5, 7, jVar);
            i7 = iC5 + 3 + 4;
        } else if (iC5 > 0) {
            this.i = h0.g(bArr, iC5, 7);
            i7 = 4 + (iC5 * 2) + 3;
        }
        int iC6 = d0.c(bArr[i7], bArr[i7 + 1]);
        try {
            if (iC6 <= 0 || bArr[i7 + 2] != 0) {
                if (iC6 > 0) {
                    this.j = h0.g(bArr, iC6, i7 + 3);
                    iC6 *= 2;
                } else {
                    i = i7 + 3;
                }
                iC = d0.c(bArr[i], bArr[i + 1]);
                if (iC > 0 || bArr[i + 2] != 0) {
                    if (iC > 0) {
                        this.k = h0.g(bArr, iC, i + 3);
                        iC *= 2;
                    } else {
                        i2 = i + 3;
                    }
                    iC2 = d0.c(bArr[i2], bArr[i2 + 1]);
                    if (iC2 > 0 || bArr[i2 + 2] != 0) {
                        if (iC2 > 0) {
                            this.l = h0.g(bArr, iC2, i2 + 3);
                            iC2 *= 2;
                        } else {
                            i3 = i2 + 3;
                        }
                        iC3 = d0.c(bArr[i3], bArr[i3 + 1]);
                        i4 = i3 + 4;
                        int i8 = i4 + iC3;
                        iC4 = d0.c(bArr[i8], bArr[i8 + 1]);
                        i5 = i8 + 4;
                        int i9 = i5 + iC4 + 2;
                        this.r = d0.c(bArr[i9], bArr[i9 + 1]);
                        int i10 = i9 + 2;
                        this.t = d0.c(bArr[i10], bArr[i10 + 1]);
                        int i11 = i10 + 2;
                        this.q = d0.c(bArr[i11], bArr[i11 + 1]);
                        int i12 = i11 + 2;
                        int iC7 = d0.c(bArr[i12], bArr[i12 + 1]);
                        this.s = iC7;
                        i6 = this.r;
                        if (i6 == this.t && this.q == iC7) {
                            z2 = false;
                        }
                        this.u = z2;
                        vVar = new v(this.q, i6);
                        if (iC3 != 0) {
                            byte[] bArr2 = new byte[iC3];
                            System.arraycopy(bArr, i4, bArr2, 0, iC3);
                            jxl.biff.formula.v vVar2 = new jxl.biff.formula.v(bArr2, vVar, tVar, j0Var, jVar, q0.f11813b);
                            this.m = vVar2;
                            vVar2.c();
                        }
                        if (iC4 != 0) {
                            byte[] bArr3 = new byte[iC4];
                            System.arraycopy(bArr, i5, bArr3, 0, iC4);
                            jxl.biff.formula.v vVar3 = new jxl.biff.formula.v(bArr3, vVar, tVar, j0Var, jVar, q0.f11813b);
                            this.o = vVar3;
                            vVar3.c();
                            return;
                        }
                        return;
                    }
                    this.l = h0.d(bArr, iC2, i2 + 3, jVar);
                    i3 = i2 + iC2 + 3;
                    iC3 = d0.c(bArr[i3], bArr[i3 + 1]);
                    i4 = i3 + 4;
                    int i13 = i4 + iC3;
                    iC4 = d0.c(bArr[i13], bArr[i13 + 1]);
                    i5 = i13 + 4;
                    int i14 = i5 + iC4 + 2;
                    this.r = d0.c(bArr[i14], bArr[i14 + 1]);
                    int i15 = i14 + 2;
                    this.t = d0.c(bArr[i15], bArr[i15 + 1]);
                    int i16 = i15 + 2;
                    this.q = d0.c(bArr[i16], bArr[i16 + 1]);
                    int i17 = i16 + 2;
                    int iC8 = d0.c(bArr[i17], bArr[i17 + 1]);
                    this.s = iC8;
                    i6 = this.r;
                    if (i6 == this.t) {
                        z2 = false;
                    }
                    this.u = z2;
                    vVar = new v(this.q, i6);
                    if (iC3 != 0) {
                        byte[] bArr4 = new byte[iC3];
                        System.arraycopy(bArr, i4, bArr4, 0, iC3);
                        jxl.biff.formula.v vVar4 = new jxl.biff.formula.v(bArr4, vVar, tVar, j0Var, jVar, q0.f11813b);
                        this.m = vVar4;
                        vVar4.c();
                    }
                    if (iC4 != 0) {
                        byte[] bArr5 = new byte[iC4];
                        System.arraycopy(bArr, i5, bArr5, 0, iC4);
                        jxl.biff.formula.v vVar5 = new jxl.biff.formula.v(bArr5, vVar, tVar, j0Var, jVar, q0.f11813b);
                        this.o = vVar5;
                        vVar5.c();
                        return;
                    }
                    return;
                }
                this.k = h0.d(bArr, iC, i + 3, jVar);
                i2 = i + iC + 3;
                iC2 = d0.c(bArr[i2], bArr[i2 + 1]);
                if (iC2 > 0) {
                    if (iC2 > 0) {
                        this.l = h0.g(bArr, iC2, i2 + 3);
                        iC2 *= 2;
                        i3 = i2 + iC2 + 3;
                    } else {
                        i3 = i2 + 3;
                    }
                } else if (iC2 > 0) {
                    this.l = h0.g(bArr, iC2, i2 + 3);
                    iC2 *= 2;
                    i3 = i2 + iC2 + 3;
                } else {
                    i3 = i2 + 3;
                }
                iC3 = d0.c(bArr[i3], bArr[i3 + 1]);
                i4 = i3 + 4;
                int i18 = i4 + iC3;
                iC4 = d0.c(bArr[i18], bArr[i18 + 1]);
                i5 = i18 + 4;
                int i19 = i5 + iC4 + 2;
                this.r = d0.c(bArr[i19], bArr[i19 + 1]);
                int i110 = i19 + 2;
                this.t = d0.c(bArr[i110], bArr[i110 + 1]);
                int i111 = i110 + 2;
                this.q = d0.c(bArr[i111], bArr[i111 + 1]);
                int i112 = i111 + 2;
                int iC9 = d0.c(bArr[i112], bArr[i112 + 1]);
                this.s = iC9;
                i6 = this.r;
                if (i6 == this.t) {
                    z2 = false;
                }
                this.u = z2;
                vVar = new v(this.q, i6);
                if (iC3 != 0) {
                    byte[] bArr6 = new byte[iC3];
                    System.arraycopy(bArr, i4, bArr6, 0, iC3);
                    jxl.biff.formula.v vVar6 = new jxl.biff.formula.v(bArr6, vVar, tVar, j0Var, jVar, q0.f11813b);
                    this.m = vVar6;
                    vVar6.c();
                }
                if (iC4 != 0) {
                    byte[] bArr7 = new byte[iC4];
                    System.arraycopy(bArr, i5, bArr7, 0, iC4);
                    jxl.biff.formula.v vVar7 = new jxl.biff.formula.v(bArr7, vVar, tVar, j0Var, jVar, q0.f11813b);
                    this.o = vVar7;
                    vVar7.c();
                    return;
                }
                return;
            }
            this.j = h0.d(bArr, iC6, i7 + 3, jVar);
            vVar = new v(this.q, i6);
            if (iC3 != 0) {
                byte[] bArr8 = new byte[iC3];
                System.arraycopy(bArr, i4, bArr8, 0, iC3);
                jxl.biff.formula.v vVar8 = new jxl.biff.formula.v(bArr8, vVar, tVar, j0Var, jVar, q0.f11813b);
                this.m = vVar8;
                vVar8.c();
            }
            if (iC4 != 0) {
                byte[] bArr9 = new byte[iC4];
                System.arraycopy(bArr, i5, bArr9, 0, iC4);
                jxl.biff.formula.v vVar9 = new jxl.biff.formula.v(bArr9, vVar, tVar, j0Var, jVar, q0.f11813b);
                this.o = vVar9;
                vVar9.c();
                return;
            }
            return;
        } catch (FormulaException e2) {
            w.e(e2.getMessage() + " for cells " + i.a(this.q, this.r) + "-" + i.a(this.s, this.t));
            return;
        }
        i = i7 + iC6 + 3;
        iC = d0.c(bArr[i], bArr[i + 1]);
        if (iC > 0) {
            if (iC > 0) {
                this.k = h0.g(bArr, iC, i + 3);
                iC *= 2;
                i2 = i + iC + 3;
            } else {
                i2 = i + 3;
            }
        } else if (iC > 0) {
            this.k = h0.g(bArr, iC, i + 3);
            iC *= 2;
            i2 = i + iC + 3;
        } else {
            i2 = i + 3;
        }
        iC2 = d0.c(bArr[i2], bArr[i2 + 1]);
        if (iC2 > 0) {
            if (iC2 > 0) {
                this.l = h0.g(bArr, iC2, i2 + 3);
                iC2 *= 2;
                i3 = i2 + iC2 + 3;
            } else {
                i3 = i2 + 3;
            }
        } else if (iC2 > 0) {
            this.l = h0.g(bArr, iC2, i2 + 3);
            iC2 *= 2;
            i3 = i2 + iC2 + 3;
        } else {
            i3 = i2 + 3;
        }
        iC3 = d0.c(bArr[i3], bArr[i3 + 1]);
        i4 = i3 + 4;
        int i113 = i4 + iC3;
        iC4 = d0.c(bArr[i113], bArr[i113 + 1]);
        i5 = i113 + 4;
        int i114 = i5 + iC4 + 2;
        this.r = d0.c(bArr[i114], bArr[i114 + 1]);
        int i115 = i114 + 2;
        this.t = d0.c(bArr[i115], bArr[i115 + 1]);
        int i116 = i115 + 2;
        this.q = d0.c(bArr[i116], bArr[i116 + 1]);
        int i117 = i116 + 2;
        int iC10 = d0.c(bArr[i117], bArr[i117 + 1]);
        this.s = iC10;
        i6 = this.r;
        if (i6 == this.t) {
            z2 = false;
        }
        this.u = z2;
    }

    public boolean a() {
        return this.v;
    }

    public boolean b() {
        return this.u;
    }

    public byte[] c() {
        jxl.biff.formula.v vVar = this.m;
        byte[] bArrA = vVar != null ? vVar.a() : new byte[0];
        jxl.biff.formula.v vVar2 = this.o;
        byte[] bArrA2 = vVar2 != null ? vVar2.a() : new byte[0];
        byte[] bArr = new byte[(this.i.length() * 2) + 4 + 3 + (this.j.length() * 2) + 3 + (this.k.length() * 2) + 3 + (this.l.length() * 2) + 3 + bArrA.length + 2 + bArrA2.length + 2 + 4 + 10];
        int iB = this.f11878a.b() | 0 | (this.f11879b.b() << 4) | (this.f11880c.b() << 20);
        if (this.f11881d) {
            iB |= 128;
        }
        if (this.f11882e) {
            iB |= 256;
        }
        if (this.f11883f) {
            iB |= 512;
        }
        if (this.g) {
            iB |= 262144;
        }
        if (this.h) {
            iB |= 524288;
        }
        d0.a(iB, bArr, 0);
        d0.f(this.i.length(), bArr, 4);
        bArr[6] = 1;
        h0.e(this.i, bArr, 7);
        int length = 7 + (this.i.length() * 2);
        d0.f(this.j.length(), bArr, length);
        int i = length + 2;
        bArr[i] = 1;
        int i2 = i + 1;
        h0.e(this.j, bArr, i2);
        int length2 = i2 + (this.j.length() * 2);
        d0.f(this.k.length(), bArr, length2);
        int i3 = length2 + 2;
        bArr[i3] = 1;
        int i4 = i3 + 1;
        h0.e(this.k, bArr, i4);
        int length3 = i4 + (this.k.length() * 2);
        d0.f(this.l.length(), bArr, length3);
        int i5 = length3 + 2;
        bArr[i5] = 1;
        int i6 = i5 + 1;
        h0.e(this.l, bArr, i6);
        int length4 = i6 + (this.l.length() * 2);
        d0.f(bArrA.length, bArr, length4);
        int i7 = length4 + 4;
        System.arraycopy(bArrA, 0, bArr, i7, bArrA.length);
        int length5 = i7 + bArrA.length;
        d0.f(bArrA2.length, bArr, length5);
        int i8 = length5 + 4;
        System.arraycopy(bArrA2, 0, bArr, i8, bArrA2.length);
        int length6 = i8 + bArrA2.length;
        d0.f(1, bArr, length6);
        int i9 = length6 + 2;
        d0.f(this.r, bArr, i9);
        int i10 = i9 + 2;
        d0.f(this.t, bArr, i10);
        int i11 = i10 + 2;
        d0.f(this.q, bArr, i11);
        d0.f(this.s, bArr, i11 + 2);
        return bArr;
    }

    public int d() {
        return this.q;
    }

    public int e() {
        return this.r;
    }

    public int f() {
        return this.s;
    }

    public int g() {
        return this.t;
    }

    public void h(int i, int i2, jxl.biff.formula.t tVar, j0 j0Var, jxl.j jVar) throws FormulaException {
        if (this.u) {
            return;
        }
        this.r = i2;
        this.t = i2;
        this.q = i;
        this.s = i;
        jxl.biff.formula.v vVar = new jxl.biff.formula.v(this.n, tVar, j0Var, jVar, q0.f11813b);
        this.m = vVar;
        vVar.c();
        if (this.p != null) {
            jxl.biff.formula.v vVar2 = new jxl.biff.formula.v(this.p, tVar, j0Var, jVar, q0.f11813b);
            this.o = vVar2;
            vVar2.c();
        }
    }

    public o(o oVar) {
        this.v = true;
        this.f11878a = oVar.f11878a;
        this.f11879b = oVar.f11879b;
        this.f11880c = oVar.f11880c;
        this.f11881d = oVar.f11881d;
        this.f11882e = oVar.f11882e;
        this.f11883f = oVar.f11883f;
        this.g = oVar.g;
        this.h = oVar.h;
        this.i = oVar.i;
        this.k = oVar.k;
        this.j = oVar.j;
        this.l = oVar.l;
        this.u = oVar.u;
        this.r = oVar.r;
        this.t = oVar.t;
        this.q = oVar.q;
        this.s = oVar.s;
        String str = oVar.n;
        if (str != null) {
            this.n = str;
            this.p = oVar.p;
            return;
        }
        try {
            this.n = oVar.m.b();
            jxl.biff.formula.v vVar = oVar.o;
            this.p = vVar != null ? vVar.b() : null;
        } catch (FormulaException e2) {
            w.e("Cannot parse validation formula:  " + e2.getMessage());
        }
    }
}
