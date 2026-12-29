package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.util.c;
import java.io.UnsupportedEncodingException;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class ek {
    public static long a(String str) {
        p.g(str);
        List<String> listC = p1.a('.').c(str);
        if (listC.size() < 2) {
            String strValueOf = String.valueOf(str);
            throw new RuntimeException(strValueOf.length() != 0 ? "Invalid idToken ".concat(strValueOf) : new String("Invalid idToken "));
        }
        try {
            fk fkVarC = fk.c(new String(c.b(listC.get(1)), "UTF-8"));
            return fkVarC.b().longValue() - fkVarC.a().longValue();
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException("Unable to decode token", e2);
        }
    }
}
