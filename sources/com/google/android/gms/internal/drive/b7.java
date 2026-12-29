package com.google.android.gms.internal.drive;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public enum b7 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(BuildConfig.FLAVOR),
    BYTE_STRING(a3.g),
    ENUM(null),
    MESSAGE(null);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f5576f;

    b7(Object obj) {
        this.f5576f = obj;
    }
}
