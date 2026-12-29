package b.c.a.a.h;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: LegendRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Paint f2229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Paint f2230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected b.c.a.a.c.e f2231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected List<b.c.a.a.c.f> f2232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Paint.FontMetrics f2233f;
    private Path g;

    /* JADX INFO: compiled from: LegendRenderer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f2235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f2236c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final /* synthetic */ int[] f2237d;

        static {
            int[] iArr = new int[b.c.a.a.c.e.c.values().length];
            f2237d = iArr;
            try {
                iArr[b.c.a.a.c.e.c.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2237d[b.c.a.a.c.e.c.EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2237d[b.c.a.a.c.e.c.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2237d[b.c.a.a.c.e.c.CIRCLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2237d[b.c.a.a.c.e.c.SQUARE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2237d[b.c.a.a.c.e.c.LINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[b.c.a.a.c.e.EnumC0079e.values().length];
            f2236c = iArr2;
            try {
                iArr2[b.c.a.a.c.e.EnumC0079e.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2236c[b.c.a.a.c.e.EnumC0079e.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr3 = new int[b.c.a.a.c.e.g.values().length];
            f2235b = iArr3;
            try {
                iArr3[b.c.a.a.c.e.g.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2235b[b.c.a.a.c.e.g.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f2235b[b.c.a.a.c.e.g.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            int[] iArr4 = new int[b.c.a.a.c.e.d.values().length];
            f2234a = iArr4;
            try {
                iArr4[b.c.a.a.c.e.d.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f2234a[b.c.a.a.c.e.d.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f2234a[b.c.a.a.c.e.d.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    public f(b.c.a.a.i.j jVar, b.c.a.a.c.e eVar) {
        super(jVar);
        this.f2232e = new ArrayList(16);
        this.f2233f = new Paint.FontMetrics();
        this.g = new Path();
        this.f2231d = eVar;
        Paint paint = new Paint(1);
        this.f2229b = paint;
        paint.setTextSize(b.c.a.a.i.i.e(9.0f));
        this.f2229b.setTextAlign(Paint.Align.LEFT);
        Paint paint2 = new Paint(1);
        this.f2230c = paint2;
        paint2.setStyle(Paint.Style.FILL);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0096  */
    /* JADX WARN: Code duplicated, block: B:23:0x009a  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:31:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:33:0x0102  */
    /* JADX WARN: Code duplicated, block: B:35:0x010e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0153  */
    /* JADX WARN: Code duplicated, block: B:39:0x015a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x0164  */
    /* JADX WARN: Code duplicated, block: B:45:0x016d  */
    public void a(com.github.mikephil.charting.data.g<?> gVar) {
        int i;
        String strN;
        b.c.a.a.f.b.c cVar;
        com.github.mikephil.charting.data.g<?> gVar2;
        b.c.a.a.f.b.g gVar3;
        int i2;
        com.github.mikephil.charting.data.g<?> gVar4 = gVar;
        if (!this.f2231d.E()) {
            this.f2232e.clear();
            int i3 = 0;
            while (i3 < gVar.f()) {
                b.c.a.a.f.b.d dVarE = gVar4.e(i3);
                List<Integer> listX = dVarE.x();
                int iE0 = dVarE.e0();
                if (dVarE instanceof b.c.a.a.f.b.a) {
                    b.c.a.a.f.b.a aVar = (b.c.a.a.f.b.a) dVarE;
                    if (aVar.U()) {
                        String[] strArrW = aVar.W();
                        for (int i4 = 0; i4 < listX.size() && i4 < aVar.z(); i4++) {
                            this.f2232e.add(new b.c.a.a.c.f(strArrW[i4 % strArrW.length], dVarE.I(), dVarE.p0(), dVarE.k0(), dVarE.C(), listX.get(i4).intValue()));
                        }
                        if (aVar.N() != null) {
                            this.f2232e.add(new b.c.a.a.c.f(dVarE.N(), b.c.a.a.c.e.c.NONE, Float.NaN, Float.NaN, null, 1122867));
                        }
                        gVar2 = gVar4;
                    } else {
                        if (dVarE instanceof b.c.a.a.f.b.g) {
                            gVar3 = (b.c.a.a.f.b.g) dVarE;
                            for (i2 = 0; i2 < listX.size() && i2 < iE0; i2++) {
                                this.f2232e.add(new b.c.a.a.c.f(gVar3.l0(i2).g(), dVarE.I(), dVarE.p0(), dVarE.k0(), dVarE.C(), listX.get(i2).intValue()));
                            }
                            if (gVar3.N() != null) {
                                this.f2232e.add(new b.c.a.a.c.f(dVarE.N(), b.c.a.a.c.e.c.NONE, Float.NaN, Float.NaN, null, 1122867));
                            }
                        } else if (dVarE instanceof b.c.a.a.f.b.c) {
                            cVar = (b.c.a.a.f.b.c) dVarE;
                            if (cVar.q0() != 1122867) {
                                int iQ0 = cVar.q0();
                                int iX = cVar.X();
                                this.f2232e.add(new b.c.a.a.c.f(null, dVarE.I(), dVarE.p0(), dVarE.k0(), dVarE.C(), iQ0));
                                this.f2232e.add(new b.c.a.a.c.f(dVarE.N(), dVarE.I(), dVarE.p0(), dVarE.k0(), dVarE.C(), iX));
                            } else {
                                for (i = 0; i < listX.size() && i < iE0; i++) {
                                    if (i < listX.size() - 1 || i >= iE0 - 1) {
                                        strN = gVar.e(i3).N();
                                    } else {
                                        strN = null;
                                    }
                                    this.f2232e.add(new b.c.a.a.c.f(strN, dVarE.I(), dVarE.p0(), dVarE.k0(), dVarE.C(), listX.get(i).intValue()));
                                }
                            }
                        } else {
                            while (i < listX.size()) {
                                if (i < listX.size() - 1) {
                                    strN = gVar.e(i3).N();
                                } else {
                                    strN = gVar.e(i3).N();
                                }
                                this.f2232e.add(new b.c.a.a.c.f(strN, dVarE.I(), dVarE.p0(), dVarE.k0(), dVarE.C(), listX.get(i).intValue()));
                            }
                        }
                        gVar2 = gVar;
                    }
                } else {
                    if (dVarE instanceof b.c.a.a.f.b.g) {
                        gVar3 = (b.c.a.a.f.b.g) dVarE;
                        while (i2 < listX.size()) {
                            this.f2232e.add(new b.c.a.a.c.f(gVar3.l0(i2).g(), dVarE.I(), dVarE.p0(), dVarE.k0(), dVarE.C(), listX.get(i2).intValue()));
                        }
                        if (gVar3.N() != null) {
                            this.f2232e.add(new b.c.a.a.c.f(dVarE.N(), b.c.a.a.c.e.c.NONE, Float.NaN, Float.NaN, null, 1122867));
                        }
                    } else if (dVarE instanceof b.c.a.a.f.b.c) {
                        cVar = (b.c.a.a.f.b.c) dVarE;
                        if (cVar.q0() != 1122867) {
                            int iQ1 = cVar.q0();
                            int iX2 = cVar.X();
                            this.f2232e.add(new b.c.a.a.c.f(null, dVarE.I(), dVarE.p0(), dVarE.k0(), dVarE.C(), iQ1));
                            this.f2232e.add(new b.c.a.a.c.f(dVarE.N(), dVarE.I(), dVarE.p0(), dVarE.k0(), dVarE.C(), iX2));
                        } else {
                            while (i < listX.size()) {
                                if (i < listX.size() - 1) {
                                    strN = gVar.e(i3).N();
                                } else {
                                    strN = gVar.e(i3).N();
                                }
                                this.f2232e.add(new b.c.a.a.c.f(strN, dVarE.I(), dVarE.p0(), dVarE.k0(), dVarE.C(), listX.get(i).intValue()));
                            }
                        }
                    } else {
                        while (i < listX.size()) {
                            if (i < listX.size() - 1) {
                                strN = gVar.e(i3).N();
                            } else {
                                strN = gVar.e(i3).N();
                            }
                            this.f2232e.add(new b.c.a.a.c.f(strN, dVarE.I(), dVarE.p0(), dVarE.k0(), dVarE.C(), listX.get(i).intValue()));
                        }
                    }
                    gVar2 = gVar;
                }
                i3++;
                gVar4 = gVar2;
            }
            if (this.f2231d.o() != null) {
                Collections.addAll(this.f2232e, this.f2231d.o());
            }
            this.f2231d.G(this.f2232e);
        }
        Typeface typefaceC = this.f2231d.c();
        if (typefaceC != null) {
            this.f2229b.setTypeface(typefaceC);
        }
        this.f2229b.setTextSize(this.f2231d.b());
        this.f2229b.setColor(this.f2231d.a());
        this.f2231d.i(this.f2229b, this.f2240a);
    }

    protected void b(Canvas canvas, float f2, float f3, b.c.a.a.c.f fVar, b.c.a.a.c.e eVar) {
        int i = fVar.f2195f;
        if (i == 1122868 || i == 1122867 || i == 0) {
            return;
        }
        int iSave = canvas.save();
        b.c.a.a.c.e.c cVarP = fVar.f2191b;
        if (cVarP == b.c.a.a.c.e.c.DEFAULT) {
            cVarP = eVar.p();
        }
        this.f2230c.setColor(fVar.f2195f);
        float fE = b.c.a.a.i.i.e(Float.isNaN(fVar.f2192c) ? eVar.s() : fVar.f2192c);
        float f4 = fE / 2.0f;
        int i2 = a.f2237d[cVarP.ordinal()];
        if (i2 == 3 || i2 == 4) {
            this.f2230c.setStyle(Paint.Style.FILL);
            canvas.drawCircle(f2 + f4, f3, f4, this.f2230c);
        } else if (i2 == 5) {
            this.f2230c.setStyle(Paint.Style.FILL);
            canvas.drawRect(f2, f3 - f4, f2 + fE, f3 + f4, this.f2230c);
        } else if (i2 == 6) {
            float fE2 = b.c.a.a.i.i.e(Float.isNaN(fVar.f2193d) ? eVar.r() : fVar.f2193d);
            DashPathEffect dashPathEffectQ = fVar.f2194e;
            if (dashPathEffectQ == null) {
                dashPathEffectQ = eVar.q();
            }
            this.f2230c.setStyle(Paint.Style.STROKE);
            this.f2230c.setStrokeWidth(fE2);
            this.f2230c.setPathEffect(dashPathEffectQ);
            this.g.reset();
            this.g.moveTo(f2, f3);
            this.g.lineTo(f2 + fE, f3);
            canvas.drawPath(this.g, this.f2230c);
        }
        canvas.restoreToCount(iSave);
    }

    protected void c(Canvas canvas, float f2, float f3, String str) {
        canvas.drawText(str, f2, f3, this.f2229b);
    }

    public Paint d() {
        return this.f2229b;
    }

    public void e(Canvas canvas) {
        float f2;
        float fM;
        float f3;
        float f4;
        List<Boolean> list;
        List<b.c.a.a.i.b> list2;
        int i;
        float f5;
        float f6;
        float f7;
        float f8;
        float fJ;
        float f9;
        b.c.a.a.c.e.b bVar;
        b.c.a.a.c.f fVar;
        float fD;
        double d2;
        if (this.f2231d.f()) {
            Typeface typefaceC = this.f2231d.c();
            if (typefaceC != null) {
                this.f2229b.setTypeface(typefaceC);
            }
            this.f2229b.setTextSize(this.f2231d.b());
            this.f2229b.setColor(this.f2231d.a());
            float fL = b.c.a.a.i.i.l(this.f2229b, this.f2233f);
            float fN = b.c.a.a.i.i.n(this.f2229b, this.f2233f) + b.c.a.a.i.i.e(this.f2231d.C());
            float fA = fL - (b.c.a.a.i.i.a(this.f2229b, "ABC") / 2.0f);
            b.c.a.a.c.f[] fVarArrN = this.f2231d.n();
            float fE = b.c.a.a.i.i.e(this.f2231d.t());
            float fE2 = b.c.a.a.i.i.e(this.f2231d.B());
            b.c.a.a.c.e.EnumC0079e enumC0079eY = this.f2231d.y();
            b.c.a.a.c.e.d dVarU = this.f2231d.u();
            b.c.a.a.c.e.g gVarA = this.f2231d.A();
            b.c.a.a.c.e.b bVarM = this.f2231d.m();
            float fE3 = b.c.a.a.i.i.e(this.f2231d.s());
            float fE4 = b.c.a.a.i.i.e(this.f2231d.z());
            float fE5 = this.f2231d.e();
            float fD2 = this.f2231d.d();
            int i2 = a.f2234a[dVarU.ordinal()];
            float f10 = fE4;
            float f11 = fE2;
            if (i2 == 1) {
                fL = fL;
                f2 = fN;
                if (enumC0079eY != b.c.a.a.c.e.EnumC0079e.VERTICAL) {
                    fD2 += this.f2240a.h();
                }
                fM = bVarM == b.c.a.a.c.e.b.RIGHT_TO_LEFT ? fD2 + this.f2231d.x : fD2;
            } else if (i2 == 2) {
                fL = fL;
                f2 = fN;
                fM = (enumC0079eY == b.c.a.a.c.e.EnumC0079e.VERTICAL ? this.f2240a.m() : this.f2240a.i()) - fD2;
                if (bVarM == b.c.a.a.c.e.b.LEFT_TO_RIGHT) {
                    fM -= this.f2231d.x;
                }
            } else if (i2 != 3) {
                fL = fL;
                f2 = fN;
                fM = 0.0f;
            } else {
                b.c.a.a.c.e.EnumC0079e enumC0079e = b.c.a.a.c.e.EnumC0079e.VERTICAL;
                float fM2 = enumC0079eY == enumC0079e ? this.f2240a.m() / 2.0f : this.f2240a.h() + (this.f2240a.k() / 2.0f);
                b.c.a.a.c.e.b bVar2 = b.c.a.a.c.e.b.LEFT_TO_RIGHT;
                f2 = fN;
                fM = fM2 + (bVarM == bVar2 ? fD2 : -fD2);
                if (enumC0079eY == enumC0079e) {
                    double d3 = fM;
                    if (bVarM == bVar2) {
                        double d4 = -this.f2231d.x;
                        Double.isNaN(d4);
                        double d5 = fD2;
                        Double.isNaN(d5);
                        d2 = (d4 / 2.0d) + d5;
                    } else {
                        double d6 = this.f2231d.x;
                        Double.isNaN(d6);
                        double d7 = fD2;
                        Double.isNaN(d7);
                        d2 = (d6 / 2.0d) - d7;
                    }
                    Double.isNaN(d3);
                    fM = (float) (d3 + d2);
                } else {
                    fL = fL;
                }
            }
            int i3 = a.f2236c[enumC0079eY.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    return;
                }
                int i4 = a.f2235b[gVarA.ordinal()];
                if (i4 == 1) {
                    fJ = (dVarU == b.c.a.a.c.e.d.CENTER ? 0.0f : this.f2240a.j()) + fE5;
                } else if (i4 == 2) {
                    fJ = (dVarU == b.c.a.a.c.e.d.CENTER ? this.f2240a.l() : this.f2240a.f()) - (this.f2231d.y + fE5);
                } else if (i4 != 3) {
                    fJ = 0.0f;
                } else {
                    float fL2 = this.f2240a.l() / 2.0f;
                    b.c.a.a.c.e eVar = this.f2231d;
                    fJ = (fL2 - (eVar.y / 2.0f)) + eVar.e();
                }
                float f12 = fJ;
                boolean z = false;
                int i5 = 0;
                float f13 = 0.0f;
                while (i5 < fVarArrN.length) {
                    b.c.a.a.c.f fVar2 = fVarArrN[i5];
                    boolean z2 = fVar2.f2191b != b.c.a.a.c.e.c.NONE;
                    float fE6 = Float.isNaN(fVar2.f2192c) ? fE3 : b.c.a.a.i.i.e(fVar2.f2192c);
                    if (z2) {
                        b.c.a.a.c.e.b bVar3 = b.c.a.a.c.e.b.LEFT_TO_RIGHT;
                        fD = bVarM == bVar3 ? fM + f13 : fM - (fE6 - f13);
                        f9 = fM;
                        bVar = bVarM;
                        b(canvas, fD, f12 + fA, fVar2, this.f2231d);
                        if (bVar == bVar3) {
                            fD += fE6;
                        }
                        fVar = fVar2;
                    } else {
                        f9 = fM;
                        bVar = bVarM;
                        fVar = fVar2;
                        fD = f9;
                    }
                    String str = fVar.f2190a;
                    if (str != null) {
                        if (z2 && !z) {
                            fD += bVar == b.c.a.a.c.e.b.LEFT_TO_RIGHT ? fE : -fE;
                        } else if (z) {
                            fD = f9;
                        }
                        if (bVar == b.c.a.a.c.e.b.RIGHT_TO_LEFT) {
                            fD -= b.c.a.a.i.i.d(this.f2229b, str);
                        }
                        float f14 = fD;
                        if (z) {
                            f12 += fL + f2;
                            c(canvas, f14, f12 + fL, fVar.f2190a);
                        } else {
                            c(canvas, f14, f12 + fL, fVar.f2190a);
                        }
                        f12 += fL + f2;
                        f13 = 0.0f;
                    } else {
                        f13 += fE6 + f10;
                        z = true;
                    }
                    i5++;
                    bVarM = bVar;
                    f10 = f10;
                    fA = fA;
                    fM = f9;
                }
                return;
            }
            float f15 = fM;
            float f16 = f10;
            List<b.c.a.a.i.b> listL = this.f2231d.l();
            List<b.c.a.a.i.b> listK = this.f2231d.k();
            List<Boolean> listJ = this.f2231d.j();
            int i6 = a.f2235b[gVarA.ordinal()];
            if (i6 != 1) {
                if (i6 != 2) {
                    fE5 = i6 != 3 ? 0.0f : fE5 + ((this.f2240a.l() - this.f2231d.y) / 2.0f);
                } else {
                    fE5 = (this.f2240a.l() - fE5) - this.f2231d.y;
                }
            }
            int length = fVarArrN.length;
            float f17 = f15;
            int i7 = 0;
            int i8 = 0;
            while (i7 < length) {
                float f18 = f16;
                b.c.a.a.c.f fVar3 = fVarArrN[i7];
                float f19 = f17;
                int i9 = length;
                boolean z3 = fVar3.f2191b != b.c.a.a.c.e.c.NONE;
                float fE7 = Float.isNaN(fVar3.f2192c) ? fE3 : b.c.a.a.i.i.e(fVar3.f2192c);
                if (i7 >= listJ.size() || !listJ.get(i7).booleanValue()) {
                    f3 = f19;
                    f4 = fE5;
                } else {
                    f4 = fE5 + fL + f2;
                    f3 = f15;
                }
                if (f3 == f15 && dVarU == b.c.a.a.c.e.d.CENTER && i8 < listL.size()) {
                    f3 += (bVarM == b.c.a.a.c.e.b.RIGHT_TO_LEFT ? listL.get(i8).f2244c : -listL.get(i8).f2244c) / 2.0f;
                    i8++;
                }
                int i10 = i8;
                boolean z4 = fVar3.f2190a == null;
                if (z3) {
                    if (bVarM == b.c.a.a.c.e.b.RIGHT_TO_LEFT) {
                        f3 -= fE7;
                    }
                    float f20 = f3;
                    list2 = listL;
                    i = i7;
                    list = listJ;
                    b(canvas, f20, f4 + fA, fVar3, this.f2231d);
                    f3 = bVarM == b.c.a.a.c.e.b.LEFT_TO_RIGHT ? f20 + fE7 : f20;
                } else {
                    list = listJ;
                    list2 = listL;
                    i = i7;
                }
                if (z4) {
                    f5 = f11;
                    if (bVarM == b.c.a.a.c.e.b.RIGHT_TO_LEFT) {
                        f6 = f18;
                        f7 = -f6;
                    } else {
                        f6 = f18;
                        f7 = f6;
                    }
                    f17 = f3 + f7;
                } else {
                    if (z3) {
                        f3 += bVarM == b.c.a.a.c.e.b.RIGHT_TO_LEFT ? -fE : fE;
                    }
                    b.c.a.a.c.e.b bVar4 = b.c.a.a.c.e.b.RIGHT_TO_LEFT;
                    if (bVarM == bVar4) {
                        f3 -= listK.get(i).f2244c;
                    }
                    c(canvas, f3, f4 + fL, fVar3.f2190a);
                    if (bVarM == b.c.a.a.c.e.b.LEFT_TO_RIGHT) {
                        f3 += listK.get(i).f2244c;
                    }
                    if (bVarM == bVar4) {
                        f5 = f11;
                        f8 = -f5;
                    } else {
                        f5 = f11;
                        f8 = f5;
                    }
                    f17 = f3 + f8;
                    f6 = f18;
                }
                f11 = f5;
                f16 = f6;
                i7 = i + 1;
                fE5 = f4;
                length = i9;
                i8 = i10;
                listL = list2;
                listJ = list;
            }
        }
    }
}
