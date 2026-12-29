package com.github.mikephil.charting.data;

import android.graphics.Color;
import java.util.List;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: BarDataSet.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends d<BarEntry> implements b.c.a.a.f.b.a {
    private int A;
    private int B;
    private String[] C;
    private int w;
    private int x;
    private float y;
    private int z;

    public b(List<BarEntry> list, String str) {
        super(list, str);
        this.w = 1;
        this.x = Color.rgb(215, 215, 215);
        this.y = 0.0f;
        this.z = -16777216;
        this.A = R.styleable.AppCompatTheme_windowFixedWidthMajor;
        this.B = 0;
        this.C = new String[]{"Stack"};
        this.v = Color.rgb(0, 0, 0);
        D0(list);
        B0(list);
    }

    private void B0(List<BarEntry> list) {
        this.B = 0;
        for (int i = 0; i < list.size(); i++) {
            float[] fArrJ = list.get(i).j();
            if (fArrJ == null) {
                this.B++;
            } else {
                this.B += fArrJ.length;
            }
        }
    }

    private void D0(List<BarEntry> list) {
        for (int i = 0; i < list.size(); i++) {
            float[] fArrJ = list.get(i).j();
            if (fArrJ != null && fArrJ.length > this.w) {
                this.w = fArrJ.length;
            }
        }
    }

    @Override // b.c.a.a.f.b.a
    public int B() {
        return this.z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.mikephil.charting.data.h
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public void v0(BarEntry barEntry) {
        if (barEntry == null || Float.isNaN(barEntry.c())) {
            return;
        }
        if (barEntry.j() == null) {
            if (barEntry.c() < this.s) {
                this.s = barEntry.c();
            }
            if (barEntry.c() > this.r) {
                this.r = barEntry.c();
            }
        } else {
            if ((-barEntry.g()) < this.s) {
                this.s = -barEntry.g();
            }
            if (barEntry.h() > this.r) {
                this.r = barEntry.h();
            }
        }
        w0(barEntry);
    }

    @Override // b.c.a.a.f.b.a
    public int L() {
        return this.A;
    }

    @Override // b.c.a.a.f.b.a
    public float M() {
        return this.y;
    }

    @Override // b.c.a.a.f.b.a
    public boolean U() {
        return this.w > 1;
    }

    @Override // b.c.a.a.f.b.a
    public String[] W() {
        return this.C;
    }

    @Override // b.c.a.a.f.b.a
    public int f() {
        return this.x;
    }

    @Override // b.c.a.a.f.b.a
    public int z() {
        return this.w;
    }
}
