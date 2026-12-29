package org.apache.http.auth;

import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: AuthSchemeRegistry.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class f implements org.apache.http.b0.a<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, d> f12418a = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: AuthSchemeRegistry.java */
    class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f12419a;

        a(String str) {
            this.f12419a = str;
        }

        @Override // org.apache.http.auth.e
        public c b(org.apache.http.i0.e eVar) {
            return f.this.b(this.f12419a, ((org.apache.http.o) eVar.a("http.request")).getParams());
        }
    }

    public c b(String str, org.apache.http.g0.e eVar) throws IllegalStateException {
        org.apache.http.j0.a.i(str, "Name");
        d dVar = this.f12418a.get(str.toLowerCase(Locale.ENGLISH));
        if (dVar != null) {
            return dVar.a(eVar);
        }
        throw new IllegalStateException("Unsupported authentication scheme: " + str);
    }

    @Override // org.apache.http.b0.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public e a(String str) {
        return new a(str);
    }

    public void d(String str, d dVar) {
        org.apache.http.j0.a.i(str, "Name");
        org.apache.http.j0.a.i(dVar, "Authentication scheme factory");
        this.f12418a.put(str.toLowerCase(Locale.ENGLISH), dVar);
    }
}
