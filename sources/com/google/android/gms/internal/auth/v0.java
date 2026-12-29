package com.google.android.gms.internal.auth;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class v0 implements Serializable, s0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Object f5353f;

    v0(Object obj) {
        this.f5353f = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v0)) {
            return false;
        }
        Object obj2 = this.f5353f;
        Object obj3 = ((v0) obj).f5353f;
        return obj2 == obj3 || obj2.equals(obj3);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5353f});
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.f5353f + ")";
    }

    @Override // com.google.android.gms.internal.auth.s0
    public final Object zza() {
        return this.f5353f;
    }
}
