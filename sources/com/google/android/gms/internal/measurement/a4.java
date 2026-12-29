package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a4<T> implements Serializable {
    a4() {
    }

    public static <T> a4<T> c() {
        return y3.f6510f;
    }

    public static <T> a4<T> d(T t) {
        return new b4(t);
    }

    public abstract boolean a();

    public abstract T b();
}
