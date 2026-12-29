package com.google.firebase.p;

import com.google.android.gms.common.internal.n;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth-interop@@19.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f9338a;

    public b(String str) {
        this.f9338a = str;
    }

    public String a() {
        return this.f9338a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            return n.b(this.f9338a, ((b) obj).f9338a);
        }
        return false;
    }

    public int hashCode() {
        return n.c(this.f9338a);
    }

    public String toString() {
        n.a aVarD = n.d(this);
        aVarD.a("token", this.f9338a);
        return aVarD.toString();
    }
}
