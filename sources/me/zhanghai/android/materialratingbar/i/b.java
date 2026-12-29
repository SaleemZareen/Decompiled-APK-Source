package me.zhanghai.android.materialratingbar.i;

import android.content.Context;
import android.content.res.TypedArray;

/* JADX INFO: compiled from: ThemeUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static int a(int i, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i});
        try {
            return typedArrayObtainStyledAttributes.getColor(0, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
