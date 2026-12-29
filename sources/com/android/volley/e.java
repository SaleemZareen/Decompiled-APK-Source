package com.android.volley;

import android.text.TextUtils;

/* JADX INFO: compiled from: Header.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3041b;

    public e(String str, String str2) {
        this.f3040a = str;
        this.f3041b = str2;
    }

    public final String a() {
        return this.f3040a;
    }

    public final String b() {
        return this.f3041b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return TextUtils.equals(this.f3040a, eVar.f3040a) && TextUtils.equals(this.f3041b, eVar.f3041b);
    }

    public int hashCode() {
        return (this.f3040a.hashCode() * 31) + this.f3041b.hashCode();
    }

    public String toString() {
        return "Header[name=" + this.f3040a + ",value=" + this.f3041b + "]";
    }
}
