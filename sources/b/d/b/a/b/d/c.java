package b.d.b.a.b.d;

import b.d.b.a.d.x;
import com.google.api.client.http.n;
import com.google.api.client.http.p;
import com.google.api.client.http.s;
import com.google.api.client.http.w;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: MediaUploadErrorHandler.java */
/* JADX INFO: loaded from: classes.dex */
class c implements w, n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Logger f2700d = Logger.getLogger(c.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f2701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f2702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w f2703c;

    public c(a aVar, p pVar) {
        x.d(aVar);
        this.f2701a = aVar;
        this.f2702b = pVar.f();
        this.f2703c = pVar.m();
        pVar.s(this);
        pVar.y(this);
    }

    @Override // com.google.api.client.http.n
    public boolean a(p pVar, boolean z) throws IOException {
        n nVar = this.f2702b;
        boolean z2 = nVar != null && nVar.a(pVar, z);
        if (z2) {
            try {
                this.f2701a.i();
            } catch (IOException e2) {
                f2700d.log(Level.WARNING, "exception thrown while calling server callback", (Throwable) e2);
            }
        }
        return z2;
    }

    @Override // com.google.api.client.http.w
    public boolean b(p pVar, s sVar, boolean z) throws IOException {
        w wVar = this.f2703c;
        boolean z2 = wVar != null && wVar.b(pVar, sVar, z);
        if (z2 && z && sVar.g() / 100 == 5) {
            try {
                this.f2701a.i();
            } catch (IOException e2) {
                f2700d.log(Level.WARNING, "exception thrown while calling server callback", (Throwable) e2);
            }
        }
        return z2;
    }
}
