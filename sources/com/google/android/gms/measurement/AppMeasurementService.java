package com.google.android.gms.measurement;

import a.n.a.a;
import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.measurement.internal.l8;
import com.google.android.gms.measurement.internal.m8;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementService extends Service implements l8 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private m8<AppMeasurementService> f6758f;

    private final m8<AppMeasurementService> c() {
        if (this.f6758f == null) {
            this.f6758f = new m8<>(this);
        }
        return this.f6758f;
    }

    @Override // com.google.android.gms.measurement.internal.l8
    public final void a(@RecentlyNonNull Intent intent) {
        a.b(intent);
    }

    @Override // com.google.android.gms.measurement.internal.l8
    public final void b(@RecentlyNonNull JobParameters jobParameters, boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    @RecentlyNonNull
    public IBinder onBind(@RecentlyNonNull Intent intent) {
        return c().e(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        c().a();
    }

    @Override // android.app.Service
    public void onDestroy() {
        c().b();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(@RecentlyNonNull Intent intent) {
        c().h(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(@RecentlyNonNull Intent intent, int i, int i2) {
        c().c(intent, i, i2);
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(@RecentlyNonNull Intent intent) {
        c().f(intent);
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.l8
    public final boolean zza(int i) {
        return stopSelfResult(i);
    }
}
