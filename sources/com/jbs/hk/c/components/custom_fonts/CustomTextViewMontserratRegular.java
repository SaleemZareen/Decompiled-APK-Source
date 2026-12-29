package com.jbs.hk.c.components.custom_fonts;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.u;
import com.jbs.hk.c.app.MyApplication;
import com.jbs.hk.c.d;

/* JADX INFO: loaded from: classes2.dex */
public class CustomTextViewMontserratRegular extends u {
    private int j;

    public CustomTextViewMontserratRegular(Context context) {
        this(context, null);
    }

    public CustomTextViewMontserratRegular(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomTextViewMontserratRegular(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, d.f10190a, 0, 0);
        try {
            this.j = typedArrayObtainStyledAttributes.getInteger(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            if (isInEditMode()) {
                return;
            }
            setTypeface(MyApplication.j().n(this.j));
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
