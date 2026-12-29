package com.google.api.client.http;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: compiled from: ByteArrayContent.java */
/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f7738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f7739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f7740e;

    public d(String str, byte[] bArr, int i, int i2) {
        super(str);
        b.d.b.a.d.x.d(bArr);
        this.f7738c = bArr;
        b.d.b.a.d.x.c(i >= 0 && i2 >= 0 && i + i2 <= bArr.length, "offset %s, length %s, array length %s", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(bArr.length));
        this.f7739d = i;
        this.f7740e = i2;
    }

    @Override // com.google.api.client.http.i
    public long d() {
        return this.f7740e;
    }

    @Override // com.google.api.client.http.i
    public boolean e() {
        return true;
    }

    @Override // com.google.api.client.http.b
    public InputStream f() {
        return new ByteArrayInputStream(this.f7738c, this.f7739d, this.f7740e);
    }

    @Override // com.google.api.client.http.b
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public d h(String str) {
        super.h(str);
        return this;
    }
}
