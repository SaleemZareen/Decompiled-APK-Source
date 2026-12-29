package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.core.content.d.g;

/* JADX INFO: loaded from: classes.dex */
public class SwitchPreference extends TwoStatePreference {
    private final a C;
    private CharSequence D;
    private CharSequence E;

    private class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (SwitchPreference.this.a(Boolean.valueOf(z))) {
                SwitchPreference.this.U(z);
            } else {
                compoundButton.setChecked(!z);
            }
        }
    }

    public SwitchPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.C = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.A0, i, i2);
        X(g.o(typedArrayObtainStyledAttributes, e.I0, e.B0));
        W(g.o(typedArrayObtainStyledAttributes, e.H0, e.C0));
        Z(g.o(typedArrayObtainStyledAttributes, e.K0, e.E0));
        Y(g.o(typedArrayObtainStyledAttributes, e.J0, e.F0));
        V(g.b(typedArrayObtainStyledAttributes, e.G0, e.D0, false));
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

    public SwitchPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public SwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g.a(context, c.j, R.attr.switchPreferenceStyle));
    }
}
