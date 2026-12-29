package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.core.content.d.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class DialogPreference extends Preference {
    private CharSequence x;

    public DialogPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.h, i, i2);
        String strO = g.o(typedArrayObtainStyledAttributes, e.r, e.i);
        this.x = strO;
        if (strO == null) {
            this.x = u();
        }
        g.o(typedArrayObtainStyledAttributes, e.q, e.j);
        g.c(typedArrayObtainStyledAttributes, e.o, e.k);
        g.o(typedArrayObtainStyledAttributes, e.t, e.l);
        g.o(typedArrayObtainStyledAttributes, e.s, e.m);
        g.n(typedArrayObtainStyledAttributes, e.p, e.n, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void T(int i) {
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g.a(context, c.f1794b, R.attr.dialogPreferenceStyle));
    }
}
