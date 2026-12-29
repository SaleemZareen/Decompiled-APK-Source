package com.afollestad.materialdialogs.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.TextView;
import com.afollestad.materialdialogs.f;
import com.afollestad.materialdialogs.i;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: MDTintHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private static ColorStateList a(Context context, int i) {
        int i2 = f.f2965d;
        return new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{-16842919, -16842908}, new int[0]}, new int[]{com.afollestad.materialdialogs.p.a.l(context, i2), com.afollestad.materialdialogs.p.a.l(context, i2), i});
    }

    private static void b(EditText editText, int i) {
        try {
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            int i2 = declaredField.getInt(editText);
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(editText);
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            Drawable[] drawableArr = {androidx.core.content.a.f(editText.getContext(), i2), androidx.core.content.a.f(editText.getContext(), i2)};
            drawableArr[0].setColorFilter(i, PorterDuff.Mode.SRC_IN);
            drawableArr[1].setColorFilter(i, PorterDuff.Mode.SRC_IN);
            declaredField3.set(obj, drawableArr);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void c(CheckBox checkBox, int i) {
        int iD = com.afollestad.materialdialogs.p.a.d(checkBox.getContext());
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{R.attr.state_enabled, -16842912}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{-16842910, -16842912}, new int[]{-16842910, R.attr.state_checked}}, new int[]{com.afollestad.materialdialogs.p.a.l(checkBox.getContext(), f.f2965d), i, iD, iD});
        if (Build.VERSION.SDK_INT >= 21) {
            checkBox.setButtonTintList(colorStateList);
            return;
        }
        Drawable drawableR = androidx.core.graphics.drawable.a.r(androidx.core.content.a.f(checkBox.getContext(), i.f2975a));
        androidx.core.graphics.drawable.a.o(drawableR, colorStateList);
        checkBox.setButtonDrawable(drawableR);
    }

    public static void d(EditText editText, int i) {
        ColorStateList colorStateListA = a(editText.getContext(), i);
        if (editText instanceof androidx.appcompat.widget.i) {
            ((androidx.appcompat.widget.i) editText).setSupportBackgroundTintList(colorStateListA);
        } else if (Build.VERSION.SDK_INT >= 21) {
            editText.setBackgroundTintList(colorStateListA);
        }
        b(editText, i);
    }

    public static void e(ProgressBar progressBar, int i) {
        f(progressBar, i, false);
    }

    public static void f(ProgressBar progressBar, int i, boolean z) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 21) {
            progressBar.setProgressTintList(colorStateListValueOf);
            progressBar.setSecondaryProgressTintList(colorStateListValueOf);
            if (z) {
                return;
            }
            progressBar.setIndeterminateTintList(colorStateListValueOf);
            return;
        }
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i2 <= 10) {
            mode = PorterDuff.Mode.MULTIPLY;
        }
        if (!z && progressBar.getIndeterminateDrawable() != null) {
            progressBar.getIndeterminateDrawable().setColorFilter(i, mode);
        }
        if (progressBar.getProgressDrawable() != null) {
            progressBar.getProgressDrawable().setColorFilter(i, mode);
        }
    }

    public static void g(RadioButton radioButton, int i) {
        int iD = com.afollestad.materialdialogs.p.a.d(radioButton.getContext());
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{R.attr.state_enabled, -16842912}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{-16842910, -16842912}, new int[]{-16842910, R.attr.state_checked}}, new int[]{com.afollestad.materialdialogs.p.a.l(radioButton.getContext(), f.f2965d), i, iD, iD});
        if (Build.VERSION.SDK_INT >= 21) {
            radioButton.setButtonTintList(colorStateList);
            return;
        }
        Drawable drawableR = androidx.core.graphics.drawable.a.r(androidx.core.content.a.f(radioButton.getContext(), i.f2976b));
        androidx.core.graphics.drawable.a.o(drawableR, colorStateList);
        radioButton.setButtonDrawable(drawableR);
    }
}
