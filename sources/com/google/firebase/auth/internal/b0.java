package com.google.firebase.auth.internal;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.p000firebaseauthapi.n9;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b0 f7960b = new b0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f7961a = new n9(Looper.getMainLooper());

    private b0() {
    }

    public static b0 a() {
        return f7960b;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f7961a.post(runnable);
    }
}
