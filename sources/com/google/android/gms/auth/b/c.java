package com.google.android.gms.auth.b;

import android.os.Bundle;
import com.google.android.gms.common.internal.n;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements com.google.android.gms.common.api.a.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f4676f;

    static {
        new Bundle();
    }

    public final Bundle a() {
        return new Bundle(this.f4676f);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return n.a(this.f4676f, ((c) obj).f4676f);
        }
        return false;
    }

    public final int hashCode() {
        return n.c(this.f4676f);
    }
}
