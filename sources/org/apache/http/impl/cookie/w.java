package org.apache.http.impl.cookie;

import java.util.Collection;

/* JADX INFO: compiled from: NetscapeDraftSpecFactory.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class w implements org.apache.http.cookie.i, org.apache.http.cookie.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.apache.http.cookie.h f12791a;

    public w(String[] strArr) {
        this.f12791a = new v(strArr);
    }

    @Override // org.apache.http.cookie.i
    public org.apache.http.cookie.h a(org.apache.http.g0.e eVar) {
        if (eVar == null) {
            return new v();
        }
        Collection collection = (Collection) eVar.h("http.protocol.cookie-datepatterns");
        return new v(collection != null ? (String[]) collection.toArray(new String[collection.size()]) : null);
    }

    @Override // org.apache.http.cookie.j
    public org.apache.http.cookie.h b(org.apache.http.i0.e eVar) {
        return this.f12791a;
    }

    public w() {
        this(null);
    }
}
