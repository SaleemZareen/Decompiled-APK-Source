package org.apache.http.c0.i.l;

import java.nio.charset.Charset;
import org.apache.http.c0.f;

/* JADX INFO: compiled from: AbstractContentBody.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f12470a;

    public a(f fVar) {
        org.apache.http.j0.a.i(fVar, "Content type");
        this.f12470a = fVar;
    }

    @Override // org.apache.http.c0.i.l.c
    public String d() {
        Charset charsetF = this.f12470a.f();
        if (charsetF != null) {
            return charsetF.name();
        }
        return null;
    }

    @Override // org.apache.http.c0.i.l.c
    public String e() {
        return this.f12470a.g();
    }

    public f g() {
        return this.f12470a;
    }
}
