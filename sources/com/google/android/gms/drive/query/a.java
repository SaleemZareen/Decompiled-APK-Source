package com.google.android.gms.drive.query;

import com.google.android.gms.common.internal.p;
import com.google.android.gms.drive.query.internal.zzb;
import com.google.android.gms.drive.query.internal.zzr;
import com.google.android.gms.drive.query.internal.zzx;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static Filter a(Filter filter, Filter... filterArr) {
        p.l(filter, "Filter may not be null.");
        p.l(filterArr, "Additional filters may not be null.");
        return new zzr(zzx.h, filter, filterArr);
    }

    public static <T> Filter b(com.google.android.gms.drive.metadata.b<T> bVar, T t) {
        p.l(bVar, "Field may not be null.");
        p.l(t, "Value may not be null.");
        return new zzb(zzx.g, bVar, t);
    }
}
