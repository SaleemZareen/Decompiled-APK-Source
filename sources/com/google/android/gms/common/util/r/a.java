package com.google.android.gms.common.util.r;

import android.os.Handler;
import android.os.Looper;
import b.d.a.c.d.f.i;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public class a implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f5120a;

    public a(Looper looper) {
        this.f5120a = new i(looper);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f5120a.post(runnable);
    }
}
