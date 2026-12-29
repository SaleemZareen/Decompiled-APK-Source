package com.google.android.gms.phenotype;

import android.net.Uri;
import b.d.a.c.d.k.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.g<e> f7193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.AbstractC0175a<e, com.google.android.gms.common.api.a.d.c> f7194b;

    static {
        com.google.android.gms.common.api.a.g<e> gVar = new com.google.android.gms.common.api.a.g<>();
        f7193a = gVar;
        c cVar = new c();
        f7194b = cVar;
        new com.google.android.gms.common.api.a("Phenotype.API", cVar, gVar);
    }

    public static Uri a(String str) {
        String strValueOf = String.valueOf(Uri.encode(str));
        return Uri.parse(strValueOf.length() != 0 ? "content://com.google.android.gms.phenotype/".concat(strValueOf) : new String("content://com.google.android.gms.phenotype/"));
    }
}
