package com.thebluealliance.spectrum.e;

import android.graphics.Color;

/* JADX INFO: compiled from: ColorUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static int a(int i) {
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        fArr[2] = fArr[2] * 0.5f;
        return Color.HSVToColor(fArr);
    }

    public static boolean b(int i) {
        double dRed = Color.red(i);
        Double.isNaN(dRed);
        double dGreen = Color.green(i);
        Double.isNaN(dGreen);
        double d2 = (dRed * 0.299d) + (dGreen * 0.587d);
        double dBlue = Color.blue(i);
        Double.isNaN(dBlue);
        return d2 + (dBlue * 0.114d) < 160.0d;
    }
}
