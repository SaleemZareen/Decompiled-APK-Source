package com.google.firebase.auth.internal;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.gms.internal.p000firebaseauthapi.zzxg;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.zze;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static s f8002c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f8003a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BroadcastReceiver f8004b;

    private s() {
    }

    public static s a() {
        if (f8002c == null) {
            f8002c = new s();
        }
        return f8002c;
    }

    static void c(Context context) {
        s sVar = f8002c;
        sVar.f8003a = false;
        if (sVar.f8004b != null) {
            a.p.a.a.b(context).e(f8002c.f8004b);
        }
        f8002c.f8004b = null;
    }

    private final void g(Activity activity, BroadcastReceiver broadcastReceiver) {
        this.f8004b = broadcastReceiver;
        a.p.a.a.b(activity).c(broadcastReceiver, new IntentFilter("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT"));
    }

    private static final AuthCredential h(Intent intent) {
        com.google.android.gms.common.internal.p.k(intent);
        zzxg zzxgVar = (zzxg) com.google.android.gms.common.internal.safeparcel.b.b(intent, "com.google.firebase.auth.internal.VERIFY_ASSERTION_REQUEST", zzxg.CREATOR);
        zzxgVar.Z1(true);
        return zze.Z1(zzxgVar);
    }

    public final boolean b(Activity activity, com.google.android.gms.tasks.k<AuthResult> kVar, FirebaseAuth firebaseAuth, FirebaseUser firebaseUser) {
        if (this.f8003a) {
            return false;
        }
        g(activity, new r(this, activity, kVar, firebaseAuth, firebaseUser));
        this.f8003a = true;
        return true;
    }
}
