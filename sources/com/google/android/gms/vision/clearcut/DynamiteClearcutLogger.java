package com.google.android.gms.vision.clearcut;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.internal.vision.d1;
import com.google.android.gms.internal.vision.v;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
@Keep
public class DynamiteClearcutLogger {
    private static final ExecutorService zza = com.google.android.gms.internal.vision.a.a().zza(2, d1.f6555a);
    private b zzb = new b(0.03333333333333333d);
    private VisionClearcutLogger zzc;

    public DynamiteClearcutLogger(@RecentlyNonNull Context context) {
        this.zzc = new VisionClearcutLogger(context);
    }

    public final void zza(int i, v vVar) {
        if (i != 3 || this.zzb.a()) {
            zza.execute(new a(this, i, vVar));
        } else {
            b.d.a.c.g.a.d("Skipping image analysis log due to rate limiting", new Object[0]);
        }
    }
}
