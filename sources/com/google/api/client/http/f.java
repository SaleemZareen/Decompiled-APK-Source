package com.google.api.client.http;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: compiled from: FileContent.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f7748c;

    public f(String str, File file) {
        super(str);
        b.d.b.a.d.x.d(file);
        this.f7748c = file;
    }

    @Override // com.google.api.client.http.i
    public long d() {
        return this.f7748c.length();
    }

    @Override // com.google.api.client.http.i
    public boolean e() {
        return true;
    }

    @Override // com.google.api.client.http.b
    public InputStream f() throws FileNotFoundException {
        return new FileInputStream(this.f7748c);
    }

    @Override // com.google.api.client.http.b
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public f h(String str) {
        super.h(str);
        return this;
    }
}
