package com.google.android.gms.internal.auth;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public final class w0 {
    public static s0 a(s0 s0Var) {
        if ((s0Var instanceof u0) || (s0Var instanceof t0)) {
            return s0Var;
        }
        return s0Var instanceof Serializable ? new t0(s0Var) : new u0(s0Var);
    }

    public static s0 b(Object obj) {
        return new v0(obj);
    }
}
