package com.jude.rollviewpager.g;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: ShapeHintView.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends LinearLayout implements com.jude.rollviewpager.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView[] f11282f;
    private int g;
    private int h;
    private Drawable i;
    private Drawable j;

    public b(Context context) {
        super(context);
        this.g = 0;
        this.h = 0;
    }

    @Override // com.jude.rollviewpager.a
    public void a(int i, int i2) {
        removeAllViews();
        this.h = 0;
        setOrientation(0);
        if (i2 == 0) {
            setGravity(19);
        } else if (i2 == 1) {
            setGravity(17);
        } else if (i2 == 2) {
            setGravity(21);
        }
        this.g = i;
        this.f11282f = new ImageView[i];
        this.j = b();
        this.i = c();
        for (int i3 = 0; i3 < i; i3++) {
            this.f11282f[i3] = new ImageView(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(10, 0, 10, 0);
            this.f11282f[i3].setLayoutParams(layoutParams);
            this.f11282f[i3].setBackgroundDrawable(this.i);
            addView(this.f11282f[i3]);
        }
        setCurrent(0);
    }

    public abstract Drawable b();

    public abstract Drawable c();

    @Override // com.jude.rollviewpager.a
    public void setCurrent(int i) {
        if (i < 0 || i > this.g - 1) {
            return;
        }
        this.f11282f[this.h].setBackgroundDrawable(this.i);
        this.f11282f[i].setBackgroundDrawable(this.j);
        this.h = i;
    }
}
