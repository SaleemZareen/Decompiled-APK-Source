package b.d.b.a.b;

import com.google.api.client.http.c0;
import com.google.api.client.http.e;
import com.google.api.client.http.l;
import com.google.api.client.http.p;
import com.google.api.client.http.r;
import java.io.IOException;

/* JADX INFO: compiled from: MethodOverride.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements l, r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f2692a;

    public b() {
        this(false);
    }

    private boolean c(p pVar) throws IOException {
        String strH = pVar.h();
        if (strH.equals("POST")) {
            return false;
        }
        if (!strH.equals("GET") ? this.f2692a : pVar.n().k().length() > 2048) {
            return !pVar.l().e(strH);
        }
        return true;
    }

    @Override // com.google.api.client.http.l
    public void a(p pVar) throws IOException {
        if (c(pVar)) {
            String strH = pVar.h();
            pVar.v("POST");
            pVar.e().e("X-HTTP-Method-Override", strH);
            if (strH.equals("GET")) {
                pVar.q(new c0(pVar.n().clone()));
                pVar.n().clear();
            } else if (pVar.b() == null) {
                pVar.q(new e());
            }
        }
    }

    @Override // com.google.api.client.http.r
    public void b(p pVar) {
        pVar.t(this);
    }

    b(boolean z) {
        this.f2692a = z;
    }
}
