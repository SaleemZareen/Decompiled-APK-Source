package com.google.firebase.auth.internal;

import com.google.android.gms.internal.p000firebaseauthapi.zzlb;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.gms.common.j.a f8005a = new com.google.android.gms.common.j.a("GetTokenResultFactory", new String[0]);

    public static com.google.firebase.auth.c a(String str) {
        Map map;
        try {
            map = u.a(str);
        } catch (zzlb e2) {
            f8005a.b("Error parsing token claims", e2, new Object[0]);
            map = new HashMap();
        }
        return new com.google.firebase.auth.c(str, map);
    }
}
