package com.google.android.gms.internal.measurement;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class o3 extends u3<Long> {
    o3(s3 s3Var, String str, Long l, boolean z) {
        super(s3Var, str, l, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.u3
    final /* bridge */ /* synthetic */ Long a(Object obj) {
        try {
            return Long.valueOf(Long.parseLong((String) obj));
        } catch (NumberFormatException unused) {
            String strD = super.d();
            String str = (String) obj;
            StringBuilder sb = new StringBuilder(String.valueOf(strD).length() + 25 + str.length());
            sb.append("Invalid long value for ");
            sb.append(strD);
            sb.append(": ");
            sb.append(str);
            Log.e("PhenotypeFlag", sb.toString());
            return null;
        }
    }
}
