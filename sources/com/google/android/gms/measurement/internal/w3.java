package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f7122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f7124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ z3 f7125e;

    public w3(z3 z3Var, String str, long j) {
        this.f7125e = z3Var;
        com.google.android.gms.common.internal.p.g(str);
        this.f7121a = str;
        this.f7122b = j;
    }

    public final long a() {
        if (!this.f7123c) {
            this.f7123c = true;
            this.f7124d = this.f7125e.p().getLong(this.f7121a, this.f7122b);
        }
        return this.f7124d;
    }

    public final void b(long j) {
        SharedPreferences.Editor editorEdit = this.f7125e.p().edit();
        editorEdit.putLong(this.f7121a, j);
        editorEdit.apply();
        this.f7124d = j;
    }
}
