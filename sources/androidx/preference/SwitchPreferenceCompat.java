package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.core.content.d.g;

/* JADX INFO: loaded from: classes.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {
    private final a C;
    private CharSequence D;
    private CharSequence E;

    private class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (SwitchPreferenceCompat.this.a(Boolean.valueOf(z))) {
                SwitchPreferenceCompat.this.U(z);
            } else {
                compoundButton.setChecked(!z);
            }
        }
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.C = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.L0, i, i2);
        X(g.o(typedArrayObtainStyledAttributes, e.T0, e.M0));
        W(g.o(typedArrayObtainStyledAttributes, e.S0, e.N0));
        Z(g.o(typedArrayObtainStyledAttributes, e.V0, e.P0));
        Y(g.o(typedArrayObtainStyledAttributes, e.U0, e.Q0));
        V(g.b(typedArrayObtainStyledAttributes, e.R0, e.O0, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public void Y(CharSequence charSequence) {
        this.E = charSequence;
        J();
    }

    public void Z(CharSequence charSequence) {
        this.D = charSequence;
        J();
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.i);
    }
}
