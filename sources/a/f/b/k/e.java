package a.f.b.k;

import a.f.b.k.m.n;
import a.f.b.k.m.p;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: ConstraintWidget.java */
/* JADX INFO: loaded from: classes.dex */
public class e {
    public static float o0 = 0.5f;
    private boolean B;
    public d F;
    public d G;
    public d H;
    public d I;
    public d J;
    d K;
    d L;
    public d M;
    public d[] N;
    protected ArrayList<d> O;
    private boolean[] P;
    public b[] Q;
    public e R;
    int S;
    int T;
    public float U;
    protected int V;
    protected int W;
    protected int X;
    int Y;
    protected int Z;
    protected int a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a.f.b.k.m.c f245b;
    float b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a.f.b.k.m.c f246c;
    float c0;
    private Object d0;
    private int e0;
    private String f0;
    private String g0;
    int h0;
    int i0;
    public float[] j0;
    protected e[] k0;
    protected e[] l0;
    public int m0;
    public int n0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f244a = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a.f.b.k.m.l f247d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n f248e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean[] f249f = {true, true};
    private boolean g = true;
    private boolean h = false;
    private boolean i = true;
    private boolean j = false;
    private boolean k = false;
    public int l = -1;
    public int m = -1;
    public int n = 0;
    public int o = 0;
    public int[] p = new int[2];
    public int q = 0;
    public int r = 0;
    public float s = 1.0f;
    public int t = 0;
    public int u = 0;
    public float v = 1.0f;
    int w = -1;
    float x = 1.0f;
    private int[] y = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    private float z = 0.0f;
    private boolean A = false;
    private boolean C = false;
    private int D = 0;
    private int E = 0;

    /* JADX INFO: compiled from: ConstraintWidget.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f251b;

        static {
            int[] iArr = new int[b.values().length];
            f251b = iArr;
            try {
                iArr[b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f251b[b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f251b[b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f251b[b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[d.b.values().length];
            f250a = iArr2;
            try {
                iArr2[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f250a[d.b.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f250a[d.b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f250a[d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f250a[d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f250a[d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f250a[d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f250a[d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f250a[d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* JADX INFO: compiled from: ConstraintWidget.java */
    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public e() {
        d dVar = new d(this, d.b.LEFT);
        this.F = dVar;
        d dVar2 = new d(this, d.b.TOP);
        this.G = dVar2;
        d dVar3 = new d(this, d.b.RIGHT);
        this.H = dVar3;
        d dVar4 = new d(this, d.b.BOTTOM);
        this.I = dVar4;
        d dVar5 = new d(this, d.b.BASELINE);
        this.J = dVar5;
        this.K = new d(this, d.b.CENTER_X);
        this.L = new d(this, d.b.CENTER_Y);
        d dVar6 = new d(this, d.b.CENTER);
        this.M = dVar6;
        this.N = new d[]{dVar, dVar3, dVar2, dVar4, dVar5, dVar6};
        this.O = new ArrayList<>();
        this.P = new boolean[2];
        b bVar = b.FIXED;
        this.Q = new b[]{bVar, bVar};
        this.R = null;
        this.S = 0;
        this.T = 0;
        this.U = 0.0f;
        this.V = -1;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        float f2 = o0;
        this.b0 = f2;
        this.c0 = f2;
        this.e0 = 0;
        this.f0 = null;
        this.g0 = null;
        this.h0 = 0;
        this.i0 = 0;
        this.j0 = new float[]{-1.0f, -1.0f};
        this.k0 = new e[]{null, null};
        this.l0 = new e[]{null, null};
        this.m0 = -1;
        this.n0 = -1;
        d();
    }

    private boolean Y(int i) {
        int i2 = i * 2;
        d[] dVarArr = this.N;
        if (dVarArr[i2].f241f != null && dVarArr[i2].f241f.f241f != dVarArr[i2]) {
            int i3 = i2 + 1;
            if (dVarArr[i3].f241f != null && dVarArr[i3].f241f.f241f == dVarArr[i3]) {
                return true;
            }
        }
        return false;
    }

    private void d() {
        this.O.add(this.F);
        this.O.add(this.G);
        this.O.add(this.H);
        this.O.add(this.I);
        this.O.add(this.K);
        this.O.add(this.L);
        this.O.add(this.M);
        this.O.add(this.J);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x018f  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:105:0x01e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:215:0x039c  */
    /* JADX WARN: Code duplicated, block: B:217:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:223:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:225:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:232:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:240:0x040d  */
    /* JADX WARN: Code duplicated, block: B:242:0x0423  */
    /* JADX WARN: Code duplicated, block: B:250:0x0436  */
    /* JADX WARN: Code duplicated, block: B:252:0x043c  */
    /* JADX WARN: Code duplicated, block: B:274:0x046a  */
    /* JADX WARN: Code duplicated, block: B:276:0x046e  */
    /* JADX WARN: Code duplicated, block: B:284:0x048c  */
    /* JADX WARN: Code duplicated, block: B:286:0x0490  */
    /* JADX WARN: Code duplicated, block: B:287:0x0495  */
    /* JADX WARN: Code duplicated, block: B:289:0x0498  */
    /* JADX WARN: Code duplicated, block: B:299:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    /* JADX WARN: Code duplicated, block: B:30:0x0088  */
    /* JADX WARN: Code duplicated, block: B:321:0x04ef A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:323:0x04fd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x008c  */
    /* JADX WARN: Code duplicated, block: B:342:0x0532  */
    /* JADX WARN: Code duplicated, block: B:354:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x009a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00db  */
    /* JADX WARN: Code duplicated, block: B:61:0x0102  */
    /* JADX WARN: Code duplicated, block: B:63:0x0105  */
    /* JADX WARN: Code duplicated, block: B:64:0x0107  */
    /* JADX WARN: Code duplicated, block: B:66:0x010a  */
    /* JADX WARN: Code duplicated, block: B:67:0x010c  */
    /* JADX WARN: Code duplicated, block: B:69:0x010f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0115  */
    /* JADX WARN: Code duplicated, block: B:75:0x0120  */
    /* JADX WARN: Code duplicated, block: B:76:0x0122  */
    /* JADX WARN: Code duplicated, block: B:79:0x0127  */
    /* JADX WARN: Code duplicated, block: B:81:0x012a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0130  */
    /* JADX WARN: Code duplicated, block: B:84:0x0137  */
    /* JADX WARN: Code duplicated, block: B:87:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x013e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0142 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0144  */
    /* JADX WARN: Code duplicated, block: B:91:0x014c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0162  */
    /* JADX WARN: Code duplicated, block: B:95:0x0165  */
    /* JADX WARN: Code duplicated, block: B:97:0x016d  */
    private void i(a.f.b.d dVar, boolean z, boolean z2, boolean z3, boolean z4, a.f.b.i iVar, a.f.b.i iVar2, b bVar, boolean z5, d dVar2, d dVar3, int i, int i2, int i3, int i4, float f2, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i5, int i6, int i7, int i8, float f3, boolean z11) {
        int i9;
        boolean z12;
        int iMin;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z13;
        int i14;
        d.b bVarJ;
        d.b bVar2;
        a.f.b.i iVarQ;
        a.f.b.i iVarQ2;
        boolean z14;
        int i15;
        char c2;
        boolean z15;
        d dVar4;
        int i16;
        boolean z16;
        boolean z17;
        boolean z18;
        int i17;
        int i18;
        boolean z19;
        a.f.b.i iVar3;
        e eVar;
        int i19;
        boolean z20;
        a.f.b.i iVar4;
        int iMin2;
        int i20;
        int iE;
        int iE2;
        e eVar2;
        int i21;
        boolean z21;
        int i22;
        int i23;
        int i24;
        boolean z22;
        e eVar3;
        e eVar4;
        int i25 = i8;
        a.f.b.i iVarQ3 = dVar.q(dVar2);
        a.f.b.i iVarQ4 = dVar.q(dVar3);
        a.f.b.i iVarQ5 = dVar.q(dVar2.i());
        a.f.b.i iVarQ6 = dVar.q(dVar3.i());
        if (a.f.b.d.w() != null) {
            a.f.b.d.w().w++;
        }
        boolean zN = dVar2.n();
        boolean zN2 = dVar3.n();
        boolean zN3 = this.M.n();
        int i26 = zN2 ? (zN ? 1 : 0) + 1 : zN ? 1 : 0;
        if (zN3) {
            i26++;
        }
        int i27 = z6 ? 3 : i5;
        int i28 = a.f251b[bVar.ordinal()];
        if (i28 != 1 && i28 != 2 && i28 != 3 && i28 == 4) {
            i9 = i27;
            z12 = i9 != 4;
            if (this.e0 == 8) {
                iMin = 0;
                z12 = false;
            } else {
                iMin = i2;
            }
            if (!z11) {
                if (zN && !zN2 && !zN3) {
                    dVar.f(iVarQ3, i);
                } else if (!zN && !zN2) {
                    dVar.e(iVarQ3, iVarQ5, dVar2.e(), 8);
                }
            }
            if (z12) {
                if (z5) {
                    dVar.e(iVarQ4, iVarQ3, 0, 3);
                    if (i3 > 0) {
                        dVar.h(iVarQ4, iVarQ3, i3, 8);
                    }
                    if (i4 < Integer.MAX_VALUE) {
                        dVar.j(iVarQ4, iVarQ3, i4, 8);
                    }
                } else {
                    dVar.e(iVarQ4, iVarQ3, iMin, 8);
                }
                z13 = z12;
                i14 = i7;
            } else {
                if (i26 != 2 || z6 || (i9 != 1 && i9 != 0)) {
                    if (i7 == -2) {
                        i10 = iMin;
                    } else {
                        i10 = i7;
                    }
                    if (i25 == -2) {
                        i11 = iMin;
                    } else {
                        i11 = i25;
                    }
                    if (iMin > 0 && i9 != 1) {
                        iMin = 0;
                    }
                    if (i10 > 0) {
                        dVar.h(iVarQ4, iVarQ3, i10, 8);
                        iMin = Math.max(iMin, i10);
                    }
                    if (i11 > 0) {
                        if (z2 || i9 != 1) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            i12 = 8;
                            dVar.j(iVarQ4, iVarQ3, i11, 8);
                        } else {
                            i12 = 8;
                        }
                        iMin = Math.min(iMin, i11);
                    } else {
                        i12 = 8;
                    }
                    if (i9 == 1) {
                        if (z2) {
                            dVar.e(iVarQ4, iVarQ3, iMin, i12);
                        } else if (z8) {
                            dVar.e(iVarQ4, iVarQ3, iMin, 5);
                            dVar.j(iVarQ4, iVarQ3, iMin, i12);
                        } else {
                            dVar.e(iVarQ4, iVarQ3, iMin, 5);
                            dVar.j(iVarQ4, iVarQ3, iMin, i12);
                        }
                        i25 = i11;
                        z13 = z12;
                        i14 = i10;
                    } else if (i9 == 2) {
                        bVarJ = dVar2.j();
                        bVar2 = d.b.TOP;
                        if (bVarJ != bVar2 || dVar2.j() == d.b.BOTTOM) {
                            iVarQ = dVar.q(this.R.m(bVar2));
                            iVarQ2 = dVar.q(this.R.m(d.b.BOTTOM));
                        } else {
                            iVarQ = dVar.q(this.R.m(d.b.LEFT));
                            iVarQ2 = dVar.q(this.R.m(d.b.RIGHT));
                        }
                        a.f.b.i iVar5 = iVarQ2;
                        a.f.b.b bVarR = dVar.r();
                        int i29 = i11;
                        int i30 = i10;
                        iVarQ6 = iVarQ6;
                        iVarQ5 = iVarQ5;
                        i13 = i26 == true ? 1 : 0;
                        iVarQ4 = iVarQ4;
                        bVarR.k(iVarQ4, iVarQ3, iVar5, iVarQ, f3);
                        dVar.d(bVarR);
                        z4 = z4;
                        i25 = i29;
                        i14 = i30;
                        z13 = false;
                    } else {
                        int i31 = i11;
                        iVarQ5 = iVarQ5;
                        iVarQ4 = iVarQ4;
                        int i32 = i10;
                        iVarQ6 = iVarQ6;
                        i13 = i26;
                        i25 = i31;
                        z13 = z12;
                        z4 = true;
                        i14 = i32;
                    }
                    if (z11 || z8) {
                        i15 = 0;
                        c2 = 2;
                        if (i13 >= c2 && z2 && z4) {
                            dVar.h(iVarQ3, iVar, i15, 8);
                            boolean z23 = z || this.J.f241f == null;
                            if (z || (dVar4 = this.J.f241f) == null) {
                                z15 = z23;
                            } else {
                                e eVar5 = dVar4.f239d;
                                if (eVar5.U != 0.0f) {
                                    b[] bVarArr = eVar5.Q;
                                    b bVar3 = bVarArr[i15];
                                    b bVar4 = b.MATCH_CONSTRAINT;
                                    if (bVar3 == bVar4 && bVarArr[1] == bVar4) {
                                        z15 = true;
                                    } else {
                                        z15 = false;
                                    }
                                } else {
                                    z15 = false;
                                }
                            }
                            if (z15) {
                                dVar.h(iVar2, iVarQ4, i15, 8);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if ((zN || zN2 || zN3) && (!zN || zN2)) {
                        if (!zN && zN2) {
                            dVar.e(iVarQ4, iVarQ6, -dVar3.e(), 8);
                            if (z2) {
                                if (this.h && iVarQ3.g && (eVar3 = this.R) != null) {
                                    f fVar = (f) eVar3;
                                    if (z) {
                                        fVar.i1(dVar2);
                                    } else {
                                        fVar.n1(dVar2);
                                    }
                                } else {
                                    dVar.h(iVarQ3, iVar, 0, 5);
                                }
                            }
                        } else if (zN && zN2) {
                            e eVar6 = dVar2.f241f.f239d;
                            e eVar7 = dVar3.f241f.f239d;
                            e eVarI = I();
                            int i33 = 6;
                            if (z13) {
                                if (i9 == 0) {
                                    if (i25 != 0 || i14 != 0) {
                                        z16 = true;
                                        z22 = false;
                                        z17 = true;
                                        i18 = 5;
                                        i17 = 5;
                                    } else if (iVarQ5.g && iVarQ6.g) {
                                        dVar.e(iVarQ3, iVarQ5, dVar2.e(), 8);
                                        dVar.e(iVarQ4, iVarQ6, -dVar3.e(), 8);
                                        return;
                                    } else {
                                        z16 = false;
                                        z22 = true;
                                        z17 = false;
                                        i18 = 8;
                                        i17 = 8;
                                    }
                                    if ((eVar6 instanceof a.f.b.k.a) || (eVar7 instanceof a.f.b.k.a)) {
                                        i17 = 4;
                                    }
                                    z18 = z22;
                                    i9 = i9;
                                    i16 = 6;
                                } else {
                                    if (i9 == 1) {
                                        iVar2 = iVar2;
                                        i9 = i9;
                                        i16 = 6;
                                        z16 = true;
                                        z17 = true;
                                        z18 = false;
                                        i17 = 4;
                                    } else if (i9 == 3) {
                                        i9 = i9;
                                        if (this.w == -1) {
                                            if (z9) {
                                                iVar2 = iVar2;
                                                i16 = z2 ? 5 : 4;
                                            } else {
                                                iVar2 = iVar2;
                                                i16 = 8;
                                            }
                                            z16 = true;
                                            z17 = true;
                                            z18 = true;
                                            i17 = 5;
                                        } else if (z6) {
                                            if (i6 == 2 || i6 == 1) {
                                                i23 = 5;
                                                i24 = 4;
                                            } else {
                                                i23 = 8;
                                                i24 = 5;
                                            }
                                            iVar2 = iVar2;
                                            i18 = i23;
                                            i17 = i24;
                                            i16 = 6;
                                            z16 = true;
                                            z17 = true;
                                            z18 = true;
                                        } else {
                                            if (i25 > 0) {
                                                iVar2 = iVar2;
                                                i16 = 6;
                                                z16 = true;
                                                z17 = true;
                                                z18 = true;
                                                i17 = 5;
                                            } else if (i25 != 0 || i14 != 0) {
                                                iVar2 = iVar2;
                                                i16 = 6;
                                                z16 = true;
                                                z17 = true;
                                                z18 = true;
                                                i17 = 4;
                                            } else if (z9) {
                                                iVar2 = iVar2;
                                                i18 = (eVar6 == eVarI || eVar7 == eVarI) ? 5 : 4;
                                                i16 = 6;
                                                z16 = true;
                                                z17 = true;
                                                z18 = true;
                                                i17 = 4;
                                            } else {
                                                iVar2 = iVar2;
                                                i16 = 6;
                                                z16 = true;
                                                z17 = true;
                                                z18 = true;
                                                i17 = 8;
                                            }
                                            i18 = 5;
                                        }
                                    } else {
                                        i16 = 6;
                                        z16 = false;
                                        z17 = false;
                                    }
                                    i18 = 8;
                                }
                                if (z17 || iVarQ5 != iVarQ6 || eVar6 == eVarI) {
                                    z19 = true;
                                } else {
                                    z17 = false;
                                    z19 = false;
                                }
                                if (z16) {
                                    if (z13 && !z7 && !z9 && iVarQ5 == iVar && iVarQ6 == iVar2) {
                                        z20 = false;
                                        i22 = 8;
                                        z21 = false;
                                        i19 = 8;
                                    } else {
                                        i19 = i18;
                                        z21 = z19;
                                        z20 = z2;
                                        i22 = i16;
                                    }
                                    iVar3 = iVarQ4;
                                    eVar = eVarI;
                                    dVar.c(iVarQ3, iVarQ5, dVar2.e(), f2, iVarQ6, iVar3, dVar3.e(), i22);
                                    z19 = z21;
                                } else {
                                    iVar3 = iVarQ4;
                                    eVar = eVarI;
                                    i19 = i18;
                                    z20 = z2;
                                }
                                if (this.e0 != 8 && !dVar3.l()) {
                                    return;
                                }
                                if (z17) {
                                    if (z20 || iVarQ5 == iVarQ6 || z13 || !((eVar6 instanceof a.f.b.k.a) || (eVar7 instanceof a.f.b.k.a))) {
                                        i21 = i19;
                                    } else {
                                        i21 = 6;
                                    }
                                    dVar.h(iVarQ3, iVarQ5, dVar2.e(), i21);
                                    iVar4 = iVar3;
                                    dVar.j(iVar4, iVarQ6, -dVar3.e(), i21);
                                    i19 = i21;
                                } else {
                                    iVar4 = iVar3;
                                }
                                if (z20 || !z10 || (eVar6 instanceof a.f.b.k.a) || (eVar7 instanceof a.f.b.k.a)) {
                                    iMin2 = i17;
                                    i20 = i19;
                                } else {
                                    iMin2 = 6;
                                    i20 = 6;
                                    z19 = true;
                                }
                                if (z19) {
                                    if (z18 || (z9 && !z3)) {
                                        eVar2 = eVar;
                                    } else {
                                        eVar2 = eVar;
                                        if (eVar6 != eVar2 && eVar7 != eVar2) {
                                            i33 = iMin2;
                                        }
                                        if ((eVar6 instanceof g) || (eVar7 instanceof g)) {
                                            i33 = 5;
                                        }
                                        if ((eVar6 instanceof a.f.b.k.a) || (eVar7 instanceof a.f.b.k.a)) {
                                            i33 = 5;
                                        }
                                        iMin2 = Math.max(z9 ? 5 : i33, iMin2);
                                    }
                                    if (z20) {
                                        iMin2 = Math.min(i20, iMin2);
                                        if (z6 && !z9 && (eVar6 == eVar2 || eVar7 == eVar2)) {
                                            iMin2 = 4;
                                        }
                                    }
                                    dVar.e(iVarQ3, iVarQ5, dVar2.e(), iMin2);
                                    dVar.e(iVar4, iVarQ6, -dVar3.e(), iMin2);
                                }
                                if (z20) {
                                    if (iVar == iVarQ5) {
                                        iE2 = dVar2.e();
                                    } else {
                                        iE2 = 0;
                                    }
                                    if (iVarQ5 != iVar) {
                                        dVar.h(iVarQ3, iVar, iE2, 5);
                                    }
                                }
                                if (z20 || !z13 || i3 != 0 || i14 != 0) {
                                    iE = 0;
                                } else if (z13 && i9 == 3) {
                                    iE = 0;
                                    dVar.h(iVar4, iVarQ3, 0, 8);
                                } else {
                                    iE = 0;
                                    dVar.h(iVar4, iVarQ3, 0, 5);
                                }
                            } else {
                                if (iVarQ5.g && iVarQ6.g) {
                                    dVar.c(iVarQ3, iVarQ5, dVar2.e(), f2, iVarQ6, iVarQ4, dVar3.e(), 8);
                                    if (z2 && z4) {
                                        int iE3 = dVar3.f241f != null ? dVar3.e() : 0;
                                        if (iVarQ6 != iVar2) {
                                            dVar.h(iVar2, iVarQ4, iE3, 5);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                i16 = 6;
                                z16 = true;
                                z17 = true;
                            }
                            z18 = false;
                            i17 = 4;
                            i18 = 5;
                            if (z17) {
                                z19 = true;
                            } else {
                                z19 = true;
                            }
                            if (z16) {
                                if (z13) {
                                    i19 = i18;
                                    z21 = z19;
                                    z20 = z2;
                                    i22 = i16;
                                } else {
                                    i19 = i18;
                                    z21 = z19;
                                    z20 = z2;
                                    i22 = i16;
                                }
                                iVar3 = iVarQ4;
                                eVar = eVarI;
                                dVar.c(iVarQ3, iVarQ5, dVar2.e(), f2, iVarQ6, iVar3, dVar3.e(), i22);
                                z19 = z21;
                            } else {
                                iVar3 = iVarQ4;
                                eVar = eVarI;
                                i19 = i18;
                                z20 = z2;
                            }
                            if (this.e0 != 8) {
                            }
                            if (z17) {
                                if (z20) {
                                    i21 = i19;
                                } else {
                                    i21 = i19;
                                }
                                dVar.h(iVarQ3, iVarQ5, dVar2.e(), i21);
                                iVar4 = iVar3;
                                dVar.j(iVar4, iVarQ6, -dVar3.e(), i21);
                                i19 = i21;
                            } else {
                                iVar4 = iVar3;
                            }
                            if (z20) {
                                iMin2 = i17;
                                i20 = i19;
                            } else {
                                iMin2 = i17;
                                i20 = i19;
                            }
                            if (z19) {
                                if (z18) {
                                    eVar2 = eVar;
                                } else {
                                    eVar2 = eVar;
                                }
                                if (z20) {
                                    iMin2 = Math.min(i20, iMin2);
                                    if (z6) {
                                        iMin2 = 4;
                                    }
                                }
                                dVar.e(iVarQ3, iVarQ5, dVar2.e(), iMin2);
                                dVar.e(iVar4, iVarQ6, -dVar3.e(), iMin2);
                            }
                            if (z20) {
                                if (iVar == iVarQ5) {
                                    iE2 = dVar2.e();
                                } else {
                                    iE2 = 0;
                                }
                                if (iVarQ5 != iVar) {
                                    dVar.h(iVarQ3, iVar, iE2, 5);
                                }
                            }
                            if (z20) {
                                iE = 0;
                            } else {
                                iE = 0;
                            }
                        }
                        iVar4 = iVarQ4;
                        z4 = z4;
                        iE = 0;
                        z20 = z2;
                    } else {
                        iVar4 = iVarQ4;
                        z4 = z4;
                        iE = 0;
                        z20 = z2;
                    }
                    if (z20 && z4) {
                        if (dVar3.f241f != null) {
                            iE = dVar3.e();
                        }
                        if (iVarQ6 != iVar2) {
                            if (!this.h || !iVar4.g || (eVar4 = this.R) == null) {
                                dVar.h(iVar2, iVar4, iE, 5);
                                return;
                            }
                            f fVar2 = (f) eVar4;
                            if (z) {
                                fVar2.h1(dVar3);
                                return;
                            } else {
                                fVar2.m1(dVar3);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                int iMax = Math.max(i7, iMin);
                if (i25 > 0) {
                    iMax = Math.min(i25, iMax);
                }
                dVar.e(iVarQ4, iVarQ3, iMax, 8);
                i14 = i7;
                z13 = false;
            }
            i13 = i26;
            if (z11) {
                i15 = 0;
                c2 = 2;
            } else {
                i15 = 0;
                c2 = 2;
            }
            if (i13 >= c2) {
            }
        }
        i9 = i27;
        if (this.e0 == 8) {
            iMin = 0;
            z12 = false;
        } else {
            iMin = i2;
        }
        if (!z11) {
            if (zN) {
                if (!zN) {
                }
            } else if (!zN) {
            }
        }
        if (z12) {
            if (i26 != 2) {
                if (i7 == -2) {
                    i10 = iMin;
                } else {
                    i10 = i7;
                }
                if (i25 == -2) {
                    i11 = iMin;
                } else {
                    i11 = i25;
                }
                if (iMin > 0) {
                    iMin = 0;
                }
                if (i10 > 0) {
                    dVar.h(iVarQ4, iVarQ3, i10, 8);
                    iMin = Math.max(iMin, i10);
                }
                if (i11 > 0) {
                    if (z2) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    if (z14) {
                        i12 = 8;
                        dVar.j(iVarQ4, iVarQ3, i11, 8);
                    } else {
                        i12 = 8;
                    }
                    iMin = Math.min(iMin, i11);
                } else {
                    i12 = 8;
                }
                if (i9 == 1) {
                    if (z2) {
                        dVar.e(iVarQ4, iVarQ3, iMin, i12);
                    } else if (z8) {
                        dVar.e(iVarQ4, iVarQ3, iMin, 5);
                        dVar.j(iVarQ4, iVarQ3, iMin, i12);
                    } else {
                        dVar.e(iVarQ4, iVarQ3, iMin, 5);
                        dVar.j(iVarQ4, iVarQ3, iMin, i12);
                    }
                    i25 = i11;
                    z13 = z12;
                    i14 = i10;
                } else if (i9 == 2) {
                    bVarJ = dVar2.j();
                    bVar2 = d.b.TOP;
                    if (bVarJ != bVar2) {
                        iVarQ = dVar.q(this.R.m(bVar2));
                        iVarQ2 = dVar.q(this.R.m(d.b.BOTTOM));
                    } else {
                        iVarQ = dVar.q(this.R.m(bVar2));
                        iVarQ2 = dVar.q(this.R.m(d.b.BOTTOM));
                    }
                    a.f.b.i iVar6 = iVarQ2;
                    a.f.b.b bVarR2 = dVar.r();
                    int i210 = i11;
                    int i34 = i10;
                    iVarQ6 = iVarQ6;
                    iVarQ5 = iVarQ5;
                    i13 = i26 == true ? 1 : 0;
                    iVarQ4 = iVarQ4;
                    bVarR2.k(iVarQ4, iVarQ3, iVar6, iVarQ, f3);
                    dVar.d(bVarR2);
                    z4 = z4;
                    i25 = i210;
                    i14 = i34;
                    z13 = false;
                } else {
                    int i35 = i11;
                    iVarQ5 = iVarQ5;
                    iVarQ4 = iVarQ4;
                    int i36 = i10;
                    iVarQ6 = iVarQ6;
                    i13 = i26;
                    i25 = i35;
                    z13 = z12;
                    z4 = true;
                    i14 = i36;
                }
            } else {
                if (i7 == -2) {
                    i10 = iMin;
                } else {
                    i10 = i7;
                }
                if (i25 == -2) {
                    i11 = iMin;
                } else {
                    i11 = i25;
                }
                if (iMin > 0) {
                    iMin = 0;
                }
                if (i10 > 0) {
                    dVar.h(iVarQ4, iVarQ3, i10, 8);
                    iMin = Math.max(iMin, i10);
                }
                if (i11 > 0) {
                    if (z2) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    if (z14) {
                        i12 = 8;
                        dVar.j(iVarQ4, iVarQ3, i11, 8);
                    } else {
                        i12 = 8;
                    }
                    iMin = Math.min(iMin, i11);
                } else {
                    i12 = 8;
                }
                if (i9 == 1) {
                    if (z2) {
                        dVar.e(iVarQ4, iVarQ3, iMin, i12);
                    } else if (z8) {
                        dVar.e(iVarQ4, iVarQ3, iMin, 5);
                        dVar.j(iVarQ4, iVarQ3, iMin, i12);
                    } else {
                        dVar.e(iVarQ4, iVarQ3, iMin, 5);
                        dVar.j(iVarQ4, iVarQ3, iMin, i12);
                    }
                    i25 = i11;
                    z13 = z12;
                    i14 = i10;
                } else if (i9 == 2) {
                    bVarJ = dVar2.j();
                    bVar2 = d.b.TOP;
                    if (bVarJ != bVar2) {
                        iVarQ = dVar.q(this.R.m(bVar2));
                        iVarQ2 = dVar.q(this.R.m(d.b.BOTTOM));
                    } else {
                        iVarQ = dVar.q(this.R.m(bVar2));
                        iVarQ2 = dVar.q(this.R.m(d.b.BOTTOM));
                    }
                    a.f.b.i iVar7 = iVarQ2;
                    a.f.b.b bVarR3 = dVar.r();
                    int i211 = i11;
                    int i37 = i10;
                    iVarQ6 = iVarQ6;
                    iVarQ5 = iVarQ5;
                    i13 = i26 == true ? 1 : 0;
                    iVarQ4 = iVarQ4;
                    bVarR3.k(iVarQ4, iVarQ3, iVar7, iVarQ, f3);
                    dVar.d(bVarR3);
                    z4 = z4;
                    i25 = i211;
                    i14 = i37;
                    z13 = false;
                } else {
                    int i38 = i11;
                    iVarQ5 = iVarQ5;
                    iVarQ4 = iVarQ4;
                    int i39 = i10;
                    iVarQ6 = iVarQ6;
                    i13 = i26;
                    i25 = i38;
                    z13 = z12;
                    z4 = true;
                    i14 = i39;
                }
            }
            if (z11) {
                i15 = 0;
                c2 = 2;
            } else {
                i15 = 0;
                c2 = 2;
            }
            if (i13 >= c2) {
            }
        }
        if (z5) {
            dVar.e(iVarQ4, iVarQ3, 0, 3);
            if (i3 > 0) {
                dVar.h(iVarQ4, iVarQ3, i3, 8);
            }
            if (i4 < Integer.MAX_VALUE) {
                dVar.j(iVarQ4, iVarQ3, i4, 8);
            }
        } else {
            dVar.e(iVarQ4, iVarQ3, iMin, 8);
        }
        z13 = z12;
        i14 = i7;
        i13 = i26;
        if (z11) {
            i15 = 0;
            c2 = 2;
        } else {
            i15 = 0;
            c2 = 2;
        }
        if (i13 >= c2) {
        }
    }

    public int A() {
        return this.D;
    }

    public void A0(int i, int i2, int i3, float f2) {
        this.n = i;
        this.q = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.r = i3;
        this.s = f2;
        if (f2 <= 0.0f || f2 >= 1.0f || i != 0) {
            return;
        }
        this.n = 2;
    }

    public int B() {
        return this.E;
    }

    public void B0(float f2) {
        this.j0[0] = f2;
    }

    public int C(int i) {
        if (i == 0) {
            return R();
        }
        if (i == 1) {
            return v();
        }
        return 0;
    }

    protected void C0(int i, boolean z) {
        this.P[i] = z;
    }

    public int D() {
        return this.y[1];
    }

    public void D0(boolean z) {
        this.B = z;
    }

    public int E() {
        return this.y[0];
    }

    public void E0(boolean z) {
        this.C = z;
    }

    public int F() {
        return this.a0;
    }

    public void F0(int i, int i2) {
        this.D = i;
        this.E = i2;
        I0(false);
    }

    public int G() {
        return this.Z;
    }

    public void G0(int i) {
        this.y[1] = i;
    }

    public e H(int i) {
        d dVar;
        d dVar2;
        if (i != 0) {
            if (i == 1 && (dVar2 = (dVar = this.I).f241f) != null && dVar2.f241f == dVar) {
                return dVar2.f239d;
            }
            return null;
        }
        d dVar3 = this.H;
        d dVar4 = dVar3.f241f;
        if (dVar4 == null || dVar4.f241f != dVar3) {
            return null;
        }
        return dVar4.f239d;
    }

    public void H0(int i) {
        this.y[0] = i;
    }

    public e I() {
        return this.R;
    }

    public void I0(boolean z) {
        this.g = z;
    }

    public e J(int i) {
        d dVar;
        d dVar2;
        if (i != 0) {
            if (i == 1 && (dVar2 = (dVar = this.G).f241f) != null && dVar2.f241f == dVar) {
                return dVar2.f239d;
            }
            return null;
        }
        d dVar3 = this.F;
        d dVar4 = dVar3.f241f;
        if (dVar4 == null || dVar4.f241f != dVar3) {
            return null;
        }
        return dVar4.f239d;
    }

    public void J0(int i) {
        if (i < 0) {
            this.a0 = 0;
        } else {
            this.a0 = i;
        }
    }

    public int K() {
        return S() + this.S;
    }

    public void K0(int i) {
        if (i < 0) {
            this.Z = 0;
        } else {
            this.Z = i;
        }
    }

    public p L(int i) {
        if (i == 0) {
            return this.f247d;
        }
        if (i == 1) {
            return this.f248e;
        }
        return null;
    }

    public void L0(int i, int i2) {
        this.W = i;
        this.X = i2;
    }

    public float M() {
        return this.c0;
    }

    public void M0(e eVar) {
        this.R = eVar;
    }

    public int N() {
        return this.i0;
    }

    public void N0(float f2) {
        this.c0 = f2;
    }

    public b O() {
        return this.Q[1];
    }

    public void O0(int i) {
        this.i0 = i;
    }

    public int P() {
        int i = this.F != null ? 0 + this.G.g : 0;
        return this.H != null ? i + this.I.g : i;
    }

    public void P0(int i, int i2) {
        this.X = i;
        int i3 = i2 - i;
        this.T = i3;
        int i4 = this.a0;
        if (i3 < i4) {
            this.T = i4;
        }
    }

    public int Q() {
        return this.e0;
    }

    public void Q0(b bVar) {
        this.Q[1] = bVar;
    }

    public int R() {
        if (this.e0 == 8) {
            return 0;
        }
        return this.S;
    }

    public void R0(int i, int i2, int i3, float f2) {
        this.o = i;
        this.t = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.u = i3;
        this.v = f2;
        if (f2 <= 0.0f || f2 >= 1.0f || i != 0) {
            return;
        }
        this.o = 2;
    }

    public int S() {
        e eVar = this.R;
        return (eVar == null || !(eVar instanceof f)) ? this.W : ((f) eVar).w0 + this.W;
    }

    public void S0(float f2) {
        this.j0[1] = f2;
    }

    public int T() {
        e eVar = this.R;
        return (eVar == null || !(eVar instanceof f)) ? this.X : ((f) eVar).x0 + this.X;
    }

    public void T0(int i) {
        this.e0 = i;
    }

    public boolean U() {
        return this.A;
    }

    public void U0(int i) {
        this.S = i;
        int i2 = this.Z;
        if (i < i2) {
            this.S = i2;
        }
    }

    public boolean V(int i) {
        if (i == 0) {
            return (this.F.f241f != null ? 1 : 0) + (this.H.f241f != null ? 1 : 0) < 2;
        }
        return ((this.G.f241f != null ? 1 : 0) + (this.I.f241f != null ? 1 : 0)) + (this.J.f241f != null ? 1 : 0) < 2;
    }

    public void V0(int i) {
        this.W = i;
    }

    public boolean W() {
        int size = this.O.size();
        for (int i = 0; i < size; i++) {
            if (this.O.get(i).l()) {
                return true;
            }
        }
        return false;
    }

    public void W0(int i) {
        this.X = i;
    }

    public void X(d.b bVar, e eVar, d.b bVar2, int i, int i2) {
        m(bVar).a(eVar.m(bVar2), i, i2, true);
    }

    public void X0(boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.w == -1) {
            if (z3 && !z4) {
                this.w = 0;
            } else if (!z3 && z4) {
                this.w = 1;
                if (this.V == -1) {
                    this.x = 1.0f / this.x;
                }
            }
        }
        if (this.w == 0 && (!this.G.n() || !this.I.n())) {
            this.w = 1;
        } else if (this.w == 1 && (!this.F.n() || !this.H.n())) {
            this.w = 0;
        }
        if (this.w == -1 && (!this.G.n() || !this.I.n() || !this.F.n() || !this.H.n())) {
            if (this.G.n() && this.I.n()) {
                this.w = 0;
            } else if (this.F.n() && this.H.n()) {
                this.x = 1.0f / this.x;
                this.w = 1;
            }
        }
        if (this.w == -1) {
            int i = this.q;
            if (i > 0 && this.t == 0) {
                this.w = 0;
            } else {
                if (i != 0 || this.t <= 0) {
                    return;
                }
                this.x = 1.0f / this.x;
                this.w = 1;
            }
        }
    }

    public void Y0(boolean z, boolean z2) {
        int i;
        int i2;
        boolean zK = z & this.f247d.k();
        boolean zK2 = z2 & this.f248e.k();
        a.f.b.k.m.l lVar = this.f247d;
        int i3 = lVar.h.g;
        n nVar = this.f248e;
        int i4 = nVar.h.g;
        int i5 = lVar.i.g;
        int i6 = nVar.i.g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i3 = 0;
            i6 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (zK) {
            this.W = i3;
        }
        if (zK2) {
            this.X = i4;
        }
        if (this.e0 == 8) {
            this.S = 0;
            this.T = 0;
            return;
        }
        if (zK) {
            if (this.Q[0] == b.FIXED && i8 < (i2 = this.S)) {
                i8 = i2;
            }
            this.S = i8;
            int i10 = this.Z;
            if (i8 < i10) {
                this.S = i10;
            }
        }
        if (zK2) {
            if (this.Q[1] == b.FIXED && i9 < (i = this.T)) {
                i9 = i;
            }
            this.T = i9;
            int i11 = this.a0;
            if (i9 < i11) {
                this.T = i11;
            }
        }
    }

    public boolean Z() {
        d dVar = this.F;
        d dVar2 = dVar.f241f;
        if (dVar2 != null && dVar2.f241f == dVar) {
            return true;
        }
        d dVar3 = this.H;
        d dVar4 = dVar3.f241f;
        return dVar4 != null && dVar4.f241f == dVar3;
    }

    public void Z0(a.f.b.d dVar, boolean z) {
        n nVar;
        a.f.b.k.m.l lVar;
        int iX = dVar.x(this.F);
        int iX2 = dVar.x(this.G);
        int iX3 = dVar.x(this.H);
        int iX4 = dVar.x(this.I);
        if (z && (lVar = this.f247d) != null) {
            a.f.b.k.m.f fVar = lVar.h;
            if (fVar.j) {
                a.f.b.k.m.f fVar2 = lVar.i;
                if (fVar2.j) {
                    iX = fVar.g;
                    iX3 = fVar2.g;
                }
            }
        }
        if (z && (nVar = this.f248e) != null) {
            a.f.b.k.m.f fVar3 = nVar.h;
            if (fVar3.j) {
                a.f.b.k.m.f fVar4 = nVar.i;
                if (fVar4.j) {
                    iX2 = fVar3.g;
                    iX4 = fVar4.g;
                }
            }
        }
        int i = iX4 - iX2;
        if (iX3 - iX < 0 || i < 0 || iX == Integer.MIN_VALUE || iX == Integer.MAX_VALUE || iX2 == Integer.MIN_VALUE || iX2 == Integer.MAX_VALUE || iX3 == Integer.MIN_VALUE || iX3 == Integer.MAX_VALUE || iX4 == Integer.MIN_VALUE || iX4 == Integer.MAX_VALUE) {
            iX4 = 0;
            iX = 0;
            iX2 = 0;
            iX3 = 0;
        }
        t0(iX, iX2, iX3, iX4);
    }

    public boolean a0() {
        return this.B;
    }

    public boolean b0() {
        d dVar = this.G;
        d dVar2 = dVar.f241f;
        if (dVar2 != null && dVar2.f241f == dVar) {
            return true;
        }
        d dVar3 = this.I;
        d dVar4 = dVar3.f241f;
        return dVar4 != null && dVar4.f241f == dVar3;
    }

    public boolean c0() {
        return this.C;
    }

    public boolean d0() {
        return this.g && this.e0 != 8;
    }

    public void e(f fVar, a.f.b.d dVar, HashSet<e> hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            j.a(fVar, dVar, this);
            hashSet.remove(this);
            g(dVar, fVar.B1(64));
        }
        if (i == 0) {
            HashSet<d> hashSetC = this.F.c();
            if (hashSetC != null) {
                Iterator<d> it = hashSetC.iterator();
                while (it.hasNext()) {
                    it.next().f239d.e(fVar, dVar, hashSet, i, true);
                }
            }
            HashSet<d> hashSetC2 = this.H.c();
            if (hashSetC2 != null) {
                Iterator<d> it2 = hashSetC2.iterator();
                while (it2.hasNext()) {
                    it2.next().f239d.e(fVar, dVar, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet<d> hashSetC3 = this.G.c();
        if (hashSetC3 != null) {
            Iterator<d> it3 = hashSetC3.iterator();
            while (it3.hasNext()) {
                it3.next().f239d.e(fVar, dVar, hashSet, i, true);
            }
        }
        HashSet<d> hashSetC4 = this.I.c();
        if (hashSetC4 != null) {
            Iterator<d> it4 = hashSetC4.iterator();
            while (it4.hasNext()) {
                it4.next().f239d.e(fVar, dVar, hashSet, i, true);
            }
        }
        HashSet<d> hashSetC5 = this.J.c();
        if (hashSetC5 != null) {
            Iterator<d> it5 = hashSetC5.iterator();
            while (it5.hasNext()) {
                it5.next().f239d.e(fVar, dVar, hashSet, i, true);
            }
        }
    }

    public boolean e0() {
        return this.j || (this.F.m() && this.H.m());
    }

    boolean f() {
        return (this instanceof k) || (this instanceof g);
    }

    public boolean f0() {
        return this.k || (this.G.m() && this.I.m());
    }

    /* JADX WARN: Code duplicated, block: B:186:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:190:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:193:0x0302  */
    /* JADX WARN: Code duplicated, block: B:197:0x030c  */
    /* JADX WARN: Code duplicated, block: B:200:0x0317  */
    /* JADX WARN: Code duplicated, block: B:203:0x031d  */
    /* JADX WARN: Code duplicated, block: B:205:0x0320  */
    /* JADX WARN: Code duplicated, block: B:206:0x0322  */
    /* JADX WARN: Code duplicated, block: B:209:0x033a  */
    /* JADX WARN: Code duplicated, block: B:230:0x039f  */
    /* JADX WARN: Code duplicated, block: B:232:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:233:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:236:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:237:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:240:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:241:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:243:0x043d  */
    /* JADX WARN: Code duplicated, block: B:245:0x044f  */
    /* JADX WARN: Code duplicated, block: B:247:0x0455  */
    /* JADX WARN: Code duplicated, block: B:249:0x045b  */
    /* JADX WARN: Code duplicated, block: B:262:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:266:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:267:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:269:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:307:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:309:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:311:0x05af  */
    /* JADX WARN: Code duplicated, block: B:312:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:313:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:316:0x05db  */
    /* JADX WARN: Code duplicated, block: B:88:0x017f  */
    public void g(a.f.b.d dVar, boolean z) {
        boolean z2;
        boolean z3;
        e eVar;
        e eVar2;
        boolean z4;
        boolean z5;
        a.f.b.i iVar;
        char c2;
        int i;
        int i2;
        int i3;
        boolean z6;
        int i4;
        boolean z7;
        b bVar;
        b bVar2;
        boolean z8;
        int i5;
        a.f.b.i iVar2;
        int i6;
        int i7;
        char c3;
        e eVar3;
        boolean z9;
        boolean z10;
        e eVar4;
        boolean z11;
        n nVar;
        a.f.b.k.m.f fVar;
        e eVar5;
        a.f.b.i iVarQ;
        e eVar6;
        a.f.b.i iVarQ2;
        b[] bVarArr;
        boolean z12;
        a.f.b.k.m.l lVar;
        int i8;
        int i9;
        boolean Z;
        boolean zB0;
        a.f.b.k.m.l lVar2;
        n nVar2;
        boolean z13;
        a.f.b.i iVarQ3 = dVar.q(this.F);
        a.f.b.i iVarQ4 = dVar.q(this.H);
        a.f.b.i iVarQ5 = dVar.q(this.G);
        a.f.b.i iVarQ6 = dVar.q(this.I);
        a.f.b.i iVarQ7 = dVar.q(this.J);
        e eVar7 = this.R;
        if (eVar7 != null) {
            boolean z14 = eVar7 != null && eVar7.Q[0] == b.WRAP_CONTENT;
            z3 = eVar7 != null && eVar7.Q[1] == b.WRAP_CONTENT;
            z2 = z14;
        } else {
            z2 = false;
            z3 = false;
        }
        if (this.e0 == 8 && !W()) {
            boolean[] zArr = this.P;
            if (!zArr[0] && !zArr[1]) {
                return;
            }
        }
        boolean z15 = this.j;
        if (z15 || this.k) {
            if (z15) {
                dVar.f(iVarQ3, this.W);
                dVar.f(iVarQ4, this.W + this.S);
                if (z2 && (eVar2 = this.R) != null) {
                    if (this.i) {
                        f fVar2 = (f) eVar2;
                        fVar2.n1(this.F);
                        fVar2.h1(this.H);
                    } else {
                        dVar.h(dVar.q(eVar2.H), iVarQ4, 0, 5);
                    }
                }
            }
            if (this.k) {
                dVar.f(iVarQ5, this.X);
                dVar.f(iVarQ6, this.X + this.T);
                if (this.J.l()) {
                    dVar.f(iVarQ7, this.X + this.Y);
                }
                if (z3 && (eVar = this.R) != null) {
                    if (this.i) {
                        f fVar3 = (f) eVar;
                        fVar3.n1(this.G);
                        fVar3.m1(this.I);
                    } else {
                        dVar.h(dVar.q(eVar.I), iVarQ6, 0, 5);
                    }
                }
            }
            if (this.j && this.k) {
                this.j = false;
                this.k = false;
                return;
            }
        }
        a.f.b.e eVar8 = a.f.b.d.x;
        if (eVar8 != null) {
            eVar8.y++;
        }
        if (z && (lVar2 = this.f247d) != null && (nVar2 = this.f248e) != null) {
            a.f.b.k.m.f fVar4 = lVar2.h;
            if (fVar4.j && lVar2.i.j && nVar2.h.j && nVar2.i.j) {
                if (eVar8 != null) {
                    eVar8.r++;
                }
                dVar.f(iVarQ3, fVar4.g);
                dVar.f(iVarQ4, this.f247d.i.g);
                dVar.f(iVarQ5, this.f248e.h.g);
                dVar.f(iVarQ6, this.f248e.i.g);
                dVar.f(iVarQ7, this.f248e.k.g);
                if (this.R == null) {
                    z13 = false;
                } else {
                    if (z2 && this.f249f[0] && !Z()) {
                        dVar.h(dVar.q(this.R.H), iVarQ4, 0, 8);
                    }
                    if (z3 && this.f249f[1] && !b0()) {
                        z13 = false;
                        dVar.h(dVar.q(this.R.I), iVarQ6, 0, 8);
                    } else {
                        z13 = false;
                    }
                }
                this.j = z13;
                this.k = z13;
                return;
            }
        }
        if (eVar8 != null) {
            eVar8.s++;
        }
        if (this.R != null) {
            if (Y(0)) {
                ((f) this.R).e1(this, 0);
                Z = true;
            } else {
                Z = Z();
            }
            if (Y(1)) {
                ((f) this.R).e1(this, 1);
                zB0 = true;
            } else {
                zB0 = b0();
            }
            if (!Z && z2 && this.e0 != 8 && this.F.f241f == null && this.H.f241f == null) {
                dVar.h(dVar.q(this.R.H), iVarQ4, 0, 1);
            }
            if (!zB0 && z3 && this.e0 != 8 && this.G.f241f == null && this.I.f241f == null && this.J == null) {
                dVar.h(dVar.q(this.R.I), iVarQ6, 0, 1);
            }
            z5 = Z;
            z4 = zB0;
        } else {
            z4 = false;
            z5 = false;
        }
        int i10 = this.S;
        int i11 = this.Z;
        if (i10 >= i11) {
            i11 = i10;
        }
        int i12 = this.T;
        int i13 = this.a0;
        if (i12 >= i13) {
            i13 = i12;
        }
        b[] bVarArr2 = this.Q;
        b bVar3 = bVarArr2[0];
        b bVar4 = b.MATCH_CONSTRAINT;
        int i14 = i11;
        boolean z16 = bVar3 != bVar4;
        int i15 = i13;
        boolean z17 = bVarArr2[1] != bVar4;
        int i16 = this.V;
        this.w = i16;
        a.f.b.i iVar3 = iVarQ7;
        float f2 = this.U;
        this.x = f2;
        a.f.b.i iVar4 = iVarQ6;
        int i17 = this.n;
        a.f.b.i iVar5 = iVarQ5;
        int i18 = this.o;
        a.f.b.i iVar6 = iVarQ4;
        if (f2 > 0.0f) {
            iVar = iVarQ3;
            if (this.e0 != 8) {
                if (bVarArr2[0] == bVar4 && i17 == 0) {
                    i17 = 3;
                }
                if (bVarArr2[1] == bVar4 && i18 == 0) {
                    i18 = 3;
                }
                if (bVarArr2[0] == bVar4 && bVarArr2[1] == bVar4) {
                    i9 = 3;
                    if (i17 == 3 && i18 == 3) {
                        X0(z2, z3, z16, z17);
                    }
                    c2 = 0;
                    i = i17;
                    i2 = i14;
                    i3 = i15;
                    z6 = true;
                } else {
                    i9 = 3;
                }
                if (bVarArr2[0] == bVar4 && i17 == i9) {
                    this.w = 0;
                    i2 = (int) (f2 * i12);
                    if (bVarArr2[1] != bVar4) {
                        i18 = i18;
                        i3 = i15;
                        c2 = 0;
                        z6 = false;
                        i = 4;
                    } else {
                        i = i17;
                        i3 = i15;
                        c2 = 0;
                        z6 = true;
                    }
                } else {
                    if (bVarArr2[1] == bVar4 && i18 == 3) {
                        this.w = 1;
                        if (i16 == -1) {
                            this.x = 1.0f / f2;
                        }
                        c2 = 0;
                        i3 = (int) (this.x * i10);
                        i = i17;
                        if (bVarArr2[0] != bVar4) {
                            i2 = i14;
                            z6 = false;
                            i18 = 4;
                        } else {
                            i2 = i14;
                        }
                    } else {
                        c2 = 0;
                        i = i17;
                        i2 = i14;
                        i3 = i15;
                    }
                    z6 = true;
                }
            }
            int[] iArr = this.p;
            iArr[c2] = i;
            iArr[1] = i18;
            if (z6) {
                int i19 = this.w;
                i4 = -1;
                boolean z18 = i19 != 0 || i19 == -1;
                if (z6 || !((i8 = this.w) == 1 || i8 == i4)) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                bVar = this.Q[0];
                bVar2 = b.WRAP_CONTENT;
                if (bVar == bVar2 || !(this instanceof f)) {
                    z8 = false;
                } else {
                    z8 = true;
                }
                if (z8) {
                    i5 = 0;
                } else {
                    i5 = i2;
                }
                boolean z19 = !this.M.n();
                boolean[] zArr2 = this.P;
                boolean z20 = zArr2[0];
                boolean z21 = zArr2[1];
                if (this.l != 2 || this.j) {
                    iVar2 = iVar;
                } else if (!z || (lVar = this.f247d) == null) {
                    a.f.b.i iVar7 = iVar;
                    eVar5 = this.R;
                    if (eVar5 != null) {
                        iVarQ = dVar.q(eVar5.H);
                    } else {
                        iVarQ = null;
                    }
                    eVar6 = this.R;
                    if (eVar6 != null) {
                        iVarQ2 = dVar.q(eVar6.F);
                    } else {
                        iVarQ2 = null;
                    }
                    boolean z22 = this.f249f[0];
                    bVarArr = this.Q;
                    b bVar5 = bVarArr[0];
                    d dVar2 = this.F;
                    d dVar3 = this.H;
                    int i20 = this.W;
                    int i21 = this.Z;
                    int i22 = this.y[0];
                    float f3 = this.b0;
                    if (bVarArr[1] == bVar4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    iVar6 = iVar6;
                    iVar2 = iVar7;
                    i(dVar, true, z2, z3, z22, iVarQ2, iVarQ, bVar5, z8, dVar2, dVar3, i20, i5, i21, i22, f3, z18, z12, z5, z4, z20, i, i18, this.q, this.r, this.s, z19);
                } else {
                    a.f.b.k.m.f fVar5 = lVar.h;
                    if (!fVar5.j || !lVar.i.j) {
                        a.f.b.i iVar8 = iVar;
                        eVar5 = this.R;
                        if (eVar5 != null) {
                            iVarQ = dVar.q(eVar5.H);
                        } else {
                            iVarQ = null;
                        }
                        eVar6 = this.R;
                        if (eVar6 != null) {
                            iVarQ2 = dVar.q(eVar6.F);
                        } else {
                            iVarQ2 = null;
                        }
                        boolean z23 = this.f249f[0];
                        bVarArr = this.Q;
                        b bVar6 = bVarArr[0];
                        d dVar4 = this.F;
                        d dVar5 = this.H;
                        int i23 = this.W;
                        int i24 = this.Z;
                        int i25 = this.y[0];
                        float f4 = this.b0;
                        if (bVarArr[1] == bVar4) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        iVar6 = iVar6;
                        iVar2 = iVar8;
                        i(dVar, true, z2, z3, z23, iVarQ2, iVarQ, bVar6, z8, dVar4, dVar5, i23, i5, i24, i25, f4, z18, z12, z5, z4, z20, i, i18, this.q, this.r, this.s, z19);
                    } else if (z) {
                        a.f.b.i iVar9 = iVar;
                        dVar.f(iVar9, fVar5.g);
                        dVar.f(iVar6, this.f247d.i.g);
                        if (this.R != null && z2 && this.f249f[0] && !Z()) {
                            dVar.h(dVar.q(this.R.H), iVar6, 0, 8);
                        }
                        iVar6 = iVar6;
                        iVar2 = iVar9;
                    } else {
                        iVar2 = iVar;
                    }
                }
                if (z) {
                    eVar3 = this;
                    nVar = eVar3.f248e;
                    if (nVar != null) {
                        fVar = nVar.h;
                        if (!fVar.j && nVar.i.j) {
                            dVar = dVar;
                            iVar5 = iVar5;
                            dVar.f(iVar5, fVar.g);
                            iVar4 = iVar4;
                            dVar.f(iVar4, eVar3.f248e.i.g);
                            iVar3 = iVar3;
                            dVar.f(iVar3, eVar3.f248e.k.g);
                            e eVar9 = eVar3.R;
                            if (eVar9 == null || z4 || !z3) {
                                i6 = 8;
                                i7 = 0;
                                c3 = 1;
                            } else {
                                c3 = 1;
                                if (eVar3.f249f[1]) {
                                    i6 = 8;
                                    i7 = 0;
                                    dVar.h(dVar.q(eVar9.I), iVar4, 0, 8);
                                } else {
                                    i6 = 8;
                                    i7 = 0;
                                }
                            }
                            z9 = false;
                        }
                        if (eVar3.m == 2) {
                            z10 = false;
                        } else {
                            z10 = z9;
                        }
                        if (!z10 && !eVar3.k) {
                            boolean z24 = eVar3.Q[c3] == bVar2 && (eVar3 instanceof f);
                            if (z24) {
                                i3 = 0;
                            }
                            e eVar10 = eVar3.R;
                            a.f.b.i iVarQ8 = eVar10 != null ? dVar.q(eVar10.I) : null;
                            e eVar11 = eVar3.R;
                            a.f.b.i iVarQ9 = eVar11 != null ? dVar.q(eVar11.G) : null;
                            if (eVar3.Y <= 0 && eVar3.e0 != i6) {
                                z11 = z19;
                            } else if (eVar3.J.f241f != null) {
                                dVar.e(iVar3, iVar5, n(), i6);
                                dVar.e(iVar3, dVar.q(eVar3.J.f241f), i7, i6);
                                if (z3) {
                                    dVar.h(iVarQ8, dVar.q(eVar3.I), i7, 5);
                                }
                                z11 = false;
                            } else {
                                if (eVar3.e0 == i6) {
                                    dVar.e(iVar3, iVar5, i7, i6);
                                } else {
                                    dVar.e(iVar3, iVar5, n(), i6);
                                }
                                z11 = z19;
                            }
                            boolean z25 = eVar3.f249f[c3];
                            b[] bVarArr3 = eVar3.Q;
                            i(dVar, false, z3, z2, z25, iVarQ9, iVarQ8, bVarArr3[c3], z24, eVar3.G, eVar3.I, eVar3.X, i3, eVar3.a0, eVar3.y[c3], eVar3.c0, z7, bVarArr3[0] == bVar4, z4, z5, z21, i18, i, eVar3.t, eVar3.u, eVar3.v, z11);
                        }
                        if (z6) {
                            eVar4 = this;
                            if (eVar4.w == 1) {
                                dVar.k(iVar4, iVar5, iVar6, iVar2, eVar4.x, 8);
                            } else {
                                dVar.k(iVar6, iVar2, iVar4, iVar5, eVar4.x, 8);
                            }
                        } else {
                            eVar4 = this;
                        }
                        if (eVar4.M.n()) {
                            dVar.b(eVar4, eVar4.M.i().g(), (float) Math.toRadians(eVar4.z + 90.0f), eVar4.M.e());
                        }
                        eVar4.j = false;
                        eVar4.k = false;
                    }
                    i6 = 8;
                    i7 = 0;
                    c3 = 1;
                } else {
                    i6 = 8;
                    i7 = 0;
                    c3 = 1;
                    eVar3 = this;
                }
                z9 = true;
                if (eVar3.m == 2) {
                    z10 = false;
                } else {
                    z10 = z9;
                }
                if (!z10) {
                }
                if (z6) {
                    eVar4 = this;
                    if (eVar4.w == 1) {
                        dVar.k(iVar4, iVar5, iVar6, iVar2, eVar4.x, 8);
                    } else {
                        dVar.k(iVar6, iVar2, iVar4, iVar5, eVar4.x, 8);
                    }
                } else {
                    eVar4 = this;
                }
                if (eVar4.M.n()) {
                    dVar.b(eVar4, eVar4.M.i().g(), (float) Math.toRadians(eVar4.z + 90.0f), eVar4.M.e());
                }
                eVar4.j = false;
                eVar4.k = false;
            }
            i4 = -1;
            if (z6) {
                z7 = false;
            } else {
                z7 = false;
            }
            bVar = this.Q[0];
            bVar2 = b.WRAP_CONTENT;
            if (bVar == bVar2) {
                z8 = false;
            } else {
                z8 = false;
            }
            if (z8) {
                i5 = 0;
            } else {
                i5 = i2;
            }
            boolean z110 = !this.M.n();
            boolean[] zArr3 = this.P;
            boolean z26 = zArr3[0];
            boolean z27 = zArr3[1];
            if (this.l != 2) {
                iVar2 = iVar;
            } else {
                iVar2 = iVar;
            }
            if (z) {
                eVar3 = this;
                nVar = eVar3.f248e;
                if (nVar != null) {
                    fVar = nVar.h;
                    if (!fVar.j) {
                    }
                }
                i6 = 8;
                i7 = 0;
                c3 = 1;
            } else {
                i6 = 8;
                i7 = 0;
                c3 = 1;
                eVar3 = this;
            }
            z9 = true;
            if (eVar3.m == 2) {
                z10 = false;
            } else {
                z10 = z9;
            }
            if (!z10) {
            }
            if (z6) {
                eVar4 = this;
                if (eVar4.w == 1) {
                    dVar.k(iVar4, iVar5, iVar6, iVar2, eVar4.x, 8);
                } else {
                    dVar.k(iVar6, iVar2, iVar4, iVar5, eVar4.x, 8);
                }
            } else {
                eVar4 = this;
            }
            if (eVar4.M.n()) {
                dVar.b(eVar4, eVar4.M.i().g(), (float) Math.toRadians(eVar4.z + 90.0f), eVar4.M.e());
            }
            eVar4.j = false;
            eVar4.k = false;
        }
        iVar = iVarQ3;
        c2 = 0;
        i = i17;
        i18 = i18;
        i2 = i14;
        i3 = i15;
        z6 = false;
        int[] iArr2 = this.p;
        iArr2[c2] = i;
        iArr2[1] = i18;
        if (z6) {
            int i110 = this.w;
            i4 = -1;
            if (i110 != 0) {
            }
            if (z6) {
                z7 = false;
            } else {
                z7 = false;
            }
            bVar = this.Q[0];
            bVar2 = b.WRAP_CONTENT;
            if (bVar == bVar2) {
                z8 = false;
            } else {
                z8 = false;
            }
            if (z8) {
                i5 = 0;
            } else {
                i5 = i2;
            }
            boolean z111 = !this.M.n();
            boolean[] zArr4 = this.P;
            boolean z28 = zArr4[0];
            boolean z29 = zArr4[1];
            if (this.l != 2) {
                iVar2 = iVar;
            } else {
                iVar2 = iVar;
            }
            if (z) {
                eVar3 = this;
                nVar = eVar3.f248e;
                if (nVar != null) {
                    fVar = nVar.h;
                    if (!fVar.j) {
                    }
                }
                i6 = 8;
                i7 = 0;
                c3 = 1;
            } else {
                i6 = 8;
                i7 = 0;
                c3 = 1;
                eVar3 = this;
            }
            z9 = true;
            if (eVar3.m == 2) {
                z10 = false;
            } else {
                z10 = z9;
            }
            if (!z10) {
            }
            if (z6) {
                eVar4 = this;
                if (eVar4.w == 1) {
                    dVar.k(iVar4, iVar5, iVar6, iVar2, eVar4.x, 8);
                } else {
                    dVar.k(iVar6, iVar2, iVar4, iVar5, eVar4.x, 8);
                }
            } else {
                eVar4 = this;
            }
            if (eVar4.M.n()) {
                dVar.b(eVar4, eVar4.M.i().g(), (float) Math.toRadians(eVar4.z + 90.0f), eVar4.M.e());
            }
            eVar4.j = false;
            eVar4.k = false;
        }
        i4 = -1;
        if (z6) {
            z7 = false;
        } else {
            z7 = false;
        }
        bVar = this.Q[0];
        bVar2 = b.WRAP_CONTENT;
        if (bVar == bVar2) {
            z8 = false;
        } else {
            z8 = false;
        }
        if (z8) {
            i5 = 0;
        } else {
            i5 = i2;
        }
        boolean z112 = !this.M.n();
        boolean[] zArr5 = this.P;
        boolean z210 = zArr5[0];
        boolean z211 = zArr5[1];
        if (this.l != 2) {
            iVar2 = iVar;
        } else {
            iVar2 = iVar;
        }
        if (z) {
            eVar3 = this;
            nVar = eVar3.f248e;
            if (nVar != null) {
                fVar = nVar.h;
                if (!fVar.j) {
                }
            }
            i6 = 8;
            i7 = 0;
            c3 = 1;
        } else {
            i6 = 8;
            i7 = 0;
            c3 = 1;
            eVar3 = this;
        }
        z9 = true;
        if (eVar3.m == 2) {
            z10 = false;
        } else {
            z10 = z9;
        }
        if (!z10) {
        }
        if (z6) {
            eVar4 = this;
            if (eVar4.w == 1) {
                dVar.k(iVar4, iVar5, iVar6, iVar2, eVar4.x, 8);
            } else {
                dVar.k(iVar6, iVar2, iVar4, iVar5, eVar4.x, 8);
            }
        } else {
            eVar4 = this;
        }
        if (eVar4.M.n()) {
            dVar.b(eVar4, eVar4.M.i().g(), (float) Math.toRadians(eVar4.z + 90.0f), eVar4.M.e());
        }
        eVar4.j = false;
        eVar4.k = false;
    }

    public boolean g0() {
        b[] bVarArr = this.Q;
        b bVar = bVarArr[0];
        b bVar2 = b.MATCH_CONSTRAINT;
        return bVar == bVar2 && bVarArr[1] == bVar2;
    }

    public boolean h() {
        return this.e0 != 8;
    }

    public void h0() {
        this.F.p();
        this.G.p();
        this.H.p();
        this.I.p();
        this.J.p();
        this.K.p();
        this.L.p();
        this.M.p();
        this.R = null;
        this.z = 0.0f;
        this.S = 0;
        this.T = 0;
        this.U = 0.0f;
        this.V = -1;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        this.Z = 0;
        this.a0 = 0;
        float f2 = o0;
        this.b0 = f2;
        this.c0 = f2;
        b[] bVarArr = this.Q;
        b bVar = b.FIXED;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.d0 = null;
        this.e0 = 0;
        this.g0 = null;
        this.h0 = 0;
        this.i0 = 0;
        float[] fArr = this.j0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.l = -1;
        this.m = -1;
        int[] iArr = this.y;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.n = 0;
        this.o = 0;
        this.s = 1.0f;
        this.v = 1.0f;
        this.r = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.q = 0;
        this.t = 0;
        this.w = -1;
        this.x = 1.0f;
        boolean[] zArr = this.f249f;
        zArr[0] = true;
        zArr[1] = true;
        this.C = false;
        boolean[] zArr2 = this.P;
        zArr2[0] = false;
        zArr2[1] = false;
        this.g = true;
    }

    public void i0() {
        this.j = false;
        this.k = false;
        int size = this.O.size();
        for (int i = 0; i < size; i++) {
            this.O.get(i).q();
        }
    }

    public void j(e eVar, float f2, int i) {
        d.b bVar = d.b.CENTER;
        X(bVar, eVar, bVar, i, 0);
        this.z = f2;
    }

    public void j0(a.f.b.c cVar) {
        this.F.r(cVar);
        this.G.r(cVar);
        this.H.r(cVar);
        this.I.r(cVar);
        this.J.r(cVar);
        this.M.r(cVar);
        this.K.r(cVar);
        this.L.r(cVar);
    }

    public void k(a.f.b.d dVar) {
        dVar.q(this.F);
        dVar.q(this.G);
        dVar.q(this.H);
        dVar.q(this.I);
        if (this.Y > 0) {
            dVar.q(this.J);
        }
    }

    public void k0(int i) {
        this.Y = i;
        this.A = i > 0;
    }

    public void l() {
        if (this.f247d == null) {
            this.f247d = new a.f.b.k.m.l(this);
        }
        if (this.f248e == null) {
            this.f248e = new n(this);
        }
    }

    public void l0(Object obj) {
        this.d0 = obj;
    }

    public d m(d.b bVar) {
        switch (a.f250a[bVar.ordinal()]) {
            case 1:
                return this.F;
            case 2:
                return this.G;
            case 3:
                return this.H;
            case 4:
                return this.I;
            case 5:
                return this.J;
            case 6:
                return this.M;
            case 7:
                return this.K;
            case 8:
                return this.L;
            case 9:
                return null;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    public void m0(String str) {
        this.f0 = str;
    }

    public int n() {
        return this.Y;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0084 A[PHI: r0
      0x0084: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:45:0x0084, B:35:0x007d, B:23:0x004f, B:25:0x0055, B:27:0x0061, B:29:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0084 -> B:39:0x0085). Please report as a decompilation issue!!! */
    public void n0(String str) {
        float fAbs;
        int i = 0;
        if (str == null || str.length() == 0) {
            this.U = 0.0f;
            return;
        }
        int i2 = -1;
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i3 = 0;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (strSubstring.equalsIgnoreCase("W")) {
                i2 = 0;
            } else if (strSubstring.equalsIgnoreCase("H")) {
                i2 = 1;
            }
            i3 = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        try {
            if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                String strSubstring2 = str.substring(i3);
                if (strSubstring2.length() > 0) {
                    fAbs = Float.parseFloat(strSubstring2);
                } else {
                    fAbs = 0.0f;
                }
            } else {
                String strSubstring3 = str.substring(i3, iIndexOf2);
                String strSubstring4 = str.substring(iIndexOf2 + 1);
                if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                    fAbs = 0.0f;
                } else {
                    float f2 = Float.parseFloat(strSubstring3);
                    float f3 = Float.parseFloat(strSubstring4);
                    if (f2 <= 0.0f || f3 <= 0.0f) {
                        fAbs = 0.0f;
                    } else {
                        fAbs = i2 == 1 ? Math.abs(f3 / f2) : Math.abs(f2 / f3);
                    }
                }
            }
        } catch (NumberFormatException unused) {
        }
        i = (fAbs > i ? 1 : (fAbs == i ? 0 : -1));
        if (i > 0) {
            this.U = fAbs;
            this.V = i2;
        }
    }

    public float o(int i) {
        if (i == 0) {
            return this.b0;
        }
        if (i == 1) {
            return this.c0;
        }
        return -1.0f;
    }

    public void o0(int i) {
        if (this.A) {
            int i2 = i - this.Y;
            int i3 = this.T + i2;
            this.X = i2;
            this.G.s(i2);
            this.I.s(i3);
            this.J.s(i);
            this.k = true;
        }
    }

    public int p() {
        return T() + this.T;
    }

    public void p0(int i, int i2) {
        this.F.s(i);
        this.H.s(i2);
        this.W = i;
        this.S = i2 - i;
        this.j = true;
    }

    public Object q() {
        return this.d0;
    }

    public void q0(int i) {
        this.F.s(i);
        this.W = i;
    }

    public String r() {
        return this.f0;
    }

    public void r0(int i) {
        this.G.s(i);
        this.X = i;
    }

    public b s(int i) {
        if (i == 0) {
            return y();
        }
        if (i == 1) {
            return O();
        }
        return null;
    }

    public void s0(int i, int i2) {
        this.G.s(i);
        this.I.s(i2);
        this.X = i;
        this.T = i2 - i;
        if (this.A) {
            this.J.s(i + this.Y);
        }
        this.k = true;
    }

    public float t() {
        return this.U;
    }

    public void t0(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        this.W = i;
        this.X = i2;
        if (this.e0 == 8) {
            this.S = 0;
            this.T = 0;
            return;
        }
        b[] bVarArr = this.Q;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i7 < (i6 = this.S)) {
            i7 = i6;
        }
        if (bVarArr[1] == bVar2 && i8 < (i5 = this.T)) {
            i8 = i5;
        }
        this.S = i7;
        this.T = i8;
        int i9 = this.a0;
        if (i8 < i9) {
            this.T = i9;
        }
        int i10 = this.Z;
        if (i7 < i10) {
            this.S = i10;
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = this.g0;
        String str3 = BuildConfig.FLAVOR;
        if (str2 != null) {
            str = "type: " + this.g0 + " ";
        } else {
            str = BuildConfig.FLAVOR;
        }
        sb.append(str);
        if (this.f0 != null) {
            str3 = "id: " + this.f0 + " ";
        }
        sb.append(str3);
        sb.append("(");
        sb.append(this.W);
        sb.append(", ");
        sb.append(this.X);
        sb.append(") - (");
        sb.append(this.S);
        sb.append(" x ");
        sb.append(this.T);
        sb.append(")");
        return sb.toString();
    }

    public int u() {
        return this.V;
    }

    public void u0(boolean z) {
        this.A = z;
    }

    public int v() {
        if (this.e0 == 8) {
            return 0;
        }
        return this.T;
    }

    public void v0(int i) {
        this.T = i;
        int i2 = this.a0;
        if (i < i2) {
            this.T = i2;
        }
    }

    public float w() {
        return this.b0;
    }

    public void w0(float f2) {
        this.b0 = f2;
    }

    public int x() {
        return this.h0;
    }

    public void x0(int i) {
        this.h0 = i;
    }

    public b y() {
        return this.Q[0];
    }

    public void y0(int i, int i2) {
        this.W = i;
        int i3 = i2 - i;
        this.S = i3;
        int i4 = this.Z;
        if (i3 < i4) {
            this.S = i4;
        }
    }

    public int z() {
        d dVar = this.F;
        int i = dVar != null ? 0 + dVar.g : 0;
        d dVar2 = this.H;
        return dVar2 != null ? i + dVar2.g : i;
    }

    public void z0(b bVar) {
        this.Q[0] = bVar;
    }
}
