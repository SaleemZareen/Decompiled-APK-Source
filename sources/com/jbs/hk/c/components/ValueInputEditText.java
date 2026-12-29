package com.jbs.hk.c.components;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import androidx.appcompat.widget.i;
import com.jbs.hk.c.app.MyApplication;
import com.jbs.hk.c.d;
import com.jbs.hk.c.helper.g;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public class ValueInputEditText extends i {
    private NumberFormat i;
    private com.jbs.hk.c.helper.i j;

    class a implements TextWatcher {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Context f10179f;
        final /* synthetic */ AttributeSet g;

        a(Context context, AttributeSet attributeSet) {
            this.f10179f = context;
            this.g = attributeSet;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string = editable.toString();
            if (string.contains(",")) {
                string.replaceAll(",", BuildConfig.FLAVOR);
            }
            ValueInputEditText.this.removeTextChangedListener(this);
            try {
                String string2 = editable.toString();
                if (string2.contains(",")) {
                    string2 = string2.replaceAll(",", BuildConfig.FLAVOR);
                }
                Long lValueOf = Long.valueOf(Long.parseLong(string2));
                new DecimalFormat("#,###,###");
                ValueInputEditText.this.setText(((DecimalFormat) ValueInputEditText.this.i).format(lValueOf));
                ValueInputEditText valueInputEditText = ValueInputEditText.this;
                valueInputEditText.setSelection(valueInputEditText.getText().length());
            } catch (NumberFormatException e2) {
                e2.printStackTrace();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            ValueInputEditText.this.addTextChangedListener(this);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            ValueInputEditText.this.setTypeface(MyApplication.j().n(this.f10179f.getTheme().obtainStyledAttributes(this.g, d.f10190a, 0, 0).getInteger(0, 1)));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            ValueInputEditText.this.setTextLocale(ValueInputEditText.this.getResources().getConfiguration().locale);
            if (ValueInputEditText.this.j.n().intValue() != 0) {
                String string = charSequence.toString();
                if (charSequence.length() - 1 >= 0) {
                    if (charSequence.charAt(charSequence.length() - 1) == '.') {
                        ValueInputEditText valueInputEditText = ValueInputEditText.this;
                        valueInputEditText.setFilters(new InputFilter[]{new g(valueInputEditText.j.n().intValue(), charSequence.length() + ValueInputEditText.this.j.n().intValue() + 1, true, BuildConfig.FLAVOR)});
                    } else if (charSequence.charAt(charSequence.length() - 1) != '.' && charSequence.toString().contains(".")) {
                        ValueInputEditText valueInputEditText2 = ValueInputEditText.this;
                        valueInputEditText2.setFilters(new InputFilter[]{new g(valueInputEditText2.j.n().intValue(), charSequence.length() + ValueInputEditText.this.j.n().intValue() + 1, true, BuildConfig.FLAVOR)});
                    } else if (string.length() == 9) {
                        ValueInputEditText valueInputEditText3 = ValueInputEditText.this;
                        valueInputEditText3.setFilters(new InputFilter[]{new g(valueInputEditText3.j.n().intValue(), charSequence.length() + ValueInputEditText.this.j.n().intValue() + 1, false, "012345679 8,")});
                    } else if (string.length() < 9) {
                        if (charSequence.toString().contains(".")) {
                            ValueInputEditText valueInputEditText4 = ValueInputEditText.this;
                            valueInputEditText4.setFilters(new InputFilter[]{new g(valueInputEditText4.j.n().intValue(), charSequence.length() + ValueInputEditText.this.j.n().intValue() + 1, true, BuildConfig.FLAVOR)});
                        } else {
                            ValueInputEditText valueInputEditText5 = ValueInputEditText.this;
                            valueInputEditText5.setFilters(new InputFilter[]{new g(valueInputEditText5.j.n().intValue(), charSequence.length() + 11, true, BuildConfig.FLAVOR)});
                        }
                    }
                }
            }
            if (charSequence.toString().length() <= 0) {
                ValueInputEditText.this.setCursorVisible(false);
            } else {
                ValueInputEditText.this.setSelection(charSequence.length());
                ValueInputEditText.this.setCursorVisible(true);
            }
        }
    }

    public ValueInputEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = NumberFormat.getNumberInstance(Locale.getDefault());
        setInputType(8194);
        this.j = new com.jbs.hk.c.helper.i(context);
        setTypeface(MyApplication.j().n(context.getTheme().obtainStyledAttributes(attributeSet, d.f10190a, 0, 0).getInteger(0, 1)));
        if (this.j.n().intValue() != 0) {
            setFilters(new InputFilter[]{new g(this.j.n().intValue(), 11, true, BuildConfig.FLAVOR)});
        } else {
            setFilters(new InputFilter[]{new g(0, 11, false, "~#^|$%&*!.")});
        }
        addTextChangedListener(new a(context, attributeSet));
    }
}
