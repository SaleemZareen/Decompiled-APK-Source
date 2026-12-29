package com.jbs.hk.c.components;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.appcompat.widget.u;
import com.jbs.hk.c.k.h;

/* JADX INFO: loaded from: classes2.dex */
public class GradientButton extends u {
    private static Typeface j;

    public GradientButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GradientButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (j == null) {
            j = Typeface.createFromAsset(context.getAssets(), "fonts/Lato-Regular.ttf");
        }
        if (i == 1) {
            j = Typeface.createFromAsset(context.getAssets(), "fonts/Lato-Bold.ttf");
        }
        setTypeface(j);
        h.b(context, this, 5);
    }
}
