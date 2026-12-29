package com.google.firebase.database.r;

import java.net.URI;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: HostInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f8650c;

    public f(String str, String str2, boolean z) {
        this.f8648a = str;
        this.f8649b = str2;
        this.f8650c = z;
    }

    public static URI a(String str, boolean z, String str2, String str3) {
        String str4 = (z ? "wss" : "ws") + "://" + str + "/.ws?ns=" + str2 + "&v=5";
        if (str3 != null) {
            str4 = str4 + "&ls=" + str3;
        }
        return URI.create(str4);
    }

    public String b() {
        return this.f8648a;
    }

    public String c() {
        return this.f8649b;
    }

    public boolean d() {
        return this.f8650c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("http");
        sb.append(this.f8650c ? "s" : BuildConfig.FLAVOR);
        sb.append("://");
        sb.append(this.f8648a);
        return sb.toString();
    }
}
