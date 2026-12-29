package com.jbs.hk.c.components;

import android.content.Context;
import android.util.AttributeSet;
import com.jbs.hk.c.components.custom_fonts.CustomTextViewMontserratRegular;
import com.jbs.hk.c.helper.i;

/* JADX INFO: loaded from: classes2.dex */
public class CurrencyTextView extends CustomTextViewMontserratRegular {
    private i k;

    public CurrencyTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = new i(context);
        setText(this.k.P() + " ");
    }
}
