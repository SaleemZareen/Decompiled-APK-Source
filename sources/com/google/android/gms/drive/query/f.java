package com.google.android.gms.drive.query;

import com.google.android.gms.drive.query.internal.g;
import com.google.android.gms.drive.query.internal.zzx;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class f implements g<String> {
    @Override // com.google.android.gms.drive.query.internal.g
    public final /* synthetic */ String o() {
        return "ownedByMe()";
    }

    @Override // com.google.android.gms.drive.query.internal.g
    public final /* synthetic */ String p() {
        return "all()";
    }

    @Override // com.google.android.gms.drive.query.internal.g
    public final /* synthetic */ String q(com.google.android.gms.drive.metadata.a aVar, Object obj) {
        return String.format("has(%s,%s)", aVar.getName(), obj);
    }

    @Override // com.google.android.gms.drive.query.internal.g
    public final /* synthetic */ String r(com.google.android.gms.drive.metadata.d dVar, Object obj) {
        return String.format("contains(%s,%s)", dVar.getName(), obj);
    }

    @Override // com.google.android.gms.drive.query.internal.g
    public final /* synthetic */ String s(com.google.android.gms.drive.metadata.a aVar) {
        return String.format("fieldOnly(%s)", aVar.getName());
    }

    @Override // com.google.android.gms.drive.query.internal.g
    public final /* synthetic */ String t(zzx zzxVar, com.google.android.gms.drive.metadata.a aVar, Object obj) {
        return String.format("cmp(%s,%s,%s)", zzxVar.W1(), aVar.getName(), obj);
    }

    @Override // com.google.android.gms.drive.query.internal.g
    public final /* synthetic */ String u(String str) {
        return String.format("fullTextSearch(%s)", str);
    }

    @Override // com.google.android.gms.drive.query.internal.g
    public final /* synthetic */ String v(zzx zzxVar, List<String> list) {
        StringBuilder sb = new StringBuilder(String.valueOf(zzxVar.W1()).concat("("));
        String str = BuildConfig.FLAVOR;
        for (String str2 : list) {
            sb.append(str);
            sb.append(str2);
            str = ",";
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.drive.query.internal.g
    public final /* synthetic */ String zza(String str) {
        return String.format("not(%s)", str);
    }
}
