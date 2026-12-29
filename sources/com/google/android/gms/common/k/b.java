package com.google.android.gms.common.k;

import b.d.a.c.d.f.h;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class b implements a.InterfaceC0179a {
    b() {
    }

    @Override // com.google.android.gms.common.k.a.InterfaceC0179a
    public final ScheduledExecutorService a() {
        h.a();
        return Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
    }
}
