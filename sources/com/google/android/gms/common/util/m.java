package com.google.android.gms.common.util;

import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class m {
    @ChecksSdkIntAtLeast(api = 14)
    public static boolean a() {
        return true;
    }

    @ChecksSdkIntAtLeast(api = 16)
    public static boolean b() {
        return Build.VERSION.SDK_INT >= 16;
    }

    @ChecksSdkIntAtLeast(api = 18)
    public static boolean c() {
        return Build.VERSION.SDK_INT >= 18;
    }

    @ChecksSdkIntAtLeast(api = 19)
    public static boolean d() {
        return Build.VERSION.SDK_INT >= 19;
    }

    @ChecksSdkIntAtLeast(api = 20)
    public static boolean e() {
        return Build.VERSION.SDK_INT >= 20;
    }

    @ChecksSdkIntAtLeast(api = 21)
    public static boolean f() {
        return Build.VERSION.SDK_INT >= 21;
    }

    @ChecksSdkIntAtLeast(api = 24)
    public static boolean g() {
        return Build.VERSION.SDK_INT >= 24;
    }

    @ChecksSdkIntAtLeast(api = 26)
    public static boolean h() {
        return Build.VERSION.SDK_INT >= 26;
    }

    @ChecksSdkIntAtLeast(api = 28)
    public static boolean i() {
        return Build.VERSION.SDK_INT >= 28;
    }

    @ChecksSdkIntAtLeast(api = 29)
    public static boolean j() {
        return Build.VERSION.SDK_INT >= 29;
    }

    @ChecksSdkIntAtLeast(api = R.styleable.AppCompatTheme_actionOverflowButtonStyle)
    public static boolean k() {
        return Build.VERSION.SDK_INT >= 30;
    }

    @ChecksSdkIntAtLeast(api = R.styleable.AppCompatTheme_actionOverflowMenuStyle)
    public static boolean l() {
        return Build.VERSION.SDK_INT >= 31;
    }
}
