package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f7083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ z3 f7086e;

    public u3(z3 z3Var, String str, boolean z) {
        this.f7086e = z3Var;
        com.google.android.gms.common.internal.p.g(str);
        this.f7082a = str;
        this.f7083b = z;
    }

    public final boolean a() {
        if (!this.f7084c) {
            this.f7084c = true;
            this.f7085d = this.f7086e.p().getBoolean(this.f7082a, this.f7083b);
        }
        return this.f7085d;
    }

    public final void b(boolean z) {
        SharedPreferences.Editor editorEdit = this.f7086e.p().edit();
        editorEdit.putBoolean(this.f7082a, z);
        editorEdit.apply();
        this.f7085d = z;
    }
}
