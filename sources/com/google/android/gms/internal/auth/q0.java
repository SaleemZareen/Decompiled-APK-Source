package com.google.android.gms.internal.auth;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q0 implements Serializable {
    q0() {
    }

    public static q0 c() {
        return o0.f5326f;
    }

    public static q0 d(Object obj) {
        return new r0(obj);
    }

    public abstract Object a();

    public abstract boolean b();
}
