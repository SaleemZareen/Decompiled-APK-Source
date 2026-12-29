package com.jude.rollviewpager.g;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.jude.rollviewpager.e;

/* JADX INFO: compiled from: ColorPointHintView.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends b {
    private int k;
    private int l;

    public a(Context context, int i, int i2) {
        super(context);
        this.k = i;
        this.l = i2;
    }

    @Override // com.jude.rollviewpager.g.b
    public Drawable b() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.k);
        gradientDrawable.setCornerRadius(e.a(getContext(), 4.0f));
        gradientDrawable.setSize(e.a(getContext(), 8.0f), e.a(getContext(), 8.0f));
        return gradientDrawable;
    }

    @Override // com.jude.rollviewpager.g.b
    public Drawable c() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.l);
        gradientDrawable.setCornerRadius(e.a(getContext(), 4.0f));
        gradientDrawable.setSize(e.a(getContext(), 8.0f), e.a(getContext(), 8.0f));
        return gradientDrawable;
    }
}
