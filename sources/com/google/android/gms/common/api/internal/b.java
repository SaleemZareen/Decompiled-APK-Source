package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.a.d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class b<O extends com.google.android.gms.common.api.a.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.api.a<O> f4802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final O f4803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4804d;

    private b(com.google.android.gms.common.api.a<O> aVar, O o, String str) {
        this.f4802b = aVar;
        this.f4803c = o;
        this.f4804d = str;
        this.f4801a = com.google.android.gms.common.internal.n.c(aVar, o, str);
    }

    public static <O extends com.google.android.gms.common.api.a.d> b<O> a(com.google.android.gms.common.api.a<O> aVar, O o, String str) {
        return new b<>(aVar, o, str);
    }

    public final String b() {
        return this.f4802b.d();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return com.google.android.gms.common.internal.n.b(this.f4802b, bVar.f4802b) && com.google.android.gms.common.internal.n.b(this.f4803c, bVar.f4803c) && com.google.android.gms.common.internal.n.b(this.f4804d, bVar.f4804d);
    }

    public final int hashCode() {
        return this.f4801a;
    }
}
