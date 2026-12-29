package com.jbs.hk.c.components.custom_fonts;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import androidx.appcompat.widget.u;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public class LoginNameEditText extends u {
    private static Typeface j;

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            for (int i = 0; i < editable.toString().length(); i++) {
                if (!Character.isLetterOrDigit(editable.charAt(i)) && LoginNameEditText.this.getText().charAt(i) != ' ') {
                    editable.replace(i, i + 1, BuildConfig.FLAVOR);
                }
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            LoginNameEditText.this.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50)});
        }
    }

    public LoginNameEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        f();
    }

    private void f() {
        addTextChangedListener(new a());
    }

    public LoginNameEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (j == null) {
            j = Typeface.createFromAsset(context.getAssets(), "fonts/Poppins-Medium.otf");
        }
        setTypeface(j);
        f();
    }
}
