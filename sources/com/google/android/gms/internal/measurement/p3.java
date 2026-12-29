package com.google.android.gms.internal.measurement;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class p3 extends u3<Boolean> {
    p3(s3 s3Var, String str, Boolean bool, boolean z) {
        super(s3Var, str, bool, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.u3
    final /* bridge */ /* synthetic */ Boolean a(Object obj) {
        if (v2.f6477c.matcher(obj).matches()) {
            return Boolean.TRUE;
        }
        if (v2.f6478d.matcher(obj).matches()) {
            return Boolean.FALSE;
        }
        String strD = super.d();
        String str = (String) obj;
        StringBuilder sb = new StringBuilder(String.valueOf(strD).length() + 28 + str.length());
        sb.append("Invalid boolean value for ");
        sb.append(strD);
        sb.append(": ");
        sb.append(str);
        Log.e("PhenotypeFlag", sb.toString());
        return null;
    }
}
