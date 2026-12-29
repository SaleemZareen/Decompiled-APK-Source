package com.jbs.hk.c.components.custom_fonts;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.appcompat.widget.u;

/* JADX INFO: loaded from: classes2.dex */
public class CustomTextViewMontserratMedium extends u {
    private static Typeface j;

    public CustomTextViewMontserratMedium(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomTextViewMontserratMedium(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (j == null) {
            j = Typeface.createFromAsset(context.getAssets(), "fonts/Poppins-Medium.otf");
        }
        setTypeface(j);
    }
}
