package com.jbs.hk.c.chart.util;

import android.graphics.Color;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: C4127b.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static ArrayList<Float> a(float f2, int i) {
        ArrayList<Float> arrayListF = (f2 < 90.0f || f2 > 270.0f) ? f(f2, i) : d(f2, i);
        c(arrayListF);
        return arrayListF;
    }

    public static ArrayList<com.jbs.hk.c.chart.c> b(int i, int i2) {
        return e(i, i2);
    }

    private static void c(ArrayList<Float> arrayList) {
        if (arrayList.size() != 1) {
            float fFloatValue = arrayList.get(0).floatValue();
            float fFloatValue2 = arrayList.get(arrayList.size() - 1).floatValue();
            if (fFloatValue == fFloatValue2 || Math.abs(fFloatValue2 - fFloatValue) < 60.0f) {
                arrayList.set(arrayList.size() - 1, arrayList.get(1));
            }
        }
    }

    private static ArrayList<Float> d(float f2, int i) {
        ArrayList<Float> arrayList = new ArrayList<>();
        float f3 = f2;
        while (arrayList.size() < i) {
            if (f3 < 90.0f || f3 > 270.0f) {
                while (true) {
                    if (f3 < 90.0f || f3 > 270.0f) {
                        f3 += 60.0f;
                        if (f3 >= 360.0f) {
                            f3 = f2 + 20.0f;
                        }
                    }
                }
            } else {
                arrayList.add(Float.valueOf(f3));
                f3 += 60.0f;
                if (f3 >= 360.0f) {
                    f3 = f2 + 20.0f;
                }
            }
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Log.e("ColorUtils", "list result green color i: " + i2 + " " + arrayList.get(i2));
        }
        return arrayList;
    }

    private static ArrayList<com.jbs.hk.c.chart.c> e(int i, int i2) {
        ArrayList<com.jbs.hk.c.chart.c> arrayList = new ArrayList<>();
        float[] fArr = new float[3];
        Color.colorToHSV(i2, fArr);
        float f2 = fArr[0];
        ArrayList<Float> arrayListA = a(f2, i);
        float f3 = fArr[1];
        float f4 = fArr[2];
        if (f2 < 90.0f || f2 > 270.0f) {
            f4 = 0.85f;
            f3 = 1.0f;
        }
        for (int i3 = 0; i3 < i; i3++) {
            arrayList.add(new com.jbs.hk.c.chart.c(arrayListA.get(i3).floatValue(), f3, f4));
        }
        return arrayList;
    }

    private static ArrayList<Float> f(float f2, int i) {
        ArrayList<Float> arrayList = new ArrayList<>();
        float f3 = 0.0f;
        while (arrayList.size() < i) {
            if (f3 <= 90.0f || f3 >= 270.0f) {
                arrayList.add(Float.valueOf(f3));
                f3 += 60.0f;
                if (f3 >= 360.0f) {
                    f3 = f2 + 20.0f;
                }
            } else {
                while (f3 > 90.0f && f3 < 270.0f) {
                    f3 += 60.0f;
                    if (f3 >= 360.0f) {
                        f3 = f2 + 20.0f;
                    }
                }
            }
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Log.e("ColorUtils", "list result red color i: " + i2 + " " + arrayList.get(i2));
        }
        return arrayList;
    }
}
