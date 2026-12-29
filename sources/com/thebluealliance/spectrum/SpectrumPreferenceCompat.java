package com.thebluealliance.spectrum;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.DialogPreference;

/* JADX INFO: loaded from: classes2.dex */
public class SpectrumPreferenceCompat extends DialogPreference {
    private int y;

    public SpectrumPreferenceCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.y = 0;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, d.f11361f, 0, 0);
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(d.h, 0);
            if (resourceId != 0) {
                h().getResources().getIntArray(resourceId);
            }
            typedArrayObtainStyledAttributes.getBoolean(d.g, true);
            this.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(d.f11360e, 0);
            typedArrayObtainStyledAttributes.getInt(d.f11359d, -1);
            typedArrayObtainStyledAttributes.recycle();
            T(c.f11355c);
            Q(c.f11354b);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // androidx.preference.Preference
    protected Object N(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInteger(i, -16777216));
    }
}
