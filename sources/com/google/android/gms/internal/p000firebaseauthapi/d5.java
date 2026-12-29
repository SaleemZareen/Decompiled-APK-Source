package com.google.android.gms.internal.p000firebaseauthapi;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class d5 implements g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences.Editor f5794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5795b = "GenericIdpKeyset";

    public d5(Context context, String str, String str2) {
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            this.f5794a = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
        } else {
            this.f5794a = applicationContext.getSharedPreferences(str2, 0).edit();
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g2
    public final void a(p9 p9Var) throws IOException {
        if (!this.f5794a.putString(this.f5795b, tb.a(p9Var.a())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g2
    public final void b(n8 n8Var) throws IOException {
        if (!this.f5794a.putString(this.f5795b, tb.a(n8Var.a())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }
}
