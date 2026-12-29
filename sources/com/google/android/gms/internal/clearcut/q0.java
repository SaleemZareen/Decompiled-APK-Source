package com.google.android.gms.internal.clearcut;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final q0 f5473a;

    static {
        a();
        f5473a = new q0(true);
    }

    q0() {
        new HashMap();
    }

    private q0(boolean z) {
        Collections.emptyMap();
    }

    private static Class<?> a() {
        try {
            return Class.forName("com.google.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static q0 b() {
        return p0.b();
    }
}
