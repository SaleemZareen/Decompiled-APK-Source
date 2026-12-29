package com.afollestad.materialdialogs.internal;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.TextView;
import com.afollestad.materialdialogs.e;
import com.afollestad.materialdialogs.h;

/* JADX INFO: loaded from: classes.dex */
public class MDButton extends TextView {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2977f;
    private e g;
    private int h;
    private Drawable i;
    private Drawable j;

    public MDButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2977f = false;
        a(context, attributeSet, 0, 0);
    }

    private void a(Context context, AttributeSet attributeSet, int i, int i2) {
        this.h = context.getResources().getDimensionPixelSize(h.g);
        this.g = e.END;
    }

    void b(boolean z, boolean z2) {
        if (this.f2977f != z || z2) {
            setGravity(z ? this.g.a() | 16 : 17);
            if (Build.VERSION.SDK_INT >= 17) {
                setTextAlignment(z ? this.g.g() : 4);
            }
            com.afollestad.materialdialogs.p.a.t(this, z ? this.i : this.j);
            if (z) {
                setPadding(this.h, getPaddingTop(), this.h, getPaddingBottom());
            }
            this.f2977f = z;
        }
    }

    public void setAllCapsCompat(boolean z) {
        if (Build.VERSION.SDK_INT >= 14) {
            setAllCaps(z);
        } else if (z) {
            setTransformationMethod(new a.a.n.a(getContext()));
        } else {
            setTransformationMethod(null);
        }
    }

    public void setDefaultSelector(Drawable drawable) {
        this.j = drawable;
        if (this.f2977f) {
            return;
        }
        b(false, true);
    }

    public void setStackedGravity(e eVar) {
        this.g = eVar;
    }

    public void setStackedSelector(Drawable drawable) {
        this.i = drawable;
        if (this.f2977f) {
            b(true, true);
        }
    }
}
