package com.google.android.gms.internal.measurement;

import android.net.Uri;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Map<String, String>> f6345a;

    i3(Map<String, Map<String, String>> map) {
        this.f6345a = map;
    }

    public final String a(Uri uri, String str, String str2, String str3) {
        if (uri == null) {
            return null;
        }
        Map<String, String> map = this.f6345a.get(uri.toString());
        if (map == null) {
            return null;
        }
        String strValueOf = String.valueOf(str3);
        return map.get(strValueOf.length() != 0 ? BuildConfig.FLAVOR.concat(strValueOf) : new String(BuildConfig.FLAVOR));
    }
}
