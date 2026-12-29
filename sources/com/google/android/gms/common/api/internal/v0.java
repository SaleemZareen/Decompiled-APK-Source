package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class v0 extends b.d.a.c.d.d.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ x0 f4930a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    v0(x0 x0Var, Looper looper) {
        super(looper);
        this.f4930a = x0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            x0.z(this.f4930a);
            return;
        }
        if (i == 2) {
            x0.y(this.f4930a);
            return;
        }
        StringBuilder sb = new StringBuilder(31);
        sb.append("Unknown message id: ");
        sb.append(i);
        Log.w("GoogleApiClientImpl", sb.toString());
    }
}
