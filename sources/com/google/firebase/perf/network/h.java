package com.google.firebase.perf.network;

import java.util.regex.Pattern;
import org.apache.http.n;
import org.apache.http.q;

/* JADX INFO: compiled from: NetworkRequestMetricBuilderUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f9488a = Pattern.compile("(^|.*\\s)datatransport/\\S+ android/($|\\s.*)");

    public static Long a(n nVar) {
        try {
            org.apache.http.d dVarV = nVar.v("content-length");
            if (dVarV != null) {
                return Long.valueOf(Long.parseLong(dVarV.getValue()));
            }
            return null;
        } catch (NumberFormatException unused) {
            com.google.firebase.perf.g.a.e().a("The content-length value is not a valid number");
            return null;
        }
    }

    public static String b(q qVar) {
        String value;
        org.apache.http.d dVarV = qVar.v("content-type");
        if (dVarV == null || (value = dVarV.getValue()) == null) {
            return null;
        }
        return value;
    }

    public static boolean c(String str) {
        return str == null || !f9488a.matcher(str).matches();
    }

    public static void d(com.google.firebase.perf.f.a aVar) {
        if (!aVar.f()) {
            aVar.l();
        }
        aVar.b();
    }
}
