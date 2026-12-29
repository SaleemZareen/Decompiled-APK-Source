package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class m1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Uri f5051f = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ComponentName f5054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f5056e;

    public m1(ComponentName componentName, int i) {
        this.f5052a = null;
        this.f5053b = null;
        p.k(componentName);
        this.f5054c = componentName;
        this.f5055d = 4225;
        this.f5056e = false;
    }

    public final ComponentName a() {
        return this.f5054c;
    }

    public final Intent b(Context context) {
        Bundle bundleCall;
        if (this.f5052a == null) {
            return new Intent().setComponent(this.f5054c);
        }
        Intent intent = null;
        if (this.f5056e) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", this.f5052a);
            try {
                bundleCall = context.getContentResolver().call(f5051f, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e2) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e2.toString()));
                bundleCall = null;
            }
            intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(this.f5052a)));
            }
        }
        return intent == null ? new Intent(this.f5052a).setPackage(this.f5053b) : intent;
    }

    public final String c() {
        return this.f5053b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) obj;
        if (n.b(this.f5052a, m1Var.f5052a) && n.b(this.f5053b, m1Var.f5053b) && n.b(this.f5054c, m1Var.f5054c)) {
            int i = m1Var.f5055d;
            if (this.f5056e == m1Var.f5056e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return n.c(this.f5052a, this.f5053b, this.f5054c, 4225, Boolean.valueOf(this.f5056e));
    }

    public final String toString() {
        String str = this.f5052a;
        if (str != null) {
            return str;
        }
        p.k(this.f5054c);
        return this.f5054c.flattenToString();
    }

    public m1(String str, String str2, int i, boolean z) {
        p.g(str);
        this.f5052a = str;
        p.g(str2);
        this.f5053b = str2;
        this.f5054c = null;
        this.f5055d = 4225;
        this.f5056e = z;
    }
}
