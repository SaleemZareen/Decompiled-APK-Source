package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class e1 implements c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f4826a;

    e1(g gVar) {
        this.f4826a = gVar;
    }

    @Override // com.google.android.gms.common.api.internal.c.a
    public final void a(boolean z) {
        g gVar = this.f4826a;
        gVar.p.sendMessage(gVar.p.obtainMessage(1, Boolean.valueOf(z)));
    }
}
