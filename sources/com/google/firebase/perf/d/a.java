package com.google.firebase.perf.d;

import android.content.Context;
import com.google.firebase.perf.internal.RemoteConfigManager;

/* JADX INFO: compiled from: ConfigResolver.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.perf.g.a f9346d = com.google.firebase.perf.g.a.e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile a f9347e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.firebase.perf.util.d f9348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RemoteConfigManager f9349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u f9350c;

    public a(RemoteConfigManager remoteConfigManager, com.google.firebase.perf.util.d dVar, u uVar) {
        this.f9349b = remoteConfigManager == null ? RemoteConfigManager.getInstance() : remoteConfigManager;
        this.f9348a = dVar == null ? new com.google.firebase.perf.util.d() : dVar;
        this.f9350c = uVar == null ? u.d() : uVar;
    }

    private boolean F(long j) {
        return j >= 0;
    }

    private boolean G(String str) {
        if (str.trim().isEmpty()) {
            return false;
        }
        for (String str2 : str.split(";")) {
            if (str2.trim().equals(com.google.firebase.perf.a.f9340b)) {
                return true;
            }
        }
        return false;
    }

    private boolean H(long j) {
        return j >= 0;
    }

    private boolean J(float f2) {
        return 0.0f <= f2 && f2 <= 1.0f;
    }

    private boolean K(long j) {
        return j > 0;
    }

    private boolean L(long j) {
        return j > 0;
    }

    private com.google.firebase.perf.util.e<Boolean> b(t<Boolean> tVar) {
        return this.f9350c.a(tVar.a());
    }

    private com.google.firebase.perf.util.e<Float> c(t<Float> tVar) {
        return this.f9350c.c(tVar.a());
    }

    private com.google.firebase.perf.util.e<Long> d(t<Long> tVar) {
        return this.f9350c.e(tVar.a());
    }

    private com.google.firebase.perf.util.e<String> e(t<String> tVar) {
        return this.f9350c.f(tVar.a());
    }

    public static synchronized a f() {
        if (f9347e == null) {
            f9347e = new a(null, null, null);
        }
        return f9347e;
    }

    private boolean i() {
        j jVarE = j.e();
        com.google.firebase.perf.util.e<Boolean> eVarS = s(jVarE);
        if (!eVarS.d()) {
            com.google.firebase.perf.util.e<Boolean> eVarB = b(jVarE);
            return eVarB.d() ? eVarB.c().booleanValue() : jVarE.d().booleanValue();
        }
        if (this.f9349b.isLastFetchFailed()) {
            return false;
        }
        this.f9350c.k(jVarE.a(), eVarS.c().booleanValue());
        return eVarS.c().booleanValue();
    }

    private boolean j() {
        i iVarE = i.e();
        com.google.firebase.perf.util.e<String> eVarV = v(iVarE);
        if (eVarV.d()) {
            this.f9350c.j(iVarE.a(), eVarV.c());
            return G(eVarV.c());
        }
        com.google.firebase.perf.util.e<String> eVarE = e(iVarE);
        return eVarE.d() ? G(eVarE.c()) : G(iVarE.d());
    }

    private com.google.firebase.perf.util.e<Boolean> l(t<Boolean> tVar) {
        return this.f9348a.b(tVar.b());
    }

    private com.google.firebase.perf.util.e<Float> m(t<Float> tVar) {
        return this.f9348a.c(tVar.b());
    }

    private com.google.firebase.perf.util.e<Long> n(t<Long> tVar) {
        return this.f9348a.e(tVar.b());
    }

    private com.google.firebase.perf.util.e<Boolean> s(t<Boolean> tVar) {
        return this.f9349b.getBoolean(tVar.c());
    }

    private com.google.firebase.perf.util.e<Float> t(t<Float> tVar) {
        return this.f9349b.getFloat(tVar.c());
    }

    private com.google.firebase.perf.util.e<Long> u(t<Long> tVar) {
        return this.f9349b.getLong(tVar.c());
    }

    private com.google.firebase.perf.util.e<String> v(t<String> tVar) {
        return this.f9349b.getString(tVar.c());
    }

    public long A() {
        o oVarE = o.e();
        com.google.firebase.perf.util.e<Long> eVarN = n(oVarE);
        if (eVarN.d() && H(eVarN.c().longValue())) {
            return eVarN.c().longValue();
        }
        com.google.firebase.perf.util.e<Long> eVarU = u(oVarE);
        if (eVarU.d() && H(eVarU.c().longValue())) {
            this.f9350c.i(oVarE.a(), eVarU.c().longValue());
            return eVarU.c().longValue();
        }
        com.google.firebase.perf.util.e<Long> eVarD = d(oVarE);
        return (eVarD.d() && H(eVarD.c().longValue())) ? eVarD.c().longValue() : oVarE.d().longValue();
    }

    public float B() {
        p pVarE = p.e();
        com.google.firebase.perf.util.e<Float> eVarM = m(pVarE);
        if (eVarM.d()) {
            float fFloatValue = eVarM.c().floatValue() / 100.0f;
            if (J(fFloatValue)) {
                return fFloatValue;
            }
        }
        com.google.firebase.perf.util.e<Float> eVarT = t(pVarE);
        if (eVarT.d() && J(eVarT.c().floatValue())) {
            this.f9350c.h(pVarE.a(), eVarT.c().floatValue());
            return eVarT.c().floatValue();
        }
        com.google.firebase.perf.util.e<Float> eVarC = c(pVarE);
        return (eVarC.d() && J(eVarC.c().floatValue())) ? eVarC.c().floatValue() : pVarE.d().floatValue();
    }

    public long C() {
        q qVarE = q.e();
        com.google.firebase.perf.util.e<Long> eVarU = u(qVarE);
        if (eVarU.d() && F(eVarU.c().longValue())) {
            this.f9350c.i(qVarE.a(), eVarU.c().longValue());
            return eVarU.c().longValue();
        }
        com.google.firebase.perf.util.e<Long> eVarD = d(qVarE);
        return (eVarD.d() && F(eVarD.c().longValue())) ? eVarD.c().longValue() : qVarE.d().longValue();
    }

    public long D() {
        r rVarE = r.e();
        com.google.firebase.perf.util.e<Long> eVarU = u(rVarE);
        if (eVarU.d() && F(eVarU.c().longValue())) {
            this.f9350c.i(rVarE.a(), eVarU.c().longValue());
            return eVarU.c().longValue();
        }
        com.google.firebase.perf.util.e<Long> eVarD = d(rVarE);
        return (eVarD.d() && F(eVarD.c().longValue())) ? eVarD.c().longValue() : rVarE.d().longValue();
    }

    public float E() {
        s sVarE = s.e();
        com.google.firebase.perf.util.e<Float> eVarT = t(sVarE);
        if (eVarT.d() && J(eVarT.c().floatValue())) {
            this.f9350c.h(sVarE.a(), eVarT.c().floatValue());
            return eVarT.c().floatValue();
        }
        com.google.firebase.perf.util.e<Float> eVarC = c(sVarE);
        return (eVarC.d() && J(eVarC.c().floatValue())) ? eVarC.c().floatValue() : sVarE.d().floatValue();
    }

    public boolean I() {
        Boolean boolH = h();
        return (boolH == null || boolH.booleanValue()) && k();
    }

    public void M(Context context) {
        f9346d.h(com.google.firebase.perf.util.i.b(context));
        this.f9350c.g(context);
    }

    public void N(Context context) {
        M(context.getApplicationContext());
    }

    public void O(com.google.firebase.perf.util.d dVar) {
        this.f9348a = dVar;
    }

    public String a() {
        String strF;
        d dVarE = d.e();
        if (com.google.firebase.perf.a.f9339a.booleanValue()) {
            return dVarE.d();
        }
        String strC = dVarE.c();
        long jLongValue = strC != null ? ((Long) this.f9349b.getRemoteConfigValueOrDefault(strC, -1L)).longValue() : -1L;
        String strA = dVarE.a();
        if (!d.g(jLongValue) || (strF = d.f(jLongValue)) == null) {
            com.google.firebase.perf.util.e<String> eVarE = e(dVarE);
            return eVarE.d() ? eVarE.c() : dVarE.d();
        }
        this.f9350c.j(strA, strF);
        return strF;
    }

    public Boolean g() {
        b bVarE = b.e();
        com.google.firebase.perf.util.e<Boolean> eVarL = l(bVarE);
        return eVarL.d() ? eVarL.c() : bVarE.d();
    }

    public Boolean h() {
        if (g().booleanValue()) {
            return Boolean.FALSE;
        }
        c cVarD = c.d();
        com.google.firebase.perf.util.e<Boolean> eVarB = b(cVarD);
        if (eVarB.d()) {
            return eVarB.c();
        }
        com.google.firebase.perf.util.e<Boolean> eVarL = l(cVarD);
        if (eVarL.d()) {
            return eVarL.c();
        }
        f9346d.a("CollectionEnabled metadata key unknown or value not found in manifest.");
        return null;
    }

    public boolean k() {
        return i() && !j();
    }

    public long o() {
        e eVarE = e.e();
        com.google.firebase.perf.util.e<Long> eVarU = u(eVarE);
        if (eVarU.d() && F(eVarU.c().longValue())) {
            this.f9350c.i(eVarE.a(), eVarU.c().longValue());
            return eVarU.c().longValue();
        }
        com.google.firebase.perf.util.e<Long> eVarD = d(eVarE);
        return (eVarD.d() && F(eVarD.c().longValue())) ? eVarD.c().longValue() : eVarE.d().longValue();
    }

    public long p() {
        f fVarE = f.e();
        com.google.firebase.perf.util.e<Long> eVarU = u(fVarE);
        if (eVarU.d() && F(eVarU.c().longValue())) {
            this.f9350c.i(fVarE.a(), eVarU.c().longValue());
            return eVarU.c().longValue();
        }
        com.google.firebase.perf.util.e<Long> eVarD = d(fVarE);
        return (eVarD.d() && F(eVarD.c().longValue())) ? eVarD.c().longValue() : fVarE.d().longValue();
    }

    public float q() {
        g gVarE = g.e();
        com.google.firebase.perf.util.e<Float> eVarT = t(gVarE);
        if (eVarT.d() && J(eVarT.c().floatValue())) {
            this.f9350c.h(gVarE.a(), eVarT.c().floatValue());
            return eVarT.c().floatValue();
        }
        com.google.firebase.perf.util.e<Float> eVarC = c(gVarE);
        return (eVarC.d() && J(eVarC.c().floatValue())) ? eVarC.c().floatValue() : gVarE.d().floatValue();
    }

    public long r() {
        h hVarE = h.e();
        com.google.firebase.perf.util.e<Long> eVarU = u(hVarE);
        if (eVarU.d() && L(eVarU.c().longValue())) {
            this.f9350c.i(hVarE.a(), eVarU.c().longValue());
            return eVarU.c().longValue();
        }
        com.google.firebase.perf.util.e<Long> eVarD = d(hVarE);
        return (eVarD.d() && L(eVarD.c().longValue())) ? eVarD.c().longValue() : hVarE.d().longValue();
    }

    public long w() {
        k kVarE = k.e();
        com.google.firebase.perf.util.e<Long> eVarN = n(kVarE);
        if (eVarN.d() && H(eVarN.c().longValue())) {
            return eVarN.c().longValue();
        }
        com.google.firebase.perf.util.e<Long> eVarU = u(kVarE);
        if (eVarU.d() && H(eVarU.c().longValue())) {
            this.f9350c.i(kVarE.a(), eVarU.c().longValue());
            return eVarU.c().longValue();
        }
        com.google.firebase.perf.util.e<Long> eVarD = d(kVarE);
        return (eVarD.d() && H(eVarD.c().longValue())) ? eVarD.c().longValue() : kVarE.d().longValue();
    }

    public long x() {
        l lVarE = l.e();
        com.google.firebase.perf.util.e<Long> eVarN = n(lVarE);
        if (eVarN.d() && H(eVarN.c().longValue())) {
            return eVarN.c().longValue();
        }
        com.google.firebase.perf.util.e<Long> eVarU = u(lVarE);
        if (eVarU.d() && H(eVarU.c().longValue())) {
            this.f9350c.i(lVarE.a(), eVarU.c().longValue());
            return eVarU.c().longValue();
        }
        com.google.firebase.perf.util.e<Long> eVarD = d(lVarE);
        return (eVarD.d() && H(eVarD.c().longValue())) ? eVarD.c().longValue() : lVarE.d().longValue();
    }

    public long y() {
        m mVarE = m.e();
        com.google.firebase.perf.util.e<Long> eVarN = n(mVarE);
        if (eVarN.d() && K(eVarN.c().longValue())) {
            return eVarN.c().longValue();
        }
        com.google.firebase.perf.util.e<Long> eVarU = u(mVarE);
        if (eVarU.d() && K(eVarU.c().longValue())) {
            this.f9350c.i(mVarE.a(), eVarU.c().longValue());
            return eVarU.c().longValue();
        }
        com.google.firebase.perf.util.e<Long> eVarD = d(mVarE);
        return (eVarD.d() && K(eVarD.c().longValue())) ? eVarD.c().longValue() : mVarE.d().longValue();
    }

    public long z() {
        n nVarE = n.e();
        com.google.firebase.perf.util.e<Long> eVarN = n(nVarE);
        if (eVarN.d() && H(eVarN.c().longValue())) {
            return eVarN.c().longValue();
        }
        com.google.firebase.perf.util.e<Long> eVarU = u(nVarE);
        if (eVarU.d() && H(eVarU.c().longValue())) {
            this.f9350c.i(nVarE.a(), eVarU.c().longValue());
            return eVarU.c().longValue();
        }
        com.google.firebase.perf.util.e<Long> eVarD = d(nVarE);
        return (eVarD.d() && H(eVarD.c().longValue())) ? eVarD.c().longValue() : nVarE.d().longValue();
    }
}
