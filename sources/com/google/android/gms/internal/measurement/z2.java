package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class z2 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a3 f6520a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    z2(a3 a3Var, Handler handler) {
        super(null);
        this.f6520a = a3Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.f6520a.d();
    }
}
