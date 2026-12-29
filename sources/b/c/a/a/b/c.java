package b.c.a.a.b;

import com.github.mikephil.charting.data.BarEntry;

/* JADX INFO: compiled from: HorizontalBarBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends b {
    public c(int i, int i2, boolean z) {
        super(i, i2, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b.c.a.a.b.b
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
                    d(f2, f7, fC, f6);
                } else {
                    float f10 = -barEntry.g();
                    int i2 = 0;
                    float f11 = 0.0f;
                    while (i2 < fArrJ.length) {
                        float f12 = fArrJ[i2];
                        if (f12 >= 0.0f) {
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
                        d(f3 * f17, f14, f10 * f17, f13);
                        i2++;
                        f10 = fAbs2;
                    }
                }
            }
        }
        a();
    }
}
