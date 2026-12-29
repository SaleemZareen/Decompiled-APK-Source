package com.google.android.gms.flags.impl;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SharedPreferences f5234a;

    public static SharedPreferences a(Context context) throws Exception {
        SharedPreferences sharedPreferences;
        synchronized (SharedPreferences.class) {
            if (f5234a == null) {
                f5234a = (SharedPreferences) b.d.a.c.d.i.d.a(new k(context));
            }
            sharedPreferences = f5234a;
        }
        return sharedPreferences;
    }
}
