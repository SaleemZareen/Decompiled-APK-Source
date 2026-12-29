package com.google.android.gms.drive;

import android.os.Bundle;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.n;
import com.google.android.gms.internal.drive.s;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class Drive {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a.g<s> f5130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.AbstractC0175a<s, com.google.android.gms.common.api.a.d.c> f5131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.AbstractC0175a<s, zzb> f5132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.AbstractC0175a<s, zza> f5133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Scope f5134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Scope f5135f;

    @Deprecated
    public static final com.google.android.gms.common.api.a<com.google.android.gms.common.api.a.d.c> g;

    @Deprecated
    public static final DriveApi h;

    public static class zza implements com.google.android.gms.common.api.a.d.b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Bundle f5136f;
        private final GoogleSignInAccount g;

        @Override // com.google.android.gms.common.api.a.d.b
        public final GoogleSignInAccount N1() {
            return this.g;
        }

        public final Bundle a() {
            return this.f5136f;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj != null && obj.getClass() == zza.class) {
                zza zzaVar = (zza) obj;
                if (!n.b(this.g, zzaVar.N1())) {
                    return false;
                }
                String string = this.f5136f.getString("method_trace_filename");
                String string2 = zzaVar.f5136f.getString("method_trace_filename");
                if (((string == null && string2 == null) || (string != null && string2 != null && string.equals(string2))) && this.f5136f.getBoolean("bypass_initial_sync") == zzaVar.f5136f.getBoolean("bypass_initial_sync") && this.f5136f.getInt("proxy_type") == zzaVar.f5136f.getInt("proxy_type")) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return n.c(this.g, this.f5136f.getString("method_trace_filename", BuildConfig.FLAVOR), Integer.valueOf(this.f5136f.getInt("proxy_type")), Boolean.valueOf(this.f5136f.getBoolean("bypass_initial_sync")));
        }
    }

    public static class zzb implements com.google.android.gms.common.api.a.d {
    }

    static {
        com.google.android.gms.common.api.a.g<s> gVar = new com.google.android.gms.common.api.a.g<>();
        f5130a = gVar;
        a aVar = new a();
        f5131b = aVar;
        b bVar = new b();
        f5132c = bVar;
        c cVar = new c();
        f5133d = cVar;
        f5134e = new Scope("https://www.googleapis.com/auth/drive.file");
        f5135f = new Scope("https://www.googleapis.com/auth/drive.appdata");
        new Scope("https://www.googleapis.com/auth/drive");
        new Scope("https://www.googleapis.com/auth/drive.apps");
        g = new com.google.android.gms.common.api.a<>("Drive.API", aVar, gVar);
        new com.google.android.gms.common.api.a("Drive.INTERNAL_API", bVar, gVar);
        new com.google.android.gms.common.api.a("Drive.API_CONNECTIONLESS", cVar, gVar);
        h = new com.google.android.gms.internal.drive.d();
    }

    private Drive() {
    }
}
