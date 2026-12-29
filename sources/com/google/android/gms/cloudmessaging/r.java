package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@16.0.0 */
/* JADX INFO: loaded from: classes.dex */
abstract class r<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f4734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.gms.tasks.k<T> f4735b = new com.google.android.gms.tasks.k<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f4736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Bundle f4737d;

    r(int i, int i2, Bundle bundle) {
        this.f4734a = i;
        this.f4736c = i2;
        this.f4737d = bundle;
    }

    abstract void a(Bundle bundle);

    final void b(zzp zzpVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(this);
            String strValueOf2 = String.valueOf(zzpVar);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 14 + String.valueOf(strValueOf2).length());
            sb.append("Failing ");
            sb.append(strValueOf);
            sb.append(" with ");
            sb.append(strValueOf2);
            Log.d("MessengerIpcClient", sb.toString());
        }
        this.f4735b.b(zzpVar);
    }

    final void c(T t) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(this);
            String strValueOf2 = String.valueOf(t);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 16 + String.valueOf(strValueOf2).length());
            sb.append("Finishing ");
            sb.append(strValueOf);
            sb.append(" with ");
            sb.append(strValueOf2);
            Log.d("MessengerIpcClient", sb.toString());
        }
        this.f4735b.c(t);
    }

    abstract boolean d();

    public String toString() {
        int i = this.f4736c;
        int i2 = this.f4734a;
        boolean zD = d();
        StringBuilder sb = new StringBuilder(55);
        sb.append("Request { what=");
        sb.append(i);
        sb.append(" id=");
        sb.append(i2);
        sb.append(" oneWay=");
        sb.append(zD);
        sb.append("}");
        return sb.toString();
    }
}
