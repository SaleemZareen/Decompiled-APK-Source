package com.google.android.gms.internal.p000firebaseauthapi;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.util.a;
import com.google.android.gms.common.util.k;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class vi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6114b;

    public vi(Context context, String str) {
        p.k(context);
        p.g(str);
        this.f6113a = str;
        try {
            byte[] bArrA = a.a(context, str);
            if (bArrA != null) {
                this.f6114b = k.c(bArrA, false);
                return;
            }
            String strValueOf = String.valueOf(str);
            Log.e("FBA-PackageInfo", strValueOf.length() != 0 ? "single cert required: ".concat(strValueOf) : new String("single cert required: "));
            this.f6114b = null;
        } catch (PackageManager.NameNotFoundException unused) {
            String strValueOf2 = String.valueOf(str);
            Log.e("FBA-PackageInfo", strValueOf2.length() != 0 ? "no pkg: ".concat(strValueOf2) : new String("no pkg: "));
            this.f6114b = null;
        }
    }

    public final String a() {
        return this.f6113a;
    }

    public final String b() {
        return this.f6114b;
    }
}
