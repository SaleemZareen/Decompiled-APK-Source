package com.google.android.gms.internal.clearcut;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public enum l4 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(BuildConfig.FLAVOR),
    BYTE_STRING(a0.g),
    ENUM(null),
    MESSAGE(null);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f5443f;

    l4(Object obj) {
        this.f5443f = obj;
    }
}
