package org.apache.http.client.r;

import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import org.apache.http.HttpException;
import org.apache.http.o;
import org.apache.http.p;

/* JADX INFO: compiled from: RequestDefaultHeaders.java */
/* JADX INFO: loaded from: classes2.dex */
public class f implements p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Collection<? extends org.apache.http.d> f12494f;

    public f(Collection<? extends org.apache.http.d> collection) {
        this.f12494f = collection;
    }

    @Override // org.apache.http.p
    public void a(o oVar, org.apache.http.i0.e eVar) throws HttpException, IOException {
        org.apache.http.j0.a.i(oVar, "HTTP request");
        if (oVar.l().e().equalsIgnoreCase("CONNECT")) {
            return;
        }
        Collection<? extends org.apache.http.d> collection = (Collection) oVar.getParams().h("http.default-headers");
        if (collection == null) {
            collection = this.f12494f;
        }
        if (collection != null) {
            Iterator<? extends org.apache.http.d> it = collection.iterator();
            while (it.hasNext()) {
                oVar.q(it.next());
            }
        }
    }

    public f() {
        this(null);
    }
}
