package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public class SeekBarPreference extends Preference {
    boolean A;
    int x;
    private int y;
    private int z;

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.u0, i, i2);
        this.x = typedArrayObtainStyledAttributes.getInt(e.x0, 0);
        T(typedArrayObtainStyledAttributes.getInt(e.v0, 100));
        U(typedArrayObtainStyledAttributes.getInt(e.y0, 0));
        this.A = typedArrayObtainStyledAttributes.getBoolean(e.w0, true);
        typedArrayObtainStyledAttributes.getBoolean(e.z0, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    protected Object N(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInt(i, 0));
    }

    public final void T(int i) {
        int i2 = this.x;
        if (i < i2) {
            i = i2;
        }
        if (i != this.y) {
            this.y = i;
            J();
        }
    }

    public final void U(int i) {
        if (i != this.z) {
            this.z = Math.min(this.y - this.x, Math.abs(i));
            J();
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.h);
    }
}
