package com.google.firebase.analytics.connector.internal;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Set<String> f7919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.analytics.a.a.b f7920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.measurement.a.a f7921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f7922d;

    public d(com.google.android.gms.measurement.a.a aVar, com.google.firebase.analytics.a.a.b bVar) {
        this.f7920b = bVar;
        this.f7921c = aVar;
        c cVar = new c(this);
        this.f7922d = cVar;
        aVar.f(cVar);
        this.f7919a = new HashSet();
    }
}
