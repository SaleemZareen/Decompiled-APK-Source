package com.google.firebase.crashlytics.d.i;

import java.io.IOException;

/* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements com.google.firebase.encoders.g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.firebase.encoders.g.a f8243a = new a();

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.d.i.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class C0240a implements com.google.firebase.encoders.c<v.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0240a f8244a = new C0240a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8245b = com.google.firebase.encoders.b.b("key");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8246c = com.google.firebase.encoders.b.b("value");

        private C0240a() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v.b bVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.h(f8245b, bVar.b());
            dVar.h(f8246c, bVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class b implements com.google.firebase.encoders.c<v> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f8247a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8248b = com.google.firebase.encoders.b.b("sdkVersion");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8249c = com.google.firebase.encoders.b.b("gmpAppId");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8250d = com.google.firebase.encoders.b.b("platform");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8251e = com.google.firebase.encoders.b.b("installationUuid");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8252f = com.google.firebase.encoders.b.b("buildVersion");
        private static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.b("displayVersion");
        private static final com.google.firebase.encoders.b h = com.google.firebase.encoders.b.b("session");
        private static final com.google.firebase.encoders.b i = com.google.firebase.encoders.b.b("ndkPayload");

        private b() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v vVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.h(f8248b, vVar.i());
            dVar.h(f8249c, vVar.e());
            dVar.d(f8250d, vVar.h());
            dVar.h(f8251e, vVar.f());
            dVar.h(f8252f, vVar.c());
            dVar.h(g, vVar.d());
            dVar.h(h, vVar.j());
            dVar.h(i, vVar.g());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class c implements com.google.firebase.encoders.c<v.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f8253a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8254b = com.google.firebase.encoders.b.b("files");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8255c = com.google.firebase.encoders.b.b("orgId");

        private c() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v.c cVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.h(f8254b, cVar.b());
            dVar.h(f8255c, cVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class d implements com.google.firebase.encoders.c<v.c.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f8256a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8257b = com.google.firebase.encoders.b.b("filename");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8258c = com.google.firebase.encoders.b.b("contents");

        private d() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v.c.b bVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.h(f8257b, bVar.c());
            dVar.h(f8258c, bVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class e implements com.google.firebase.encoders.c<v.d.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f8259a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8260b = com.google.firebase.encoders.b.b("identifier");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8261c = com.google.firebase.encoders.b.b("version");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8262d = com.google.firebase.encoders.b.b("displayVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8263e = com.google.firebase.encoders.b.b("organization");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8264f = com.google.firebase.encoders.b.b("installationUuid");
        private static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.b("developmentPlatform");
        private static final com.google.firebase.encoders.b h = com.google.firebase.encoders.b.b("developmentPlatformVersion");

        private e() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v.d.a aVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.h(f8260b, aVar.e());
            dVar.h(f8261c, aVar.h());
            dVar.h(f8262d, aVar.d());
            dVar.h(f8263e, aVar.g());
            dVar.h(f8264f, aVar.f());
            dVar.h(g, aVar.b());
            dVar.h(h, aVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class f implements com.google.firebase.encoders.c<v.d.a.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f8265a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8266b = com.google.firebase.encoders.b.b("clsId");

        private f() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v.d.a.b bVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.h(f8266b, bVar.a());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class g implements com.google.firebase.encoders.c<v.d.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g f8267a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8268b = com.google.firebase.encoders.b.b("arch");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8269c = com.google.firebase.encoders.b.b("model");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8270d = com.google.firebase.encoders.b.b("cores");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8271e = com.google.firebase.encoders.b.b("ram");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8272f = com.google.firebase.encoders.b.b("diskSpace");
        private static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.b("simulator");
        private static final com.google.firebase.encoders.b h = com.google.firebase.encoders.b.b("state");
        private static final com.google.firebase.encoders.b i = com.google.firebase.encoders.b.b("manufacturer");
        private static final com.google.firebase.encoders.b j = com.google.firebase.encoders.b.b("modelClass");

        private g() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v.d.c cVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.d(f8268b, cVar.b());
            dVar.h(f8269c, cVar.f());
            dVar.d(f8270d, cVar.c());
            dVar.c(f8271e, cVar.h());
            dVar.c(f8272f, cVar.d());
            dVar.b(g, cVar.j());
            dVar.d(h, cVar.i());
            dVar.h(i, cVar.e());
            dVar.h(j, cVar.g());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class h implements com.google.firebase.encoders.c<v.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final h f8273a = new h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8274b = com.google.firebase.encoders.b.b("generator");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8275c = com.google.firebase.encoders.b.b("identifier");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8276d = com.google.firebase.encoders.b.b("startedAt");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8277e = com.google.firebase.encoders.b.b("endedAt");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8278f = com.google.firebase.encoders.b.b("crashed");
        private static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.b("app");
        private static final com.google.firebase.encoders.b h = com.google.firebase.encoders.b.b("user");
        private static final com.google.firebase.encoders.b i = com.google.firebase.encoders.b.b("os");
        private static final com.google.firebase.encoders.b j = com.google.firebase.encoders.b.b("device");
        private static final com.google.firebase.encoders.b k = com.google.firebase.encoders.b.b("events");
        private static final com.google.firebase.encoders.b l = com.google.firebase.encoders.b.b("generatorType");

        private h() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v.d dVar, com.google.firebase.encoders.d dVar2) throws IOException {
            dVar2.h(f8274b, dVar.f());
            dVar2.h(f8275c, dVar.i());
            dVar2.c(f8276d, dVar.k());
            dVar2.h(f8277e, dVar.d());
            dVar2.b(f8278f, dVar.m());
            dVar2.h(g, dVar.b());
            dVar2.h(h, dVar.l());
            dVar2.h(i, dVar.j());
            dVar2.h(j, dVar.c());
            dVar2.h(k, dVar.e());
            dVar2.d(l, dVar.g());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class i implements com.google.firebase.encoders.c<v.d.AbstractC0243d.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final i f8279a = new i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8280b = com.google.firebase.encoders.b.b("execution");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8281c = com.google.firebase.encoders.b.b("customAttributes");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8282d = com.google.firebase.encoders.b.b("background");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8283e = com.google.firebase.encoders.b.b("uiOrientation");

        private i() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v.d.AbstractC0243d.a aVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.h(f8280b, aVar.d());
            dVar.h(f8281c, aVar.c());
            dVar.h(f8282d, aVar.b());
            dVar.d(f8283e, aVar.e());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class j implements com.google.firebase.encoders.c<v.d.AbstractC0243d.a.b.AbstractC0245a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f8284a = new j();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8285b = com.google.firebase.encoders.b.b("baseAddress");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8286c = com.google.firebase.encoders.b.b("size");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8287d = com.google.firebase.encoders.b.b("name");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8288e = com.google.firebase.encoders.b.b("uuid");

        private j() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v.d.AbstractC0243d.a.b.AbstractC0245a abstractC0245a, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.c(f8285b, abstractC0245a.b());
            dVar.c(f8286c, abstractC0245a.d());
            dVar.h(f8287d, abstractC0245a.c());
            dVar.h(f8288e, abstractC0245a.f());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class k implements com.google.firebase.encoders.c<v.d.AbstractC0243d.a.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final k f8289a = new k();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8290b = com.google.firebase.encoders.b.b("threads");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8291c = com.google.firebase.encoders.b.b("exception");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8292d = com.google.firebase.encoders.b.b("signal");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8293e = com.google.firebase.encoders.b.b("binaries");

        private k() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v.d.AbstractC0243d.a.b bVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.h(f8290b, bVar.e());
            dVar.h(f8291c, bVar.c());
            dVar.h(f8292d, bVar.d());
            dVar.h(f8293e, bVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class l implements com.google.firebase.encoders.c<v.d.AbstractC0243d.a.b.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final l f8294a = new l();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8295b = com.google.firebase.encoders.b.b("type");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8296c = com.google.firebase.encoders.b.b("reason");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8297d = com.google.firebase.encoders.b.b("frames");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8298e = com.google.firebase.encoders.b.b("causedBy");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8299f = com.google.firebase.encoders.b.b("overflowCount");

        private l() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v.d.AbstractC0243d.a.b.c cVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.h(f8295b, cVar.f());
            dVar.h(f8296c, cVar.e());
            dVar.h(f8297d, cVar.c());
            dVar.h(f8298e, cVar.b());
            dVar.d(f8299f, cVar.d());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class m implements com.google.firebase.encoders.c<v.d.AbstractC0243d.a.b.AbstractC0249d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final m f8300a = new m();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8301b = com.google.firebase.encoders.b.b("name");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8302c = com.google.firebase.encoders.b.b("code");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8303d = com.google.firebase.encoders.b.b("address");

        private m() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v.d.AbstractC0243d.a.b.AbstractC0249d abstractC0249d, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.h(f8301b, abstractC0249d.d());
            dVar.h(f8302c, abstractC0249d.c());
            dVar.c(f8303d, abstractC0249d.b());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class n implements com.google.firebase.encoders.c<v.d.AbstractC0243d.a.b.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final n f8304a = new n();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8305b = com.google.firebase.encoders.b.b("name");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8306c = com.google.firebase.encoders.b.b("importance");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8307d = com.google.firebase.encoders.b.b("frames");

        private n() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v.d.AbstractC0243d.a.b.e eVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.h(f8305b, eVar.d());
            dVar.d(f8306c, eVar.c());
            dVar.h(f8307d, eVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class o implements com.google.firebase.encoders.c<v.d.AbstractC0243d.a.b.e.AbstractC0252b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final o f8308a = new o();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8309b = com.google.firebase.encoders.b.b("pc");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8310c = com.google.firebase.encoders.b.b("symbol");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8311d = com.google.firebase.encoders.b.b("file");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8312e = com.google.firebase.encoders.b.b("offset");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8313f = com.google.firebase.encoders.b.b("importance");

        private o() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v.d.AbstractC0243d.a.b.e.AbstractC0252b abstractC0252b, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.c(f8309b, abstractC0252b.e());
            dVar.h(f8310c, abstractC0252b.f());
            dVar.h(f8311d, abstractC0252b.b());
            dVar.c(f8312e, abstractC0252b.d());
            dVar.d(f8313f, abstractC0252b.c());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class p implements com.google.firebase.encoders.c<v.d.AbstractC0243d.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final p f8314a = new p();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8315b = com.google.firebase.encoders.b.b("batteryLevel");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8316c = com.google.firebase.encoders.b.b("batteryVelocity");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8317d = com.google.firebase.encoders.b.b("proximityOn");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8318e = com.google.firebase.encoders.b.b("orientation");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8319f = com.google.firebase.encoders.b.b("ramUsed");
        private static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.b("diskUsed");

        private p() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v.d.AbstractC0243d.c cVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.h(f8315b, cVar.b());
            dVar.d(f8316c, cVar.c());
            dVar.b(f8317d, cVar.g());
            dVar.d(f8318e, cVar.e());
            dVar.c(f8319f, cVar.f());
            dVar.c(g, cVar.d());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class q implements com.google.firebase.encoders.c<v.d.AbstractC0243d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final q f8320a = new q();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8321b = com.google.firebase.encoders.b.b("timestamp");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8322c = com.google.firebase.encoders.b.b("type");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8323d = com.google.firebase.encoders.b.b("app");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8324e = com.google.firebase.encoders.b.b("device");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8325f = com.google.firebase.encoders.b.b("log");

        private q() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v.d.AbstractC0243d abstractC0243d, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.c(f8321b, abstractC0243d.e());
            dVar.h(f8322c, abstractC0243d.f());
            dVar.h(f8323d, abstractC0243d.b());
            dVar.h(f8324e, abstractC0243d.c());
            dVar.h(f8325f, abstractC0243d.d());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class r implements com.google.firebase.encoders.c<v.d.AbstractC0243d.AbstractC0254d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r f8326a = new r();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8327b = com.google.firebase.encoders.b.b("content");

        private r() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v.d.AbstractC0243d.AbstractC0254d abstractC0254d, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.h(f8327b, abstractC0254d.b());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class s implements com.google.firebase.encoders.c<v.d.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final s f8328a = new s();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8329b = com.google.firebase.encoders.b.b("platform");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8330c = com.google.firebase.encoders.b.b("version");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8331d = com.google.firebase.encoders.b.b("buildVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8332e = com.google.firebase.encoders.b.b("jailbroken");

        private s() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v.d.e eVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.d(f8329b, eVar.c());
            dVar.h(f8330c, eVar.d());
            dVar.h(f8331d, eVar.b());
            dVar.b(f8332e, eVar.e());
        }
    }

    /* JADX INFO: compiled from: AutoCrashlyticsReportEncoder.java */
    private static final class t implements com.google.firebase.encoders.c<v.d.f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final t f8333a = new t();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f8334b = com.google.firebase.encoders.b.b("identifier");

        private t() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v.d.f fVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.h(f8334b, fVar.b());
        }
    }

    private a() {
    }

    @Override // com.google.firebase.encoders.g.a
    public void a(com.google.firebase.encoders.g.b<?> bVar) {
        b bVar2 = b.f8247a;
        bVar.a(v.class, bVar2);
        bVar.a(com.google.firebase.crashlytics.d.i.b.class, bVar2);
        h hVar = h.f8273a;
        bVar.a(v.d.class, hVar);
        bVar.a(com.google.firebase.crashlytics.d.i.f.class, hVar);
        e eVar = e.f8259a;
        bVar.a(v.d.a.class, eVar);
        bVar.a(com.google.firebase.crashlytics.d.i.g.class, eVar);
        f fVar = f.f8265a;
        bVar.a(v.d.a.b.class, fVar);
        bVar.a(com.google.firebase.crashlytics.d.i.h.class, fVar);
        t tVar = t.f8333a;
        bVar.a(v.d.f.class, tVar);
        bVar.a(u.class, tVar);
        s sVar = s.f8328a;
        bVar.a(v.d.e.class, sVar);
        bVar.a(com.google.firebase.crashlytics.d.i.t.class, sVar);
        g gVar = g.f8267a;
        bVar.a(v.d.c.class, gVar);
        bVar.a(com.google.firebase.crashlytics.d.i.i.class, gVar);
        q qVar = q.f8320a;
        bVar.a(v.d.AbstractC0243d.class, qVar);
        bVar.a(com.google.firebase.crashlytics.d.i.j.class, qVar);
        i iVar = i.f8279a;
        bVar.a(v.d.AbstractC0243d.a.class, iVar);
        bVar.a(com.google.firebase.crashlytics.d.i.k.class, iVar);
        k kVar = k.f8289a;
        bVar.a(v.d.AbstractC0243d.a.b.class, kVar);
        bVar.a(com.google.firebase.crashlytics.d.i.l.class, kVar);
        n nVar = n.f8304a;
        bVar.a(v.d.AbstractC0243d.a.b.e.class, nVar);
        bVar.a(com.google.firebase.crashlytics.d.i.p.class, nVar);
        o oVar = o.f8308a;
        bVar.a(v.d.AbstractC0243d.a.b.e.AbstractC0252b.class, oVar);
        bVar.a(com.google.firebase.crashlytics.d.i.q.class, oVar);
        l lVar = l.f8294a;
        bVar.a(v.d.AbstractC0243d.a.b.c.class, lVar);
        bVar.a(com.google.firebase.crashlytics.d.i.n.class, lVar);
        m mVar = m.f8300a;
        bVar.a(v.d.AbstractC0243d.a.b.AbstractC0249d.class, mVar);
        bVar.a(com.google.firebase.crashlytics.d.i.o.class, mVar);
        j jVar = j.f8284a;
        bVar.a(v.d.AbstractC0243d.a.b.AbstractC0245a.class, jVar);
        bVar.a(com.google.firebase.crashlytics.d.i.m.class, jVar);
        C0240a c0240a = C0240a.f8244a;
        bVar.a(v.b.class, c0240a);
        bVar.a(com.google.firebase.crashlytics.d.i.c.class, c0240a);
        p pVar = p.f8314a;
        bVar.a(v.d.AbstractC0243d.c.class, pVar);
        bVar.a(com.google.firebase.crashlytics.d.i.r.class, pVar);
        r rVar = r.f8326a;
        bVar.a(v.d.AbstractC0243d.AbstractC0254d.class, rVar);
        bVar.a(com.google.firebase.crashlytics.d.i.s.class, rVar);
        c cVar = c.f8253a;
        bVar.a(v.c.class, cVar);
        bVar.a(com.google.firebase.crashlytics.d.i.d.class, cVar);
        d dVar = d.f8256a;
        bVar.a(v.c.b.class, dVar);
        bVar.a(com.google.firebase.crashlytics.d.i.e.class, dVar);
    }
}
