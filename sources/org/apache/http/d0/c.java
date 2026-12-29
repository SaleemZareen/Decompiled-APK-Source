package org.apache.http.d0;

import java.util.Locale;
import org.apache.http.f0.h;
import org.apache.http.q;
import org.apache.http.r;
import org.apache.http.w;
import org.apache.http.y;

/* JADX INFO: compiled from: DefaultHttpResponseFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f12555b = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final w f12556a;

    public c(w wVar) {
        org.apache.http.j0.a.i(wVar, "Reason phrase catalog");
        this.f12556a = wVar;
    }

    @Override // org.apache.http.r
    public q a(y yVar, org.apache.http.i0.e eVar) {
        org.apache.http.j0.a.i(yVar, "Status line");
        return new h(yVar, this.f12556a, b(eVar));
    }

    protected Locale b(org.apache.http.i0.e eVar) {
        return Locale.getDefault();
    }

    public c() {
        this(d.f12557a);
    }
}
