package com.google.android.gms.internal.drive;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final o3 f5634a;

    static {
        a();
        f5634a = new o3(true);
    }

    o3() {
        new HashMap();
    }

    private static Class<?> a() {
        try {
            return Class.forName("com.google.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static o3 b() {
        return n3.b();
    }

    private o3(boolean z) {
        Collections.emptyMap();
    }
}
