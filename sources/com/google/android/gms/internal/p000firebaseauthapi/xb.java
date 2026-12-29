package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class xb extends ThreadLocal<Mac> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ yb f6159a;

    xb(yb ybVar) {
        this.f6159a = ybVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.lang.ThreadLocal
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Mac initialValue() {
        try {
            Mac macA = lb.f5958f.a(this.f6159a.f6177b);
            macA.init(this.f6159a.f6178c);
            return macA;
        } catch (GeneralSecurityException e2) {
            throw new IllegalStateException(e2);
        }
    }
}
