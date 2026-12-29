package com.google.android.datatransport.cct.f;

import java.io.IOException;

/* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements com.google.firebase.encoders.g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.firebase.encoders.g.a f4476a = new b();

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class a implements com.google.firebase.encoders.c<com.google.android.datatransport.cct.f.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f4477a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4478b = com.google.firebase.encoders.b.b("sdkVersion");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4479c = com.google.firebase.encoders.b.b("model");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4480d = com.google.firebase.encoders.b.b("hardware");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4481e = com.google.firebase.encoders.b.b("device");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4482f = com.google.firebase.encoders.b.b("product");
        private static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.b("osBuild");
        private static final com.google.firebase.encoders.b h = com.google.firebase.encoders.b.b("manufacturer");
        private static final com.google.firebase.encoders.b i = com.google.firebase.encoders.b.b("fingerprint");
        private static final com.google.firebase.encoders.b j = com.google.firebase.encoders.b.b("locale");
        private static final com.google.firebase.encoders.b k = com.google.firebase.encoders.b.b("country");
        private static final com.google.firebase.encoders.b l = com.google.firebase.encoders.b.b("mccMnc");
        private static final com.google.firebase.encoders.b m = com.google.firebase.encoders.b.b("applicationBuild");

        private a() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.android.datatransport.cct.f.a aVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.h(f4478b, aVar.m());
            dVar.h(f4479c, aVar.j());
            dVar.h(f4480d, aVar.f());
            dVar.h(f4481e, aVar.d());
            dVar.h(f4482f, aVar.l());
            dVar.h(g, aVar.k());
            dVar.h(h, aVar.h());
            dVar.h(i, aVar.e());
            dVar.h(j, aVar.g());
            dVar.h(k, aVar.c());
            dVar.h(l, aVar.i());
            dVar.h(m, aVar.b());
        }
    }

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.f.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class C0169b implements com.google.firebase.encoders.c<j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0169b f4483a = new C0169b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4484b = com.google.firebase.encoders.b.b("logRequest");

        private C0169b() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(j jVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.h(f4484b, jVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class c implements com.google.firebase.encoders.c<k> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f4485a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4486b = com.google.firebase.encoders.b.b("clientType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4487c = com.google.firebase.encoders.b.b("androidClientInfo");

        private c() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(k kVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.h(f4486b, kVar.c());
            dVar.h(f4487c, kVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class d implements com.google.firebase.encoders.c<l> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f4488a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4489b = com.google.firebase.encoders.b.b("eventTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4490c = com.google.firebase.encoders.b.b("eventCode");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4491d = com.google.firebase.encoders.b.b("eventUptimeMs");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4492e = com.google.firebase.encoders.b.b("sourceExtension");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4493f = com.google.firebase.encoders.b.b("sourceExtensionJsonProto3");
        private static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.b("timezoneOffsetSeconds");
        private static final com.google.firebase.encoders.b h = com.google.firebase.encoders.b.b("networkConnectionInfo");

        private d() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(l lVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.c(f4489b, lVar.c());
            dVar.h(f4490c, lVar.b());
            dVar.c(f4491d, lVar.d());
            dVar.h(f4492e, lVar.f());
            dVar.h(f4493f, lVar.g());
            dVar.c(g, lVar.h());
            dVar.h(h, lVar.e());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class e implements com.google.firebase.encoders.c<m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f4494a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4495b = com.google.firebase.encoders.b.b("requestTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4496c = com.google.firebase.encoders.b.b("requestUptimeMs");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4497d = com.google.firebase.encoders.b.b("clientInfo");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4498e = com.google.firebase.encoders.b.b("logSource");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4499f = com.google.firebase.encoders.b.b("logSourceName");
        private static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.b("logEvent");
        private static final com.google.firebase.encoders.b h = com.google.firebase.encoders.b.b("qosTier");

        private e() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(m mVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.c(f4495b, mVar.g());
            dVar.c(f4496c, mVar.h());
            dVar.h(f4497d, mVar.b());
            dVar.h(f4498e, mVar.d());
            dVar.h(f4499f, mVar.e());
            dVar.h(g, mVar.c());
            dVar.h(h, mVar.f());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class f implements com.google.firebase.encoders.c<o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f4500a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4501b = com.google.firebase.encoders.b.b("networkType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4502c = com.google.firebase.encoders.b.b("mobileSubtype");

        private f() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(o oVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.h(f4501b, oVar.c());
            dVar.h(f4502c, oVar.b());
        }
    }

    private b() {
    }

    @Override // com.google.firebase.encoders.g.a
    public void a(com.google.firebase.encoders.g.b<?> bVar) {
        C0169b c0169b = C0169b.f4483a;
        bVar.a(j.class, c0169b);
        bVar.a(com.google.android.datatransport.cct.f.d.class, c0169b);
        e eVar = e.f4494a;
        bVar.a(m.class, eVar);
        bVar.a(g.class, eVar);
        c cVar = c.f4485a;
        bVar.a(k.class, cVar);
        bVar.a(com.google.android.datatransport.cct.f.e.class, cVar);
        a aVar = a.f4477a;
        bVar.a(com.google.android.datatransport.cct.f.a.class, aVar);
        bVar.a(com.google.android.datatransport.cct.f.c.class, aVar);
        d dVar = d.f4488a;
        bVar.a(l.class, dVar);
        bVar.a(com.google.android.datatransport.cct.f.f.class, dVar);
        f fVar = f.f4500a;
        bVar.a(o.class, fVar);
        bVar.a(i.class, fVar);
    }
}
