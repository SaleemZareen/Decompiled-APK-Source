package org.apache.http.impl.cookie;

import java.util.Collection;

/* JADX INFO: compiled from: BrowserCompatSpecFactory.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class n implements org.apache.http.cookie.i, org.apache.http.cookie.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f12781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.apache.http.cookie.h f12782b;

    /* JADX INFO: compiled from: BrowserCompatSpecFactory.java */
    public enum a {
        SECURITYLEVEL_DEFAULT,
        SECURITYLEVEL_IE_MEDIUM
    }

    public n(String[] strArr, a aVar) {
        this.f12781a = aVar;
        this.f12782b = new m(strArr, aVar);
    }

    @Override // org.apache.http.cookie.i
    public org.apache.http.cookie.h a(org.apache.http.g0.e eVar) {
        if (eVar == null) {
            return new m(null, this.f12781a);
        }
        Collection collection = (Collection) eVar.h("http.protocol.cookie-datepatterns");
        return new m(collection != null ? (String[]) collection.toArray(new String[collection.size()]) : null, this.f12781a);
    }

    @Override // org.apache.http.cookie.j
    public org.apache.http.cookie.h b(org.apache.http.i0.e eVar) {
        return this.f12782b;
    }

    public n() {
        this(null, a.SECURITYLEVEL_DEFAULT);
    }
}
