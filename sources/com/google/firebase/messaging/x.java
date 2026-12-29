package com.google.firebase.messaging;

import android.text.TextUtils;
import android.util.Log;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f9316d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9319c;

    private x(String str, String str2) {
        this.f9317a = d(str2, str);
        this.f9318b = str;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append("!");
        sb.append(str2);
        this.f9319c = sb.toString();
    }

    static x a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("!", -1);
        if (strArrSplit.length != 2) {
            return null;
        }
        return new x(strArrSplit[0], strArrSplit[1]);
    }

    private static String d(String str, String str2) {
        if (str != null && str.startsWith("/topics/")) {
            Log.w("FirebaseMessaging", String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", str2));
            str = str.substring(8);
        }
        if (str == null || !f9316d.matcher(str).matches()) {
            throw new IllegalArgumentException(String.format("Invalid topic name: %s does not match the allowed format %s.", str, "[a-zA-Z0-9-_.~%]{1,900}"));
        }
        return str;
    }

    public String b() {
        return this.f9318b;
    }

    public String c() {
        return this.f9317a;
    }

    public String e() {
        return this.f9319c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f9317a.equals(xVar.f9317a) && this.f9318b.equals(xVar.f9318b);
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.n.c(this.f9318b, this.f9317a);
    }
}
