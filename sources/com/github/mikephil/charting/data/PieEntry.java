package com.github.mikephil.charting.data;

import android.annotation.SuppressLint;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ParcelCreator"})
public class PieEntry extends Entry {
    private String j;

    public PieEntry(float f2) {
        super(0.0f, f2);
    }

    @Override // com.github.mikephil.charting.data.Entry
    @Deprecated
    public float f() {
        Log.i("DEPRECATED", "Pie entries do not have x values");
        return super.f();
    }

    public String g() {
        return this.j;
    }

    public float h() {
        return c();
    }
}
