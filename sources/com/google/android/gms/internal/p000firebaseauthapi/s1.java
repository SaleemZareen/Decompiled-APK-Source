package com.google.android.gms.internal.p000firebaseauthapi;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class s1 implements g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f6070a;

    private s1(OutputStream outputStream, boolean z) {
        this.f6070a = outputStream;
    }

    public static g2 c(OutputStream outputStream) {
        return new s1(outputStream, false);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g2
    public final void a(p9 p9Var) throws IOException {
        p9Var.b(this.f6070a);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.g2
    public final void b(n8 n8Var) throws IOException {
        throw null;
    }
}
