package com.google.firebase.remoteconfig;

import com.google.firebase.remoteconfig.internal.r;

/* JADX INFO: compiled from: RemoteConfigComponent.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class j implements com.google.android.gms.common.util.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f9595a;

    private j(r rVar) {
        this.f9595a = rVar;
    }

    public static com.google.android.gms.common.util.d b(r rVar) {
        return new j(rVar);
    }

    @Override // com.google.android.gms.common.util.d
    public void a(Object obj, Object obj2) {
        this.f9595a.a((String) obj, (com.google.firebase.remoteconfig.internal.f) obj2);
    }
}
