package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.Status;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class m0 implements com.google.android.gms.common.api.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.common.api.e f5048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.k f5049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ o.a f5050c;

    m0(com.google.android.gms.common.api.e eVar, com.google.android.gms.tasks.k kVar, o.a aVar, o0 o0Var) {
        this.f5048a = eVar;
        this.f5049b = kVar;
        this.f5050c = aVar;
    }

    @Override // com.google.android.gms.common.api.e.a
    public final void a(Status status) {
        if (!status.a2()) {
            this.f5049b.b(b.a(status));
        } else {
            this.f5049b.c(this.f5050c.a(this.f5048a.c(0L, TimeUnit.MILLISECONDS)));
        }
    }
}
