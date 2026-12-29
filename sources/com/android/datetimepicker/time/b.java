package com.android.datetimepicker.time;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* JADX INFO: compiled from: CircleView.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f3019f;
    private boolean g;
    private int h;
    private int i;
    private float j;
    private float k;
    private boolean l;
    private boolean m;
    private int n;
    private int o;
    private int p;

    public b(Context context) {
        super(context);
        Paint paint = new Paint();
        this.f3019f = paint;
        Resources resources = context.getResources();
        this.h = resources.getColor(R.color.white);
        this.i = resources.getColor(com.android.datetimepicker.b.f3010b);
        paint.setAntiAlias(true);
        this.l = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (getWidth() == 0 || !this.l) {
            return;
        }
        if (!this.m) {
            this.n = getWidth() / 2;
            int height = getHeight() / 2;
            this.o = height;
            int iMin = (int) (Math.min(this.n, height) * this.j);
            this.p = iMin;
            if (!this.g) {
                this.o -= ((int) (iMin * this.k)) / 2;
            }
            this.m = true;
        }
        this.f3019f.setColor(this.h);
        canvas.drawCircle(this.n, this.o, this.p, this.f3019f);
        this.f3019f.setColor(this.i);
        canvas.drawCircle(this.n, this.o, 2.0f, this.f3019f);
    }
}
