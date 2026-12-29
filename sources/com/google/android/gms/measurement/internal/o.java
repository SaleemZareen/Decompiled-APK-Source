package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f6993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f6994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f6995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f6996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f6997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f6998f;
    final long g;
    final Long h;
    final Long i;
    final Long j;
    final Boolean k;

    o(String str, String str2, long j, long j2, long j3, long j4, long j5, Long l, Long l2, Long l3, Boolean bool) {
        com.google.android.gms.common.internal.p.g(str);
        com.google.android.gms.common.internal.p.g(str2);
        com.google.android.gms.common.internal.p.a(j >= 0);
        com.google.android.gms.common.internal.p.a(j2 >= 0);
        com.google.android.gms.common.internal.p.a(j3 >= 0);
        com.google.android.gms.common.internal.p.a(j5 >= 0);
        this.f6993a = str;
        this.f6994b = str2;
        this.f6995c = j;
        this.f6996d = j2;
        this.f6997e = j3;
        this.f6998f = j4;
        this.g = j5;
        this.h = l;
        this.i = l2;
        this.j = l3;
        this.k = bool;
    }

    final o a(long j) {
        return new o(this.f6993a, this.f6994b, this.f6995c, this.f6996d, this.f6997e, j, this.g, this.h, this.i, this.j, this.k);
    }

    final o b(long j, long j2) {
        return new o(this.f6993a, this.f6994b, this.f6995c, this.f6996d, this.f6997e, this.f6998f, j, Long.valueOf(j2), this.i, this.j, this.k);
    }

    final o c(Long l, Long l2, Boolean bool) {
        return new o(this.f6993a, this.f6994b, this.f6995c, this.f6996d, this.f6997e, this.f6998f, this.g, this.h, l, l2, (bool == null || bool.booleanValue()) ? bool : null);
    }
}
