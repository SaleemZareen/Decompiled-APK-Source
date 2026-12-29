package com.jbs.hk.c.i;

/* JADX INFO: compiled from: AccountDeleteFormData.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f11064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f11065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f11066c;

    public a(String str, String str2, float f2) {
        this.f11064a = str;
        this.f11065b = str2;
        this.f11066c = f2;
    }

    public String a() {
        return this.f11064a;
    }

    public String b() {
        return this.f11065b;
    }

    public float c() {
        return this.f11066c;
    }

    public String toString() {
        return "AccountDeleteFormData{leaving_reason='" + this.f11064a + "', other_reason_message='" + this.f11065b + "', ratingBar_value=" + this.f11066c + '}';
    }
}
