package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.logging.Logger;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class rk {
    static {
        Logger.getLogger(rk.class.getName());
    }

    private rk() {
    }

    static boolean a(@NullableDecl String str) {
        return str == null || str.isEmpty();
    }

    static zg b(String str) {
        return new di(Pattern.compile("[.-]"));
    }
}
