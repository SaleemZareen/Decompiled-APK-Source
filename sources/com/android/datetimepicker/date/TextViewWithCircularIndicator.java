package com.android.datetimepicker.date;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.TextView;
import com.android.datetimepicker.b;
import com.android.datetimepicker.c;
import com.android.datetimepicker.d;

/* JADX INFO: loaded from: classes.dex */
public class TextViewWithCircularIndicator extends TextView {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Paint f3016f;
    private final int g;
    private final String h;
    private boolean i;

    public TextViewWithCircularIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3016f = new Paint();
        Resources resources = context.getResources();
        this.g = resources.getColor(b.f3009a);
        resources.getDimensionPixelOffset(c.f3012a);
        this.h = context.getResources().getString(d.f3013a);
        a();
    }

    private void a() {
        this.f3016f.setFakeBoldText(true);
        this.f3016f.setAntiAlias(true);
        this.f3016f.setColor(this.g);
        this.f3016f.setTextAlign(Paint.Align.CENTER);
        this.f3016f.setStyle(Paint.Style.FILL);
        this.f3016f.setAlpha(60);
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        CharSequence text = getText();
        return this.i ? String.format(this.h, text) : text;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.i) {
            int width = getWidth();
            int height = getHeight();
            canvas.drawCircle(width / 2, height / 2, Math.min(width, height) / 2, this.f3016f);
        }
    }
}
