package b.d.b.a.b.e;

import b.d.b.a.d.c0;
import b.d.b.a.d.v;
import b.d.b.a.d.x;
import com.google.api.client.http.q;
import com.google.api.client.http.r;
import java.io.IOException;
import java.util.logging.Logger;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AbstractGoogleClient.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    private static final Logger g = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f2704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f2705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f2707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f2708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final v f2709f;

    /* JADX INFO: renamed from: b.d.b.a.b.e.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractGoogleClient.java */
    public static abstract class AbstractC0093a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.api.client.http.v f2710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c f2711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        r f2712c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final v f2713d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f2714e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f2715f;
        String g;
        String h;
        boolean i;
        boolean j;

        protected AbstractC0093a(com.google.api.client.http.v vVar, String str, String str2, v vVar2, r rVar) {
            x.d(vVar);
            this.f2710a = vVar;
            this.f2713d = vVar2;
            c(str);
            d(str2);
            this.f2712c = rVar;
        }

        public AbstractC0093a a(String str) {
            this.h = str;
            return this;
        }

        public AbstractC0093a b(String str) {
            this.g = str;
            return this;
        }

        public AbstractC0093a c(String str) {
            this.f2714e = a.h(str);
            return this;
        }

        public AbstractC0093a d(String str) {
            this.f2715f = a.i(str);
            return this;
        }
    }

    protected a(AbstractC0093a abstractC0093a) {
        this.f2705b = abstractC0093a.f2711b;
        this.f2706c = h(abstractC0093a.f2714e);
        this.f2707d = i(abstractC0093a.f2715f);
        String str = abstractC0093a.g;
        if (c0.a(abstractC0093a.h)) {
            g.warning("Application name is not set. Call Builder#setApplicationName.");
        }
        this.f2708e = abstractC0093a.h;
        r rVar = abstractC0093a.f2712c;
        this.f2704a = rVar == null ? abstractC0093a.f2710a.c() : abstractC0093a.f2710a.d(rVar);
        this.f2709f = abstractC0093a.f2713d;
        boolean z = abstractC0093a.i;
        boolean z2 = abstractC0093a.j;
    }

    static String h(String str) {
        x.e(str, "root URL cannot be null.");
        if (str.endsWith("/")) {
            return str;
        }
        return str + "/";
    }

    static String i(String str) {
        x.e(str, "service path cannot be null");
        if (str.length() == 1) {
            x.b("/".equals(str), "service path must equal \"/\" if it is of length 1.");
            return BuildConfig.FLAVOR;
        }
        if (str.length() <= 0) {
            return str;
        }
        if (!str.endsWith("/")) {
            str = str + "/";
        }
        return str.startsWith("/") ? str.substring(1) : str;
    }

    public final String a() {
        return this.f2708e;
    }

    public final String b() {
        return this.f2706c + this.f2707d;
    }

    public final c c() {
        return this.f2705b;
    }

    public v d() {
        return this.f2709f;
    }

    public final q e() {
        return this.f2704a;
    }

    public final String f() {
        return this.f2707d;
    }

    protected void g(b<?> bVar) throws IOException {
        if (c() != null) {
            c().a(bVar);
        }
    }
}
