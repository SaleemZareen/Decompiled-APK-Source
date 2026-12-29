package com.google.firebase.auth.internal;

import android.text.TextUtils;
import com.google.android.gms.internal.p000firebaseauthapi.zzwk;
import com.google.firebase.auth.MultiFactorInfo;
import com.google.firebase.auth.PhoneMultiFactorInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class v {
    public static MultiFactorInfo a(zzwk zzwkVar) {
        if (zzwkVar == null || TextUtils.isEmpty(zzwkVar.zza())) {
            return null;
        }
        return new PhoneMultiFactorInfo(zzwkVar.W1(), zzwkVar.X1(), zzwkVar.Y1(), zzwkVar.zza());
    }

    public static List<MultiFactorInfo> b(List<zzwk> list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<zzwk> it = list.iterator();
        while (it.hasNext()) {
            MultiFactorInfo multiFactorInfoA = a(it.next());
            if (multiFactorInfoA != null) {
                arrayList.add(multiFactorInfoA);
            }
        }
        return arrayList;
    }
}
