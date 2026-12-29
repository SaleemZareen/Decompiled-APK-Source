package com.google.android.gms.vision.clearcut;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.internal.vision.d;
import com.google.android.gms.internal.vision.p1;
import com.google.android.gms.internal.vision.v;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
@Keep
public class VisionClearcutLogger {
    private final com.google.android.gms.clearcut.a zza;
    private boolean zzb = true;

    public VisionClearcutLogger(@RecentlyNonNull Context context) {
        this.zza = new com.google.android.gms.clearcut.a(context, "VISION", null);
    }

    public final void zza(int i, v vVar) {
        byte[] bArrH = vVar.h();
        if (i < 0 || i > 3) {
            b.d.a.c.g.a.c("Illegal event code: %d", Integer.valueOf(i));
            return;
        }
        try {
            if (this.zzb) {
                com.google.android.gms.clearcut.a.C0174a c0174aA = this.zza.a(bArrH);
                c0174aA.b(i);
                c0174aA.a();
            } else {
                v.a aVarU = v.u();
                try {
                    aVarU.k(bArrH, 0, bArrH.length, p1.c());
                    b.d.a.c.g.a.a("Would have logged:\n%s", aVarU.toString());
                } catch (Exception e2) {
                    b.d.a.c.g.a.b(e2, "Parsing error", new Object[0]);
                }
            }
        } catch (Exception e3) {
            d.b(e3);
            b.d.a.c.g.a.b(e3, "Failed to log", new Object[0]);
        }
    }
}
