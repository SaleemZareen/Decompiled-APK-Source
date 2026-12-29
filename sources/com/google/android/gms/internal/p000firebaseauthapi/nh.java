package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class nh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f6009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final gi f6010b;

    public nh(String str, gi giVar) {
        this.f6009a = str;
        this.f6010b = giVar;
    }

    final String a(String str, String str2) {
        String str3 = this.f6009a;
        int length = String.valueOf(str3).length();
        StringBuilder sb = new StringBuilder(length + 5 + str.length() + String.valueOf(str2).length());
        sb.append(str3);
        sb.append(str);
        sb.append("?key=");
        sb.append(str2);
        return sb.toString();
    }
}
