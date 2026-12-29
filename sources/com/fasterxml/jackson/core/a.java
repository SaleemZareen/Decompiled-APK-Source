package com.fasterxml.jackson.core;

/* JADX INFO: compiled from: JsonEncoding.java */
/* JADX INFO: loaded from: classes.dex */
public enum a {
    UTF8("UTF-8", false, 8),
    UTF16_BE("UTF-16BE", true, 16),
    UTF16_LE("UTF-16LE", false, 16),
    UTF32_BE("UTF-32BE", true, 32),
    UTF32_LE("UTF-32LE", false, 32);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f4238f;
    private final boolean g;
    private final int h;

    a(String str, boolean z, int i) {
        this.f4238f = str;
        this.g = z;
        this.h = i;
    }

    public int a() {
        return this.h;
    }

    public String g() {
        return this.f4238f;
    }

    public boolean h() {
        return this.g;
    }
}
