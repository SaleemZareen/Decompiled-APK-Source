package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class TwoStatePreference extends Preference {
    private boolean A;
    private boolean B;
    private CharSequence x;
    private CharSequence y;
    protected boolean z;

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // androidx.preference.Preference
    protected Object N(TypedArray typedArray, int i) {
        return Boolean.valueOf(typedArray.getBoolean(i, false));
    }

    @Override // androidx.preference.Preference
    public boolean R() {
        boolean z;
        if (this.B) {
            z = this.z;
        } else {
            z = !this.z;
        }
        return z || super.R();
    }

    public boolean T() {
        return this.z;
    }

    public void U(boolean z) {
        boolean z2 = this.z != z;
        if (z2 || !this.A) {
            this.z = z;
            this.A = true;
            P(z);
            if (z2) {
                L(R());
                J();
            }
        }
    }

    public void V(boolean z) {
        this.B = z;
    }

    public void W(CharSequence charSequence) {
        this.y = charSequence;
        if (T()) {
            return;
        }
        J();
    }

    public void X(CharSequence charSequence) {
        this.x = charSequence;
        if (T()) {
            J();
        }
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
