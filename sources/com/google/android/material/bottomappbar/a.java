package com.google.android.material.bottomappbar;

import b.d.a.d.b0.f;
import b.d.a.d.b0.m;

/* JADX INFO: compiled from: BottomAppBarTopEdgeTreatment.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends f implements Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f7330f;
    private float g;
    private float h;
    private float i;
    private float j;

    @Override // b.d.a.d.b0.f
    public void c(float f2, float f3, float f4, m mVar) {
        float f5 = this.h;
        if (f5 == 0.0f) {
            mVar.m(f2, 0.0f);
            return;
        }
        float f6 = ((this.g * 2.0f) + f5) / 2.0f;
        float f7 = f4 * this.f7330f;
        float f8 = f3 + this.j;
        float f9 = (this.i * f4) + ((1.0f - f4) * f6);
        if (f9 / f6 >= 1.0f) {
            mVar.m(f2, 0.0f);
            return;
        }
        float f10 = f6 + f7;
        float f11 = f9 + f7;
        float fSqrt = (float) Math.sqrt((f10 * f10) - (f11 * f11));
        float f12 = f8 - fSqrt;
        float f13 = f8 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f11));
        float f14 = 90.0f - degrees;
        mVar.m(f12, 0.0f);
        float f15 = f7 * 2.0f;
        mVar.a(f12 - f7, 0.0f, f12 + f7, f15, 270.0f, degrees);
        mVar.a(f8 - f6, (-f6) - f9, f8 + f6, f6 - f9, 180.0f - f14, (f14 * 2.0f) - 180.0f);
        mVar.a(f13 - f7, 0.0f, f13 + f7, f15, 270.0f - degrees, degrees);
        mVar.m(f2, 0.0f);
    }

    float d() {
        return this.i;
    }

    float e() {
        return this.g;
    }

    float g() {
        return this.f7330f;
    }

    public float h() {
        return this.h;
    }

    void i(float f2) {
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.i = f2;
    }

    void k(float f2) {
        this.g = f2;
    }

    void l(float f2) {
        this.f7330f = f2;
    }

    public void m(float f2) {
        this.h = f2;
    }

    void p(float f2) {
        this.j = f2;
    }
}
