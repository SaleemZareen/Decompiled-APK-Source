package com.jbs.hk.c.k;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.jbs.hk.c.R;

/* JADX INFO: compiled from: GradientUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {
    public static void a(Context context, LinearLayout linearLayout, int i) {
        new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{androidx.core.content.a.d(context, R.color.end_gradient_color), androidx.core.content.a.d(context, R.color.start_gradient_color)}).setCornerRadius(i);
        linearLayout.setBackgroundColor(androidx.core.content.a.d(context, R.color.colorPrimaryDark));
    }

    public static void b(Context context, TextView textView, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{androidx.core.content.a.d(context, R.color.start_gradient_color), androidx.core.content.a.d(context, R.color.end_gradient_color)});
        gradientDrawable.setCornerRadius(i);
        textView.setBackground(gradientDrawable);
    }
}
