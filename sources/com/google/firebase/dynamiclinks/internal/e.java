package com.google.firebase.dynamiclinks.internal;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class e extends com.google.firebase.j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.api.c<com.google.android.gms.common.api.a.d.c> f9055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.analytics.a.a f9056b;

    public e(com.google.firebase.c cVar, com.google.firebase.analytics.a.a aVar) {
        this(new c(cVar.i()), aVar);
    }

    public static void d(Bundle bundle) {
        Uri uri = (Uri) bundle.getParcelable("dynamicLink");
        if (TextUtils.isEmpty(bundle.getString("domainUriPrefix")) && uri == null) {
            throw new IllegalArgumentException("FDL domain is missing. Set with setDomainUriPrefix() or setDynamicLinkDomain().");
        }
    }

    @Override // com.google.firebase.j.b
    public final com.google.firebase.j.a.b a() {
        return new com.google.firebase.j.a.b(this);
    }

    @Override // com.google.firebase.j.b
    public final com.google.android.gms.tasks.j<com.google.firebase.j.c> b(Intent intent) {
        com.google.android.gms.tasks.j jVarN = this.f9055a.n(new j(this.f9056b, intent.getDataString()));
        DynamicLinkData dynamicLinkData = (DynamicLinkData) com.google.android.gms.common.internal.safeparcel.b.b(intent, "com.google.firebase.dynamiclinks.DYNAMIC_LINK_DATA", DynamicLinkData.CREATOR);
        com.google.firebase.j.c cVar = dynamicLinkData != null ? new com.google.firebase.j.c(dynamicLinkData) : null;
        return cVar != null ? com.google.android.gms.tasks.m.f(cVar) : jVarN;
    }

    private e(com.google.android.gms.common.api.c<com.google.android.gms.common.api.a.d.c> cVar, com.google.firebase.analytics.a.a aVar) {
        this.f9055a = cVar;
        this.f9056b = aVar;
        if (aVar == null) {
            Log.w("FDL", "FDL logging failed. Add a dependency for Firebase Analytics to your app to enable logging of Dynamic Link events.");
        }
    }
}
