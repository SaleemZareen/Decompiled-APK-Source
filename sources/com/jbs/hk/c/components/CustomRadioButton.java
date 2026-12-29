package com.jbs.hk.c.components;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;

/* JADX INFO: loaded from: classes2.dex */
public class CustomRadioButton extends AppCompatRadioButton {
    private Typeface i;

    public CustomRadioButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (this.i == null) {
            this.i = Typeface.createFromAsset(context.getAssets(), "fonts/Poppins-Regular.otf");
        }
        setTypeface(this.i);
        setTextColor(-16777216);
    }

    private void a(boolean z) {
        if (Build.VERSION.SDK_INT < 16 || z) {
            return;
        }
        Color.argb(255, 236, 236, 236);
        Color.argb(255, 0, 0, 0);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        a(z);
    }
}
