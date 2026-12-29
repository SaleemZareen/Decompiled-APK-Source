package com.github.mikephil.charting.charts;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import b.c.a.a.c.i;

/* JADX INFO: loaded from: classes.dex */
public class BarChart extends a<com.github.mikephil.charting.data.a> implements b.c.a.a.f.a.a {
    protected boolean t0;
    private boolean u0;
    private boolean v0;
    private boolean w0;

    public BarChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.t0 = false;
        this.u0 = true;
        this.v0 = false;
        this.w0 = false;
    }

    @Override // b.c.a.a.f.a.a
    public boolean c() {
        return this.v0;
    }

    @Override // b.c.a.a.f.a.a
    public boolean d() {
        return this.u0;
    }

    @Override // b.c.a.a.f.a.a
    public boolean e() {
        return this.t0;
    }

    @Override // b.c.a.a.f.a.a
    public com.github.mikephil.charting.data.a getBarData() {
        return (com.github.mikephil.charting.data.a) this.g;
    }

    @Override // com.github.mikephil.charting.charts.b
    public b.c.a.a.e.c k(float f2, float f3) {
        if (this.g == 0) {
            Log.e("MPAndroidChart", "Can't select by touch. No data set.");
            return null;
        }
        b.c.a.a.e.c cVarA = getHighlighter().a(f2, f3);
        return (cVarA == null || !e()) ? cVarA : new b.c.a.a.e.c(cVarA.g(), cVarA.i(), cVarA.h(), cVarA.j(), cVarA.c(), -1, cVarA.b());
    }

    @Override // com.github.mikephil.charting.charts.a, com.github.mikephil.charting.charts.b
    protected void n() {
        super.n();
        this.w = new b.c.a.a.h.b(this, this.z, this.y);
        setHighlighter(new b.c.a.a.e.a(this));
        getXAxis().J(0.5f);
        getXAxis().I(0.5f);
    }

    public void setDrawBarShadow(boolean z) {
        this.v0 = z;
    }

    public void setDrawValueAboveBar(boolean z) {
        this.u0 = z;
    }

    public void setFitBars(boolean z) {
        this.w0 = z;
    }

    public void setHighlightFullBarEnabled(boolean z) {
        this.t0 = z;
    }

    @Override // com.github.mikephil.charting.charts.a
    protected void x() {
        if (this.w0) {
            this.n.i(((com.github.mikephil.charting.data.a) this.g).n() - (((com.github.mikephil.charting.data.a) this.g).w() / 2.0f), ((com.github.mikephil.charting.data.a) this.g).m() + (((com.github.mikephil.charting.data.a) this.g).w() / 2.0f));
        } else {
            this.n.i(((com.github.mikephil.charting.data.a) this.g).n(), ((com.github.mikephil.charting.data.a) this.g).m());
        }
        i iVar = this.e0;
        com.github.mikephil.charting.data.a aVar = (com.github.mikephil.charting.data.a) this.g;
        i.a aVar2 = i.a.LEFT;
        iVar.i(aVar.r(aVar2), ((com.github.mikephil.charting.data.a) this.g).p(aVar2));
        i iVar2 = this.f0;
        com.github.mikephil.charting.data.a aVar3 = (com.github.mikephil.charting.data.a) this.g;
        i.a aVar4 = i.a.RIGHT;
        iVar2.i(aVar3.r(aVar4), ((com.github.mikephil.charting.data.a) this.g).p(aVar4));
    }
}
