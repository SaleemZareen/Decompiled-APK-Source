package com.google.android.gms.internal.auth;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class n extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o f5310a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    n(o oVar, Handler handler) {
        super(null);
        this.f5310a = oVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.f5310a.e();
    }
}
