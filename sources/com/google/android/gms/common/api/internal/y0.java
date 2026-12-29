package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public interface y0 {
    void a(Bundle bundle);

    void b(ConnectionResult connectionResult, com.google.android.gms.common.api.a<?> aVar, boolean z);

    void c(int i);

    void d();

    void e();

    <A extends com.google.android.gms.common.api.a.b, R extends com.google.android.gms.common.api.h, T extends d<R, A>> T f(T t);

    boolean g();

    <A extends com.google.android.gms.common.api.a.b, T extends d<? extends com.google.android.gms.common.api.h, A>> T h(T t);
}
