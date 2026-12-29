package b.d.a.c.e;

import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a.g<com.google.android.gms.signin.internal.a> f2482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a.g<com.google.android.gms.signin.internal.a> f2483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a.AbstractC0175a<com.google.android.gms.signin.internal.a, a> f2484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final com.google.android.gms.common.api.a.AbstractC0175a<com.google.android.gms.signin.internal.a, d> f2485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a<a> f2486e;

    static {
        com.google.android.gms.common.api.a.g<com.google.android.gms.signin.internal.a> gVar = new com.google.android.gms.common.api.a.g<>();
        f2482a = gVar;
        com.google.android.gms.common.api.a.g<com.google.android.gms.signin.internal.a> gVar2 = new com.google.android.gms.common.api.a.g<>();
        f2483b = gVar2;
        b bVar = new b();
        f2484c = bVar;
        c cVar = new c();
        f2485d = cVar;
        new Scope("profile");
        new Scope("email");
        f2486e = new com.google.android.gms.common.api.a<>("SignIn.API", bVar, gVar);
        new com.google.android.gms.common.api.a("SignIn.INTERNAL_API", cVar, gVar2);
    }
}
