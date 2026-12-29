package com.google.android.gms.internal.auth;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public enum t4 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(BuildConfig.FLAVOR),
    BYTE_STRING(l1.g),
    ENUM(null),
    MESSAGE(null);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f5346f;

    t4(Object obj) {
        this.f5346f = obj;
    }
}
