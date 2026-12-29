package com.google.android.gms.cloudmessaging;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@16.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class z extends b.d.a.c.d.e.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ c f4749a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    z(c cVar, Looper looper) {
        super(looper);
        this.f4749a = cVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        this.f4749a.g(message);
    }
}
