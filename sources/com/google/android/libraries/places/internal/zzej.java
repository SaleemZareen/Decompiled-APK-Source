package com.google.android.libraries.places.internal;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzej {
    public static int zza(int i, int i2, int i3) {
        return zzb(i, i2, i3) ? i3 : i2;
    }

    public static boolean zzb(int i, int i2, int i3) {
        double dZza = zza(i);
        double dZza2 = zza(zza(i2), dZza);
        return dZza2 <= 3.0d && dZza2 <= zza(zza(i3), dZza);
    }

    public static void zza(ImageView imageView, int i) {
        Drawable drawable = imageView.getDrawable();
        int iRgb = Color.rgb(Color.red(i), Color.green(i), Color.blue(i));
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setColorFilter(iRgb, PorterDuff.Mode.SRC_ATOP);
        drawableMutate.setAlpha(Color.alpha(i));
    }

    private static double zza(double d2, double d3) {
        double dRound = Math.round(((Math.max(d2, d3) + 0.05d) / (Math.min(d2, d3) + 0.05d)) * 100.0d);
        Double.isNaN(dRound);
        return dRound / 100.0d;
    }

    private static double zza(int i) {
        double dRed = Color.red(i);
        Double.isNaN(dRed);
        double dZza = zza(dRed / 255.0d) * 0.2126d;
        double dGreen = Color.green(i);
        Double.isNaN(dGreen);
        double dZza2 = dZza + (zza(dGreen / 255.0d) * 0.7152d);
        double dBlue = Color.blue(i);
        Double.isNaN(dBlue);
        return dZza2 + (zza(dBlue / 255.0d) * 0.0722d);
    }

    private static double zza(double d2) {
        return d2 <= 0.03928d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
    }
}
