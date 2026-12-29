package com.google.android.libraries.places.internal;

import java.util.logging.Logger;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzfp {
    private static final Logger zza = Logger.getLogger(zzfp.class.getName());
    private static final zzfq zzb = new zza();

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    private static final class zza {
        private zza() {
        }
    }

    private zzfp() {
    }

    static String zza(@NullableDecl String str) {
        return str == null ? BuildConfig.FLAVOR : str;
    }
}
