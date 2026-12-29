package com.github.mikephil.charting.data;

import android.graphics.Color;
import com.github.mikephil.charting.data.Entry;
import java.util.List;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: BarLineScatterCandleBubbleDataSet.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d<T extends Entry> extends h<T> implements b.c.a.a.f.b.b<T> {
    protected int v;

    public d(List<T> list, String str) {
        super(list, str);
        this.v = Color.rgb(255, 187, R.styleable.AppCompatTheme_windowActionBar);
    }

    @Override // b.c.a.a.f.b.b
    public int Y() {
        return this.v;
    }
}
