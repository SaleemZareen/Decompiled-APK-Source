package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.n;
import com.google.android.gms.common.internal.p;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class yh extends tf implements a.d {
    private final String g;

    /* synthetic */ yh(String str, wh whVar) {
        p.h(str, "A valid API key must be provided");
        this.g = str;
    }

    public final String a() {
        return this.g;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final yh clone() {
        String str = this.g;
        p.g(str);
        return new yh(str, null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yh)) {
            return false;
        }
        yh yhVar = (yh) obj;
        return n.b(this.g, yhVar.g) && this.f6088f == yhVar.f6088f;
    }

    public final int hashCode() {
        return n.c(this.g) + (1 ^ (this.f6088f ? 1 : 0));
    }
}
