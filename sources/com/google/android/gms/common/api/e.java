package com.google.android.gms.common.api;

import com.google.android.gms.common.api.h;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e<R extends h> {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public interface a {
        void a(Status status);
    }

    public abstract void b(a aVar);

    public abstract R c(long j, TimeUnit timeUnit);

    public abstract void d(i<? super R> iVar);
}
