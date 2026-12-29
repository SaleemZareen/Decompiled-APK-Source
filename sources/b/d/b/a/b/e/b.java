package b.d.b.a.b.e;

import b.d.b.a.d.m;
import b.d.b.a.d.x;
import com.google.api.client.http.HttpResponseException;
import com.google.api.client.http.b0;
import com.google.api.client.http.e;
import com.google.api.client.http.g;
import com.google.api.client.http.h;
import com.google.api.client.http.i;
import com.google.api.client.http.p;
import com.google.api.client.http.q;
import com.google.api.client.http.s;
import com.google.api.client.http.t;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: AbstractGoogleClientRequest.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<T> extends m {
    private final b.d.b.a.b.e.a h;
    private final String i;
    private final String j;
    private final i k;
    private com.google.api.client.http.m l = new com.google.api.client.http.m();
    private boolean m;
    private Class<T> n;
    private b.d.b.a.b.d.a o;

    /* JADX INFO: compiled from: AbstractGoogleClientRequest.java */
    class a implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t f2716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p f2717b;

        a(t tVar, p pVar) {
            this.f2716a = tVar;
            this.f2717b = pVar;
        }

        @Override // com.google.api.client.http.t
        public void a(s sVar) throws IOException {
            t tVar = this.f2716a;
            if (tVar != null) {
                tVar.a(sVar);
            }
            if (!sVar.k() && this.f2717b.k()) {
                throw b.this.q(sVar);
            }
        }
    }

    /* JADX INFO: renamed from: b.d.b.a.b.e.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractGoogleClientRequest.java */
    private static class C0094b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f2719a = e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f2720b = c(System.getProperty("os.name"));

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f2721c = d(System.getProperty("os.version"));

        /* JADX INFO: Access modifiers changed from: private */
        public static String b(b.d.b.a.b.e.a aVar) {
            return String.format("java/%s http-google-%s/%s %s/%s", f2719a, c(aVar.getClass().getSimpleName()), d(b.d.b.a.b.a.f2691d), f2720b, f2721c);
        }

        private static String c(String str) {
            return str.toLowerCase().replaceAll("[^\\w\\d\\-]", "-");
        }

        private static String d(String str) {
            Matcher matcher = Pattern.compile("(\\d+\\.\\d+\\.\\d+).*").matcher(str);
            return matcher.find() ? matcher.group(1) : str;
        }

        private static String e() {
            String property = System.getProperty("java.version");
            return property.startsWith("9") ? "9.0.0" : d(property);
        }
    }

    protected b(b.d.b.a.b.e.a aVar, String str, String str2, i iVar, Class<T> cls) {
        x.d(cls);
        this.n = cls;
        x.d(aVar);
        this.h = aVar;
        x.d(str);
        this.i = str;
        x.d(str2);
        this.j = str2;
        this.k = iVar;
        String strA = aVar.a();
        if (strA != null) {
            this.l.Q(strA + " Google-API-Java-Client");
        } else {
            this.l.Q("Google-API-Java-Client");
        }
        this.l.e("X-Goog-Api-Client", C0094b.b(aVar));
    }

    private p g(boolean z) throws IOException {
        boolean z2 = true;
        x.a(this.o == null);
        if (z && !this.i.equals("GET")) {
            z2 = false;
        }
        x.a(z2);
        p pVarB = m().e().b(z ? "HEAD" : this.i, h(), this.k);
        new b.d.b.a.b.b().a(pVarB);
        pVarB.u(m().d());
        if (this.k == null && (this.i.equals("POST") || this.i.equals("PUT") || this.i.equals("PATCH"))) {
            pVarB.q(new e());
        }
        pVarB.e().putAll(this.l);
        if (!this.m) {
            pVarB.r(new g());
        }
        pVarB.w(new a(pVarB.j(), pVarB));
        return pVarB;
    }

    private s l(boolean z) throws IOException {
        s sVarP;
        if (this.o == null) {
            sVarP = g(z).a();
        } else {
            h hVarH = h();
            boolean zK = m().e().b(this.i, hVarH, this.k).k();
            b.d.b.a.b.d.a aVar = this.o;
            aVar.l(this.l);
            aVar.k(this.m);
            sVarP = aVar.p(hVarH);
            sVarP.f().u(m().d());
            if (zK && !sVarP.k()) {
                throw q(sVarP);
            }
        }
        sVarP.e();
        sVarP.g();
        sVarP.h();
        return sVarP;
    }

    public h h() {
        return new h(b0.b(this.h.b(), this.j, this, true));
    }

    public T i() throws IOException {
        return (T) k().l(this.n);
    }

    public s k() throws IOException {
        return l(false);
    }

    public b.d.b.a.b.e.a m() {
        return this.h;
    }

    protected final void p(com.google.api.client.http.b bVar) {
        q qVarE = this.h.e();
        b.d.b.a.b.d.a aVar = new b.d.b.a.b.d.a(bVar, qVarE.d(), qVarE.c());
        this.o = aVar;
        aVar.m(this.i);
        i iVar = this.k;
        if (iVar != null) {
            this.o.n(iVar);
        }
    }

    protected IOException q(s sVar) {
        return new HttpResponseException(sVar);
    }

    @Override // b.d.b.a.d.m
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public b<T> e(String str, Object obj) {
        super.e(str, obj);
        return this;
    }
}
