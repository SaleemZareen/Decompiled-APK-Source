package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class g4 {
    public static <T> c4<T> a(c4<T> c4Var) {
        if ((c4Var instanceof e4) || (c4Var instanceof d4)) {
            return c4Var;
        }
        return c4Var instanceof Serializable ? new d4(c4Var) : new e4(c4Var);
    }

    public static <T> c4<T> b(@NullableDecl T t) {
        return new f4(t);
    }
}
