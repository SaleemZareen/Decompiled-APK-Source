package com.google.firebase.auth;

import android.net.Uri;
import java.util.Set;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f7946d;

    static {
        new p();
    }

    private a(String str) {
        String strD = d(str, "apiKey");
        this.f7943a = strD;
        String strD2 = d(str, "oobCode");
        this.f7944b = strD2;
        String strD3 = d(str, "mode");
        this.f7945c = strD3;
        if (strD == null || strD2 == null || strD3 == null) {
            throw new IllegalArgumentException(String.format("%s, %s and %s are required in a valid action code URL", "apiKey", "oobCode", "mode"));
        }
        d(str, "continueUrl");
        d(str, "languageCode");
        this.f7946d = d(str, "tenantId");
    }

    public static a b(String str) {
        com.google.android.gms.common.internal.p.g(str);
        try {
            return new a(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    private static final String d(String str, String str2) {
        Uri uri = Uri.parse(str);
        try {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames.contains(str2)) {
                return uri.getQueryParameter(str2);
            }
            if (queryParameterNames.contains("link")) {
                return Uri.parse(uri.getQueryParameter("link")).getQueryParameter(str2);
            }
            return null;
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    public String a() {
        return this.f7944b;
    }

    public final String c() {
        return this.f7946d;
    }
}
