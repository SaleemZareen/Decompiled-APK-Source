package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.core.content.d.g;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class ListPreference extends DialogPreference {
    private String A;
    private String B;
    private CharSequence[] y;
    private CharSequence[] z;

    public ListPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.u, i, i2);
        this.y = g.q(typedArrayObtainStyledAttributes, e.x, e.v);
        this.z = g.q(typedArrayObtainStyledAttributes, e.y, e.w);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, e.E, i, i2);
        this.B = g.o(typedArrayObtainStyledAttributes2, e.l0, e.M);
        typedArrayObtainStyledAttributes2.recycle();
    }

    private int X() {
        return U(this.A);
    }

    @Override // androidx.preference.Preference
    protected Object N(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    public int U(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.z) == null) {
            return -1;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (this.z[length].equals(str)) {
                return length;
            }
        }
        return -1;
    }

    public CharSequence[] V() {
        return this.y;
    }

    public CharSequence W() {
        CharSequence[] charSequenceArr;
        int iX = X();
        if (iX < 0 || (charSequenceArr = this.y) == null) {
            return null;
        }
        return charSequenceArr[iX];
    }

    @Override // androidx.preference.Preference
    public CharSequence p() {
        CharSequence charSequenceW = W();
        String str = this.B;
        if (str == null) {
            return super.p();
        }
        Object[] objArr = new Object[1];
        if (charSequenceW == null) {
            charSequenceW = BuildConfig.FLAVOR;
        }
        objArr[0] = charSequenceW;
        return String.format(str, objArr);
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g.a(context, c.f1794b, R.attr.dialogPreferenceStyle));
    }
}
