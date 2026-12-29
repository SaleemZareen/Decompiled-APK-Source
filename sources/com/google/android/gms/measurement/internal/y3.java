package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f7155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ z3 f7156d;

    public y3(z3 z3Var, String str, String str2) {
        this.f7156d = z3Var;
        com.google.android.gms.common.internal.p.g(str);
        this.f7153a = str;
    }

    public final String a() {
        if (!this.f7154b) {
            this.f7154b = true;
            this.f7155c = this.f7156d.p().getString(this.f7153a, null);
        }
        return this.f7155c;
    }

    public final void b(String str) {
        SharedPreferences.Editor editorEdit = this.f7156d.p().edit();
        editorEdit.putString(this.f7153a, str);
        editorEdit.apply();
        this.f7155c = str;
    }
}
