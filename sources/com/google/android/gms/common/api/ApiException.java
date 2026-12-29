package com.google.android.gms.common.api;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public class ApiException extends Exception {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    protected final Status f4762f;

    public ApiException(Status status) {
        super(status.X1() + ": " + (status.Y1() != null ? status.Y1() : BuildConfig.FLAVOR));
        this.f4762f = status;
    }

    public Status a() {
        return this.f4762f;
    }

    public int b() {
        return this.f4762f.X1();
    }
}
