package org.apache.http.i0;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.o;
import org.apache.http.p;

/* JADX INFO: compiled from: RequestUserAgent.java */
/* JADX INFO: loaded from: classes2.dex */
public class m implements p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f12634f;

    public m(String str) {
        this.f12634f = str;
    }

    @Override // org.apache.http.p
    public void a(o oVar, e eVar) throws HttpException, IOException {
        org.apache.http.j0.a.i(oVar, "HTTP request");
        if (oVar.t("User-Agent")) {
            return;
        }
        org.apache.http.g0.e params = oVar.getParams();
        String str = params != null ? (String) params.h("http.useragent") : null;
        if (str == null) {
            str = this.f12634f;
        }
        if (str != null) {
            oVar.k("User-Agent", str);
        }
    }

    public m() {
        this(null);
    }
}
