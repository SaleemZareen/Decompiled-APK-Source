package com.google.android.gms.common.api;

import android.text.TextUtils;
import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class AvailabilityException extends Exception {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a.e.a<com.google.android.gms.common.api.internal.b<?>, ConnectionResult> f4763f;

    public AvailabilityException(a.e.a<com.google.android.gms.common.api.internal.b<?>, ConnectionResult> aVar) {
        this.f4763f = aVar;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        for (com.google.android.gms.common.api.internal.b<?> bVar : this.f4763f.keySet()) {
            ConnectionResult connectionResult = this.f4763f.get(bVar);
            com.google.android.gms.common.internal.p.k(connectionResult);
            ConnectionResult connectionResult2 = connectionResult;
            z &= !connectionResult2.a2();
            String strB = bVar.b();
            String strValueOf = String.valueOf(connectionResult2);
            StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 2 + String.valueOf(strValueOf).length());
            sb.append(strB);
            sb.append(": ");
            sb.append(strValueOf);
            arrayList.add(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder();
        if (z) {
            sb2.append("None of the queried APIs are available. ");
        } else {
            sb2.append("Some of the queried APIs are unavailable. ");
        }
        sb2.append(TextUtils.join("; ", arrayList));
        return sb2.toString();
    }
}
