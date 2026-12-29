package com.google.android.gms.internal.auth;

import android.net.Uri;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.e.g f5334a;

    q(a.e.g gVar) {
        this.f5334a = gVar;
    }

    public final String a(Uri uri, String str, String str2, String str3) {
        if (uri == null) {
            return null;
        }
        a.e.g gVar = (a.e.g) this.f5334a.get(uri.toString());
        if (gVar == null) {
            return null;
        }
        return (String) gVar.get(BuildConfig.FLAVOR.concat(String.valueOf(str3)));
    }
}
