package com.google.android.gms.internal.p000firebaseauthapi;

import android.text.TextUtils;
import android.util.Log;
import com.android.volley.o.k;
import com.google.android.gms.common.internal.m;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class ei {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5837a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public ei(String str) {
        int i = -1;
        try {
            List<String> listC = p1.b("[.-]").c(str);
            if (listC.size() == 1) {
                i = Integer.parseInt(str);
                str = str;
            } else if (listC.size() >= 3) {
                str = str;
                int i2 = (Integer.parseInt(listC.get(0)) * 1000000) + (Integer.parseInt(listC.get(1)) * k.DEFAULT_IMAGE_TIMEOUT_MS);
                int i3 = Integer.parseInt(listC.get(2));
                i = i2 + i3;
                str = i3;
            }
            str = str;
        } catch (IllegalArgumentException e2) {
            if (Log.isLoggable("LibraryVersionContainer", 3)) {
                Log.d("LibraryVersionContainer", String.format("Version code parsing failed for: %s with exception %s.", new Object[]{str, e2}));
            }
        }
        this.f5837a = i;
    }

    public static ei b() {
        return new ei(c());
    }

    static String c() throws Throwable {
        String strB = m.a().b("firebase-auth");
        return (TextUtils.isEmpty(strB) || strB.equals("UNKNOWN")) ? "-1" : strB;
    }

    public final String a() {
        return String.format("X%s", Integer.toString(this.f5837a));
    }
}
