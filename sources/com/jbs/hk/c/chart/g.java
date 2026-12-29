package com.jbs.hk.c.chart;

import android.graphics.Paint;
import com.jbs.hk.c.chart.a;
import java.util.ArrayList;

/* JADX INFO: compiled from: C4089d.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g<T extends a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f10139a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f10140b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Paint f10141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f10142d;

    public g() {
        Paint paint = new Paint();
        this.f10141c = paint;
        this.f10142d = true;
        paint.setColor(-16777216);
        new ArrayList();
    }

    public void a(int i, int i2) {
        if (this.f10142d) {
            this.f10142d = false;
            this.f10139a = i;
            this.f10140b = i2;
        }
    }
}
