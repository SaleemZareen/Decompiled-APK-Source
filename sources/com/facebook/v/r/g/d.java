package com.facebook.v.r.g;

import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: SensitiveUserDataUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    private static boolean a(TextView textView) {
        String strReplaceAll = f.j(textView).replaceAll("\\s", BuildConfig.FLAVOR);
        int length = strReplaceAll.length();
        if (length < 12 || length > 19) {
            return false;
        }
        int i = 0;
        boolean z = false;
        for (int i2 = length - 1; i2 >= 0; i2--) {
            char cCharAt = strReplaceAll.charAt(i2);
            if (cCharAt < '0' || cCharAt > '9') {
                return false;
            }
            int i3 = cCharAt - '0';
            if (z && (i3 = i3 * 2) > 9) {
                i3 = (i3 % 10) + 1;
            }
            i += i3;
            z = !z;
        }
        return i % 10 == 0;
    }

    private static boolean b(TextView textView) {
        if (textView.getInputType() == 32) {
            return true;
        }
        String strJ = f.j(textView);
        if (strJ == null || strJ.length() == 0) {
            return false;
        }
        return Patterns.EMAIL_ADDRESS.matcher(strJ).matches();
    }

    private static boolean c(TextView textView) {
        if (textView.getInputType() == 128) {
            return true;
        }
        return textView.getTransformationMethod() instanceof PasswordTransformationMethod;
    }

    private static boolean d(TextView textView) {
        return textView.getInputType() == 96;
    }

    private static boolean e(TextView textView) {
        return textView.getInputType() == 3;
    }

    private static boolean f(TextView textView) {
        return textView.getInputType() == 112;
    }

    public static boolean g(View view) {
        if (!(view instanceof TextView)) {
            return false;
        }
        TextView textView = (TextView) view;
        return c(textView) || a(textView) || d(textView) || f(textView) || e(textView) || b(textView);
    }
}
