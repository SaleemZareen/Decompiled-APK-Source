package com.google.android.gms.common.api.internal;

import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ExecutorService f4816a = b.d.a.c.d.d.i.a().b(2, new com.google.android.gms.common.util.r.c("GAC_Executor"), 2);

    public static ExecutorService a() {
        return f4816a;
    }
}
