package org.apache.http.impl.cookie;

import java.util.Collection;

/* JADX INFO: compiled from: RFC2965SpecFactory.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class g0 implements org.apache.http.cookie.i, org.apache.http.cookie.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.apache.http.cookie.h f12778a;

    public g0(String[] strArr, boolean z) {
        this.f12778a = new f0(strArr, z);
    }

    @Override // org.apache.http.cookie.i
    public org.apache.http.cookie.h a(org.apache.http.g0.e eVar) {
        if (eVar == null) {
            return new f0();
        }
        Collection collection = (Collection) eVar.h("http.protocol.cookie-datepatterns");
        return new f0(collection != null ? (String[]) collection.toArray(new String[collection.size()]) : null, eVar.g("http.protocol.single-cookie-header", false));
    }

    @Override // org.apache.http.cookie.j
    public org.apache.http.cookie.h b(org.apache.http.i0.e eVar) {
        return this.f12778a;
    }

    public g0() {
        this(null, false);
    }
}
