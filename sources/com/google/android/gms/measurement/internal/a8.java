package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class a8 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ ComponentName f6771f;
    final /* synthetic */ f8 g;

    a8(f8 f8Var, ComponentName componentName) {
        this.g = f8Var;
        this.f6771f = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g8.x(this.g.f6854c, this.f6771f);
    }
}
