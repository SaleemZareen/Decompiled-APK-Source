package com.google.android.gms.internal.p000firebaseauthapi;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class ai {
    public static Object a(String str, Type type) throws zzpp {
        if (type == String.class) {
            try {
                kj kjVar = new kj();
                kjVar.c(str);
                if (kjVar.a()) {
                    return kjVar.b();
                }
                String strValueOf = String.valueOf(str);
                throw new zzpp(strValueOf.length() != 0 ? "No error message: ".concat(strValueOf) : new String("No error message: "));
            } catch (Exception e2) {
                String strValueOf2 = String.valueOf(e2.getMessage());
                throw new zzpp(strValueOf2.length() != 0 ? "Json conversion failed! ".concat(strValueOf2) : new String("Json conversion failed! "), e2);
            }
        }
        if (type == Void.class) {
            return null;
        }
        try {
            ci ciVar = (ci) ((Class) type).getConstructor(new Class[0]).newInstance(new Object[0]);
            try {
                ciVar.zza(str);
                return ciVar;
            } catch (Exception e3) {
                String strValueOf3 = String.valueOf(e3.getMessage());
                throw new zzpp(strValueOf3.length() != 0 ? "Json conversion failed! ".concat(strValueOf3) : new String("Json conversion failed! "), e3);
            }
        } catch (Exception e4) {
            String strValueOf4 = String.valueOf(type);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf4).length() + 38);
            sb.append("Instantiation of JsonResponse failed! ");
            sb.append(strValueOf4);
            throw new zzpp(sb.toString(), e4);
        }
    }
}
