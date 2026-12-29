package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.n;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.common.util.o;

/* JADX INFO: compiled from: FirebaseOptions.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f9088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f9089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f9090f;
    private final String g;

    private i(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        p.o(!o.b(str), "ApplicationId must be set.");
        this.f9086b = str;
        this.f9085a = str2;
        this.f9087c = str3;
        this.f9088d = str4;
        this.f9089e = str5;
        this.f9090f = str6;
        this.g = str7;
    }

    public static i a(Context context) {
        r rVar = new r(context);
        String strA = rVar.a("google_app_id");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new i(strA, rVar.a("google_api_key"), rVar.a("firebase_database_url"), rVar.a("ga_trackingId"), rVar.a("gcm_defaultSenderId"), rVar.a("google_storage_bucket"), rVar.a("project_id"));
    }

    public String b() {
        return this.f9085a;
    }

    public String c() {
        return this.f9086b;
    }

    public String d() {
        return this.f9087c;
    }

    public String e() {
        return this.f9089e;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return n.b(this.f9086b, iVar.f9086b) && n.b(this.f9085a, iVar.f9085a) && n.b(this.f9087c, iVar.f9087c) && n.b(this.f9088d, iVar.f9088d) && n.b(this.f9089e, iVar.f9089e) && n.b(this.f9090f, iVar.f9090f) && n.b(this.g, iVar.g);
    }

    public String f() {
        return this.g;
    }

    public int hashCode() {
        return n.c(this.f9086b, this.f9085a, this.f9087c, this.f9088d, this.f9089e, this.f9090f, this.g);
    }

    public String toString() {
        n.a aVarD = n.d(this);
        aVarD.a("applicationId", this.f9086b);
        aVarD.a("apiKey", this.f9085a);
        aVarD.a("databaseUrl", this.f9087c);
        aVarD.a("gcmSenderId", this.f9089e);
        aVarD.a("storageBucket", this.f9090f);
        aVarD.a("projectId", this.g);
        return aVarD.toString();
    }
}
