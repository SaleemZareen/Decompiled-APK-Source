package b.c.a.a.b;

import com.github.mikephil.charting.data.BarEntry;

/* JADX INFO: compiled from: BarBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends a<b.c.a.a.f.b.a> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f2174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f2175f;
    protected float g;

    public b(int i, int i2, boolean z) {
        super(i);
        this.f2174e = false;
        this.f2175f = false;
        this.g = 1.0f;
        this.f2174e = z;
    }

    protected void d(float f2, float f3, float f4, float f5) {
        float[] fArr = this.f2171b;
        int i = this.f2170a;
        int i2 = i + 1;
        this.f2170a = i2;
        fArr[i] = f2;
        int i3 = i2 + 1;
        this.f2170a = i3;
        fArr[i2] = f3;
        int i4 = i3 + 1;
        this.f2170a = i4;
        fArr[i3] = f4;
        this.f2170a = i4 + 1;
        fArr[i4] = f5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void e(b.c.a.a.f.b.a aVar) {
        float f2;
        float fAbs;
        float fAbs2;
        float f3;
        float fE0 = aVar.e0() * this.f2172c;
        float f4 = this.g / 2.0f;
        for (int i = 0; i < fE0; i++) {
            BarEntry barEntry = (BarEntry) aVar.l0(i);
            if (barEntry != null) {
                float f5 = barEntry.f();
                float fC = barEntry.c();
                float[] fArrJ = barEntry.j();
                if (!this.f2174e || fArrJ == null) {
                    float f6 = f5 - f4;
                    float f7 = f5 + f4;
                    if (this.f2175f) {
                        f2 = fC >= 0.0f ? fC : 0.0f;
                        if (fC > 0.0f) {
                            fC = 0.0f;
                        }
                    } else {
                        float f8 = fC >= 0.0f ? fC : 0.0f;
                        if (fC > 0.0f) {
                            fC = 0.0f;
                        }
                        float f9 = fC;
                        fC = f8;
                        f2 = f9;
                    }
                    if (fC > 0.0f) {
                        fC *= this.f2173d;
                    } else {
                        f2 *= this.f2173d;
                    }
                    d(f6, fC, f7, f2);
                } else {
                    float f10 = -barEntry.g();
                    int i2 = 0;
                    float f11 = 0.0f;
                    while (i2 < fArrJ.length) {
                        float f12 = fArrJ[i2];
                        if (f12 == 0.0f && (f11 == 0.0f || f10 == 0.0f)) {
                            fAbs = f12;
                            fAbs2 = f10;
                            f10 = fAbs;
                        } else if (f12 >= 0.0f) {
                            fAbs = f12 + f11;
                            fAbs2 = f10;
                            f10 = f11;
                            f11 = fAbs;
                        } else {
                            fAbs = Math.abs(f12) + f10;
                            fAbs2 = Math.abs(f12) + f10;
                        }
                        float f13 = f5 - f4;
                        float f14 = f5 + f4;
                        if (this.f2175f) {
                            f3 = f10 >= fAbs ? f10 : fAbs;
                            if (f10 > fAbs) {
                                f10 = fAbs;
                            }
                        } else {
                            float f15 = f10 >= fAbs ? f10 : fAbs;
                            if (f10 > fAbs) {
                                f10 = fAbs;
                            }
                            float f16 = f10;
                            f10 = f15;
                            f3 = f16;
                        }
                        float f17 = this.f2173d;
                        d(f13, f10 * f17, f14, f3 * f17);
                        i2++;
                        f10 = fAbs2;
                    }
                }
            }
        }
        a();
    }

    public void f(float f2) {
        this.g = f2;
    }

    public void g(int i) {
    }

    public void h(boolean z) {
        this.f2175f = z;
    }
}
