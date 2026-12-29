package org.apache.http.cookie;

import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.o;

/* JADX INFO: compiled from: CookieSpecRegistry.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class k implements org.apache.http.b0.a<j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, i> f12551a = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: CookieSpecRegistry.java */
    class a implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f12552a;

        a(String str) {
            this.f12552a = str;
        }

        @Override // org.apache.http.cookie.j
        public h b(org.apache.http.i0.e eVar) {
            return k.this.b(this.f12552a, ((o) eVar.a("http.request")).getParams());
        }
    }

    public h b(String str, org.apache.http.g0.e eVar) throws IllegalStateException {
        org.apache.http.j0.a.i(str, "Name");
        i iVar = this.f12551a.get(str.toLowerCase(Locale.ENGLISH));
        if (iVar != null) {
            return iVar.a(eVar);
        }
        throw new IllegalStateException("Unsupported cookie spec: " + str);
    }

    @Override // org.apache.http.b0.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public j a(String str) {
        return new a(str);
    }

    public void d(String str, i iVar) {
        org.apache.http.j0.a.i(str, "Name");
        org.apache.http.j0.a.i(iVar, "Cookie spec factory");
        this.f12551a.put(str.toLowerCase(Locale.ENGLISH), iVar);
    }
}
