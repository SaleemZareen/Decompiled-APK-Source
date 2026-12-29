package com.google.android.gms.measurement;

import a.n.a.a;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.measurement.internal.e4;
import com.google.android.gms.measurement.internal.f4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementReceiver extends a implements e4 {
    private f4 h;

    @Override // com.google.android.gms.measurement.internal.e4
    public void a(@RecentlyNonNull Context context, @RecentlyNonNull Intent intent) {
        a.c(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@RecentlyNonNull Context context, @RecentlyNonNull Intent intent) {
        if (this.h == null) {
            this.h = new f4(this);
        }
        this.h.b(context, intent);
    }
}
