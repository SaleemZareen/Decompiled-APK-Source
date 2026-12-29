package e.m0.g;

import e.g0;
import e.i;
import e.i0;
import e.m0.h.e;
import e.y;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: CacheStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f11477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0 f11478b;

    /* JADX INFO: compiled from: CacheStrategy.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f11479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final g0 f11480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final i0 f11481c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Date f11482d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f11483e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Date f11484f;
        private String g;
        private Date h;
        private long i;
        private long j;
        private String k;
        private int l;

        public a(long j, g0 g0Var, i0 i0Var) {
            this.l = -1;
            this.f11479a = j;
            this.f11480b = g0Var;
            this.f11481c = i0Var;
            if (i0Var != null) {
                this.i = i0Var.s();
                this.j = i0Var.o();
                y yVarI = i0Var.i();
                int iH = yVarI.h();
                for (int i = 0; i < iH; i++) {
                    String strE = yVarI.e(i);
                    String strI = yVarI.i(i);
                    if ("Date".equalsIgnoreCase(strE)) {
                        this.f11482d = e.m0.h.d.b(strI);
                        this.f11483e = strI;
                    } else if ("Expires".equalsIgnoreCase(strE)) {
                        this.h = e.m0.h.d.b(strI);
                    } else if ("Last-Modified".equalsIgnoreCase(strE)) {
                        this.f11484f = e.m0.h.d.b(strI);
                        this.g = strI;
                    } else if ("ETag".equalsIgnoreCase(strE)) {
                        this.k = strI;
                    } else if ("Age".equalsIgnoreCase(strE)) {
                        this.l = e.d(strI, -1);
                    }
                }
            }
        }

        private long a() {
            Date date = this.f11482d;
            long jMax = date != null ? Math.max(0L, this.j - date.getTime()) : 0L;
            int i = this.l;
            if (i != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i));
            }
            long j = this.j;
            return jMax + (j - this.i) + (this.f11479a - j);
        }

        private long b() {
            i iVarB = this.f11481c.b();
            if (iVarB.d() != -1) {
                return TimeUnit.SECONDS.toMillis(iVarB.d());
            }
            if (this.h != null) {
                Date date = this.f11482d;
                long time = this.h.getTime() - (date != null ? date.getTime() : this.j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f11484f == null || this.f11481c.p().i().A() != null) {
                return 0L;
            }
            Date date2 = this.f11482d;
            long time2 = (date2 != null ? date2.getTime() : this.i) - this.f11484f.getTime();
            if (time2 > 0) {
                return time2 / 10;
            }
            return 0L;
        }

        private c d() {
            if (this.f11481c == null) {
                return new c(this.f11480b, null);
            }
            if (this.f11480b.e() && this.f11481c.f() == null) {
                return new c(this.f11480b, null);
            }
            if (!c.a(this.f11481c, this.f11480b)) {
                return new c(this.f11480b, null);
            }
            i iVarB = this.f11480b.b();
            if (iVarB.h() || e(this.f11480b)) {
                return new c(this.f11480b, null);
            }
            i iVarB2 = this.f11481c.b();
            long jA = a();
            long jB = b();
            if (iVarB.d() != -1) {
                jB = Math.min(jB, TimeUnit.SECONDS.toMillis(iVarB.d()));
            }
            long millis = 0;
            long millis2 = iVarB.f() != -1 ? TimeUnit.SECONDS.toMillis(iVarB.f()) : 0L;
            if (!iVarB2.g() && iVarB.e() != -1) {
                millis = TimeUnit.SECONDS.toMillis(iVarB.e());
            }
            if (!iVarB2.h()) {
                long j = millis2 + jA;
                if (j < millis + jB) {
                    i0.a aVarM = this.f11481c.m();
                    if (j >= jB) {
                        aVarM.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jA > 86400000 && f()) {
                        aVarM.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new c(null, aVarM.c());
                }
            }
            String str = this.k;
            String str2 = "If-Modified-Since";
            if (str != null) {
                str2 = "If-None-Match";
            } else if (this.f11484f != null) {
                str = this.g;
            } else {
                if (this.f11482d == null) {
                    return new c(this.f11480b, null);
                }
                str = this.f11483e;
            }
            y.a aVarF = this.f11480b.d().f();
            e.m0.c.f11467a.b(aVarF, str2, str);
            g0.a aVarG = this.f11480b.g();
            aVarG.c(aVarF.e());
            return new c(aVarG.a(), this.f11481c);
        }

        private static boolean e(g0 g0Var) {
            return (g0Var.c("If-Modified-Since") == null && g0Var.c("If-None-Match") == null) ? false : true;
        }

        private boolean f() {
            return this.f11481c.b().d() == -1 && this.h == null;
        }

        public c c() {
            c cVarD = d();
            return (cVarD.f11477a == null || !this.f11480b.b().j()) ? cVarD : new c(null, null);
        }
    }

    c(g0 g0Var, i0 i0Var) {
        this.f11477a = g0Var;
        this.f11478b = i0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r3.b().b() == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(e.i0 r3, e.g0 r4) {
        /*
            int r0 = r3.d()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L5a
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L5a
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L5a
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L5a
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L5a
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L5a
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L31
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L5a
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L5a
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L5a
            switch(r0) {
                case 300: goto L5a;
                case 301: goto L5a;
                case 302: goto L31;
                default: goto L30;
            }
        L30:
            goto L59
        L31:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.g(r0)
            if (r0 != 0) goto L5a
            e.i r0 = r3.b()
            int r0 = r0.d()
            r1 = -1
            if (r0 != r1) goto L5a
            e.i r0 = r3.b()
            boolean r0 = r0.c()
            if (r0 != 0) goto L5a
            e.i r0 = r3.b()
            boolean r0 = r0.b()
            if (r0 == 0) goto L59
            goto L5a
        L59:
            return r2
        L5a:
            e.i r3 = r3.b()
            boolean r3 = r3.i()
            if (r3 != 0) goto L6f
            e.i r3 = r4.b()
            boolean r3 = r3.i()
            if (r3 != 0) goto L6f
            r2 = 1
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: e.m0.g.c.a(e.i0, e.g0):boolean");
    }
}
