package com.jbs.hk.c.chart;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.jbs.hk.c.database.Hkb_category;
import com.jbs.hk.c.k.n;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: C4092g.java */
/* JADX INFO: loaded from: classes2.dex */
public class i extends d {
    private float A;
    private Paint B;
    private int C;
    private ArrayList<b> D;
    private b E;
    private boolean F;
    private Bitmap G;
    private double H;
    private double I;
    private int J;
    private String t;
    private Rect u;
    private double v;
    private double w;
    private float x;
    private float y;
    private float z;

    public i(e eVar) {
        super(eVar);
        this.F = true;
    }

    private float c(int[] iArr, float f2) {
        if (f2 < 0.0f) {
            iArr[0] = 1;
            iArr[1] = 1;
            iArr[2] = 1;
            return Math.abs(f2);
        }
        if (f2 >= 0.0f && f2 < 90.0f) {
            iArr[0] = 1;
            iArr[1] = -1;
            iArr[2] = 2;
            return f2;
        }
        if (f2 >= 90.0f && f2 < 180.0f) {
            iArr[0] = 1;
            iArr[1] = -1;
            iArr[2] = 3;
            return f2;
        }
        float f3 = f2 + 180.0f;
        iArr[2] = 4;
        iArr[1] = 1;
        iArr[0] = -1;
        return f3;
    }

    private void d(double d2, double d3, double d4, int i, int i2, int i3) {
        double d5;
        double d6;
        double d7;
        double d8;
        PointF pointF;
        i iVar = this;
        int[] iArr = new int[2];
        double dWidth = iVar.u.width();
        iVar.e(i3, iArr);
        Hashtable hashtable = new Hashtable();
        double d9 = Double.MAX_VALUE;
        int i4 = 0;
        float f2 = 2.0f;
        boolean z = false;
        boolean z2 = false;
        double d10 = dWidth;
        while (true) {
            double d11 = d4 + dWidth;
            int[] iArr2 = iArr;
            double d12 = iVar.f10130e;
            double d13 = d10;
            double d14 = i;
            Double.isNaN(d14);
            Double.isNaN(d12);
            double dWidth2 = iArr2[0] * (iVar.u.width() / 2);
            Double.isNaN(dWidth2);
            d5 = d12 + (d14 * d3 * d11) + dWidth2;
            double d15 = iVar.f10131f;
            double d16 = dWidth;
            double d17 = i2;
            Double.isNaN(d17);
            Double.isNaN(d15);
            double d18 = d15 - ((d17 * d2) * d11);
            double dHeight = iArr2[1] * (iVar.u.height() / 2);
            Double.isNaN(dHeight);
            d6 = d18 + dHeight;
            i4++;
            double d19 = iVar.f10131f;
            Double.isNaN(d19);
            double dPow = Math.pow(d6 - d19, 2.0d);
            double d20 = iVar.f10130e;
            Double.isNaN(d20);
            double dSqrt = Math.sqrt(dPow + Math.pow(d5 - d20, 2.0d)) - d4;
            if (dSqrt > 0.02d || dSqrt < -0.02d) {
                hashtable.put(Double.valueOf(dSqrt), new PointF((float) d5, (float) d6));
                if (dSqrt < d9) {
                    d9 = dSqrt;
                }
                if (dSqrt > 0.0d) {
                    if (z) {
                        f2 = 2.0f;
                        z = false;
                    }
                    double d21 = f2;
                    Double.isNaN(d21);
                    d7 = d16 / d21;
                    d8 = d16;
                } else {
                    f2 *= 2.0f;
                    double d22 = f2;
                    Double.isNaN(d22);
                    d7 = d13 - (d13 / d22);
                    d8 = d13;
                    z = true;
                }
                if (i4 >= 50) {
                    break;
                }
                d13 = d8;
                dWidth = d7;
            } else {
                dWidth = d16;
                z2 = true;
            }
            if (z2) {
                break;
            }
            iVar = this;
            iArr = iArr2;
            d10 = d13;
        }
        if (!z2 && (pointF = (PointF) hashtable.get(Double.valueOf(d9))) != null) {
            d5 = pointF.x;
            d6 = pointF.y;
        }
        if (i3 == 1) {
            this.v = d5;
            this.w = d6;
            return;
        }
        if (i3 == 2) {
            this.v = d5;
            double dHeight2 = this.u.height();
            Double.isNaN(dHeight2);
            this.w = d6 + dHeight2;
            return;
        }
        if (i3 == 3) {
            double dWidth3 = this.u.width();
            Double.isNaN(dWidth3);
            this.v = d5 - dWidth3;
            double dHeight3 = this.u.height();
            Double.isNaN(dHeight3);
            this.w = d6 + dHeight3;
            return;
        }
        if (i3 == 4) {
            double dWidth4 = this.u.width();
            Double.isNaN(dWidth4);
            this.v = d5 - dWidth4;
            this.w = d6;
        }
    }

    private void e(int i, int[] iArr) {
        if (i == 1) {
            iArr[0] = -1;
            iArr[1] = 1;
            return;
        }
        if (i == 2) {
            iArr[0] = -1;
            iArr[1] = -1;
        } else if (i == 3) {
            iArr[0] = 1;
            iArr[1] = -1;
        } else if (i == 4) {
            iArr[0] = 1;
            iArr[1] = 1;
        }
    }

    private float f() {
        double degrees = Math.toDegrees(Math.asin(this.m.a() / (this.o * 2.0f)));
        double dH = this.D.get(0).h() + (this.D.get(0).i() / 2.0f);
        Double.isNaN(dH);
        double d2 = dH + degrees;
        for (int i = 1; i <= this.C; i++) {
            dH = this.D.get(i).h() + (this.D.get(i).i() / 2.0f);
            Double.isNaN(dH);
            if (dH - degrees < d2) {
                dH = d2 + degrees;
            }
            d2 = dH + degrees;
        }
        return (float) dH;
    }

    private void g() {
        int[] iArr = new int[3];
        double radians = Math.toRadians(c(iArr, this.j + (this.E.i() / 2.0f)));
        double dSin = Math.sin(radians);
        double d2 = this.g + (this.p / 6.0f);
        double d3 = this.f10130e;
        double d4 = iArr[0];
        Double.isNaN(d4);
        Double.isNaN(d2);
        double dCos = d4 * d2 * Math.cos(radians);
        Double.isNaN(d3);
        this.z = (float) (d3 + dCos);
        double d5 = this.f10131f;
        double d6 = iArr[1];
        Double.isNaN(d6);
        Double.isNaN(d2);
        Double.isNaN(d5);
        this.A = (float) (d5 - ((d6 * d2) * dSin));
    }

    @Override // com.jbs.hk.c.chart.d
    public void b() {
        super.b();
        Paint paint = new Paint();
        this.B = paint;
        paint.setAntiAlias(true);
        this.B.setColor(Color.parseColor("#22000000"));
        this.B.setStrokeWidth(2.0f);
        this.u = new Rect();
        if (this.m.f10133b) {
            this.f10141c.setTypeface(Typeface.SANS_SERIF);
            this.f10141c.setTextSize(this.m.c());
            Paint paint2 = this.f10141c;
            String str = this.t;
            paint2.getTextBounds(str, 0, str.length(), this.u);
        }
        g();
        int[] iArr = new int[3];
        double radians = Math.toRadians(c(iArr, f()));
        double dSin = Math.sin(radians);
        double dCos = Math.cos(radians);
        float fA = this.p + (this.m.a() / 2.0f);
        float fA2 = this.p + this.m.a() + 10.0f;
        double d2 = this.f10130e;
        double d3 = iArr[0] * fA;
        Double.isNaN(d3);
        Double.isNaN(d2);
        float f2 = (float) ((d3 * dCos) + d2);
        double d4 = this.f10131f;
        double d5 = iArr[1] * fA;
        Double.isNaN(d5);
        Double.isNaN(d4);
        double d6 = iArr[0] * fA2;
        Double.isNaN(d6);
        Double.isNaN(d2);
        this.v = d2 + (d6 * dCos);
        double d7 = iArr[1] * fA2;
        Double.isNaN(d7);
        Double.isNaN(d4);
        this.w = d4 - (d7 * dSin);
        this.I = ((float) (d4 - (d5 * dSin))) - (this.m.a() / 2.0f);
        this.H = f2 - (this.m.a() / 2.0f);
        double d8 = this.f10130e;
        float f3 = iArr[0];
        float f4 = this.p;
        double d9 = f3 * f4;
        Double.isNaN(d9);
        Double.isNaN(d8);
        this.x = (float) (d8 + (d9 * dCos));
        double d10 = this.f10131f;
        double d11 = iArr[1] * f4;
        Double.isNaN(d11);
        Double.isNaN(d10);
        this.y = (float) (d10 - (d11 * dSin));
        double d12 = this.v;
        double dWidth = this.u.width() / 2.0f;
        Double.isNaN(dWidth);
        this.v = d12 - dWidth;
        double d13 = this.w;
        double dHeight = this.u.height() / 2.0f;
        Double.isNaN(dHeight);
        this.w = d13 + dHeight;
        d(dSin, dCos, fA2, iArr[0], iArr[1], iArr[2]);
        RectF rectF = new RectF();
        rectF.top = ((float) this.w) - this.u.height();
        double d14 = this.v;
        double dWidth2 = this.u.width();
        Double.isNaN(dWidth2);
        rectF.right = (float) (d14 + dWidth2);
        rectF.left = (float) this.v;
        rectF.bottom = (float) this.w;
    }

    public void h(int i, ArrayList<b> arrayList, List<Hkb_category> list) {
        this.D = arrayList;
        this.C = i;
        b bVar = arrayList.get(i);
        this.E = bVar;
        this.j = bVar.h();
        Bitmap bitmapA = arrayList.get(i).a();
        int i2 = (int) this.m.f10132a;
        this.G = com.jbs.hk.c.chart.util.a.a(bitmapA, i2, i2);
        StringBuilder sb = new StringBuilder();
        if (list.get(i).getId().longValue() != -1) {
            sb.append(BuildConfig.FLAVOR);
            sb.append(Math.round(this.E.g()));
            sb.append("%");
        } else {
            sb = new StringBuilder();
            sb.append(BuildConfig.FLAVOR);
            sb.append("Other");
        }
        this.t = sb.toString();
        this.J = i;
    }

    public void i(Canvas canvas) {
        Paint paint = this.l;
        if (paint != null) {
            if (this.F) {
                paint.setColor(this.E.e());
                this.f10141c.setAntiAlias(true);
                this.f10141c.setColor(-7829368);
                this.F = false;
            }
            try {
                this.l.setColor(n.w(com.jbs.hk.c.a.a.o(), this.J));
                canvas.drawLine(this.z, this.A, this.x, this.y, this.B);
                canvas.drawArc(this.k, this.j, this.E.i() + 1.0f, false, this.l);
                canvas.drawBitmap(this.G, (float) this.H, (float) this.I, this.l);
                if (this.m.f10133b) {
                    canvas.drawText(this.t, (float) this.v, (float) this.w, this.f10141c);
                }
                canvas.drawArc(this.r, this.j - 0.5f, this.E.i() + 1.0f, false, this.s);
            } catch (ArrayIndexOutOfBoundsException e2) {
                e2.printStackTrace();
            }
        }
    }

    public float j() {
        float fA = this.m.a() / 2.0f;
        return (float) Math.toDegrees(Math.asin(fA / (this.p + fA)));
    }

    public float k() {
        return this.g - ((this.p / 6.0f) * 1.5f);
    }

    public float l() {
        return this.g + ((this.p / 6.0f) * 1.5f);
    }
}
