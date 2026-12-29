package com.google.android.gms.internal.p000firebaseauthapi;

import java.io.Serializable;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class di extends zg implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Pattern f5806f;

    di(Pattern pattern) {
        Objects.requireNonNull(pattern);
        this.f5806f = pattern;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.zg
    public final mg a(CharSequence charSequence) {
        return new ch(this.f5806f.matcher(charSequence));
    }

    public final String toString() {
        return this.f5806f.toString();
    }
}
