package com.google.android.gms.common.k;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static InterfaceC0179a f5093a;

    /* JADX INFO: renamed from: com.google.android.gms.common.k.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
    public interface InterfaceC0179a {
        @Deprecated
        ScheduledExecutorService a();
    }

    @Deprecated
    public static synchronized InterfaceC0179a a() {
        if (f5093a == null) {
            f5093a = new b();
        }
        return f5093a;
    }
}
