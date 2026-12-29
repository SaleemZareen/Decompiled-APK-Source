package com.facebook.v.r.g;

import android.util.Log;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: UnityReflection.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4147a = "com.facebook.v.r.g.e";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Class<?> f4148b;

    public static void a() {
        c("UnityFacebookSDKPlugin", "CaptureViewHierarchy", BuildConfig.FLAVOR);
    }

    public static void b(String str) {
        c("UnityFacebookSDKPlugin", "OnReceiveMapping", str);
    }

    public static void c(String str, String str2, String str3) {
        try {
            if (f4148b == null) {
                f4148b = Class.forName("com.unity3d.player.UnityPlayer");
            }
            f4148b.getMethod("UnitySendMessage", String.class, String.class, String.class).invoke(f4148b, str, str2, str3);
        } catch (Exception e2) {
            Log.e(f4147a, "Failed to send message to Unity", e2);
        }
    }
}
