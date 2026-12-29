package com.google.api.client.http;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: HttpRequest.java */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l f7778a;
    private i h;
    private final v i;
    private String j;
    private h k;
    private w n;
    private n o;
    private t p;
    private b.d.b.a.d.v q;
    private j r;

    @Deprecated
    private c s;
    private boolean w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m f7779b = new m();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m f7780c = new m();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7781d = 10;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7782e = 16384;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7783f = true;
    private boolean g = true;
    private int l = 20000;
    private int m = 20000;
    private boolean t = true;
    private boolean u = true;

    @Deprecated
    private boolean v = false;
    private b.d.b.a.d.z x = b.d.b.a.d.z.f2802a;

    p(v vVar, String str) {
        this.i = vVar;
        v(str);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0229 A[Catch: all -> 0x026e, TryCatch #4 {all -> 0x026e, blocks: (B:110:0x0223, B:112:0x0229, B:114:0x022d, B:117:0x0235, B:121:0x0247, B:123:0x024b, B:125:0x0255, B:128:0x0261, B:132:0x026a), top: B:170:0x0223 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x022d A[Catch: all -> 0x026e, TryCatch #4 {all -> 0x026e, blocks: (B:110:0x0223, B:112:0x0229, B:114:0x022d, B:117:0x0235, B:121:0x0247, B:123:0x024b, B:125:0x0255, B:128:0x0261, B:132:0x026a), top: B:170:0x0223 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0232  */
    /* JADX WARN: Code duplicated, block: B:117:0x0235 A[Catch: all -> 0x026e, TryCatch #4 {all -> 0x026e, blocks: (B:110:0x0223, B:112:0x0229, B:114:0x022d, B:117:0x0235, B:121:0x0247, B:123:0x024b, B:125:0x0255, B:128:0x0261, B:132:0x026a), top: B:170:0x0223 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0243  */
    /* JADX WARN: Code duplicated, block: B:120:0x0245  */
    /* JADX WARN: Code duplicated, block: B:132:0x026a A[Catch: all -> 0x026e, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x026e, blocks: (B:110:0x0223, B:112:0x0229, B:114:0x022d, B:117:0x0235, B:121:0x0247, B:123:0x024b, B:125:0x0255, B:128:0x0261, B:132:0x026a), top: B:170:0x0223 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0275 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x0277  */
    /* JADX WARN: Code duplicated, block: B:140:0x0279  */
    /* JADX WARN: Code duplicated, block: B:145:0x0281  */
    /* JADX WARN: Code duplicated, block: B:147:0x0285  */
    /* JADX WARN: Code duplicated, block: B:159:0x029f  */
    /* JADX WARN: Code duplicated, block: B:160:0x02a0 A[LOOP:0: B:10:0x0021->B:160:0x02a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:162:0x0261 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0223 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x027f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    /* JADX WARN: Code duplicated, block: B:33:0x009d  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:55:0x0108  */
    /* JADX WARN: Code duplicated, block: B:56:0x010d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0112  */
    /* JADX WARN: Code duplicated, block: B:61:0x0116  */
    /* JADX WARN: Code duplicated, block: B:63:0x0133  */
    /* JADX WARN: Code duplicated, block: B:64:0x0149  */
    /* JADX WARN: Code duplicated, block: B:66:0x014d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0168  */
    /* JADX WARN: Code duplicated, block: B:71:0x0183  */
    /* JADX WARN: Code duplicated, block: B:72:0x019d  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e5  */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00a3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x0133, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x014d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x0168, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x0183, please report this as an issue */
    public s a() throws IOException {
        StringBuilder sb;
        StringBuilder sb2;
        String strS;
        i iVar;
        boolean z;
        int i;
        b.d.b.a.d.a0 a0Var;
        boolean z2;
        s sVar;
        n nVar;
        w wVar;
        boolean zB;
        boolean z3;
        c cVar;
        long jC;
        t tVar;
        boolean z4;
        z zVarB;
        String strC;
        b.d.b.a.d.a0 tVar2;
        j jVar;
        String name;
        k kVar;
        long jA;
        b.d.b.a.d.a0 a0Var2;
        String str;
        String string;
        p pVar = this;
        b.d.b.a.d.x.a(pVar.f7781d >= 0);
        int i2 = pVar.f7781d;
        c cVar2 = pVar.s;
        if (cVar2 != null) {
            cVar2.a();
        }
        b.d.b.a.d.x.d(pVar.j);
        b.d.b.a.d.x.d(pVar.k);
        int i3 = i2;
        s sVar2 = null;
        while (true) {
            if (sVar2 != null) {
                sVar2.j();
            }
            l lVar = pVar.f7778a;
            if (lVar != null) {
                lVar.a(pVar);
            }
            String strK = pVar.k.k();
            y yVarB = pVar.i.b(pVar.j, strK);
            Logger logger = v.f7792a;
            boolean z5 = pVar.f7783f && logger.isLoggable(Level.CONFIG);
            try {
                try {
                    if (z5) {
                        sb = new StringBuilder();
                        sb.append("-------------- REQUEST  --------------");
                        String str2 = b.d.b.a.d.b0.f2752a;
                        sb.append(str2);
                        sb.append(pVar.j);
                        sb.append(' ');
                        sb.append(strK);
                        sb.append(str2);
                        if (pVar.g) {
                            sb2 = new StringBuilder("curl -v --compressed");
                            if (!pVar.j.equals("GET")) {
                                sb2.append(" -X ");
                                sb2.append(pVar.j);
                            }
                        }
                        strS = pVar.f7779b.s();
                        if (!pVar.w) {
                            if (strS == null) {
                                pVar.f7779b.Q("Google-HTTP-Java-Client/1.26.0 (gzip)");
                            } else {
                                pVar.f7779b.Q(strS + " Google-HTTP-Java-Client/1.26.0 (gzip)");
                            }
                        }
                        m.v(pVar.f7779b, sb, sb2, logger, yVarB);
                        if (!pVar.w) {
                            pVar.f7779b.Q(strS);
                        }
                        iVar = pVar.h;
                        if (iVar != null || iVar.e()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (iVar != null) {
                            strC = pVar.h.c();
                            if (z5) {
                                tVar2 = iVar;
                                tVar2 = new b.d.b.a.d.t(iVar, logger, Level.CONFIG, pVar.f7782e);
                            }
                            tVar2 = iVar;
                            jVar = pVar.r;
                            if (jVar == null) {
                                jA = pVar.h.d();
                                name = null;
                            } else {
                                name = jVar.getName();
                                kVar = new k(tVar2, pVar.r);
                                if (z) {
                                    jA = b.d.b.a.d.n.a(kVar);
                                } else {
                                    jA = -1;
                                }
                                a0Var2 = kVar;
                            }
                            if (z5) {
                                if (strC != null) {
                                    StringBuilder sb3 = new StringBuilder();
                                    i = i3;
                                    sb3.append("Content-Type: ");
                                    sb3.append(strC);
                                    string = sb3.toString();
                                    sb.append(string);
                                    sb.append(b.d.b.a.d.b0.f2752a);
                                    if (sb2 != null) {
                                        a0Var2 = tVar2;
                                        sb2.append(" -H '" + string + "'");
                                    }
                                } else {
                                    a0Var2 = tVar2;
                                    i = i3;
                                }
                                if (name != null) {
                                    str = "Content-Encoding: " + name;
                                    sb.append(str);
                                    sb.append(b.d.b.a.d.b0.f2752a);
                                    if (sb2 != null) {
                                        sb2.append(" -H '" + str + "'");
                                    }
                                }
                                if (jA >= 0) {
                                    sb.append("Content-Length: " + jA);
                                    sb.append(b.d.b.a.d.b0.f2752a);
                                }
                            } else {
                                i = i3;
                            }
                            if (sb2 != null) {
                                a0Var2 = tVar2;
                                sb2.append(" -d '@-'");
                            }
                            a0Var2 = tVar2;
                            yVarB.i(strC);
                            yVarB.g(name);
                            yVarB.h(jA);
                            yVarB.j(a0Var2);
                            a0Var = a0Var2;
                        } else {
                            i = i3;
                        }
                        if (z5) {
                            a0Var = iVar;
                            logger.config(sb.toString());
                            if (sb2 != null) {
                                sb2.append(" -- '");
                                sb2.append(strK.replaceAll("'", "'\"'\"'"));
                                sb2.append("'");
                                if (a0Var != null) {
                                    sb2.append(" << $$$");
                                }
                                logger.config(sb2.toString());
                            }
                        }
                        if (z || i <= 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        pVar = this;
                        yVarB.k(pVar.l, pVar.m);
                        zVarB = yVarB.b();
                        sVar = new s(pVar, zVarB);
                        e = null;
                        if (sVar == null) {
                            try {
                                if (sVar.k()) {
                                    if (sVar == null) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    z3 = z2 & z4;
                                } else {
                                    wVar = pVar.n;
                                    if (wVar != null) {
                                        zB = wVar.b(pVar, sVar, z2);
                                    } else {
                                        zB = false;
                                    }
                                    if (!zB) {
                                        if (!pVar.o(sVar.g(), sVar.e())) {
                                            zB = true;
                                        } else if (z2 && (cVar = pVar.s) != null && cVar.b(sVar.g())) {
                                            jC = pVar.s.c();
                                            if (jC != -1) {
                                                try {
                                                    pVar.x.a(jC);
                                                } catch (InterruptedException unused) {
                                                }
                                                zB = true;
                                            }
                                        }
                                    }
                                    z3 = z2 & zB;
                                    if (z3) {
                                        sVar.j();
                                    }
                                }
                            } catch (Throwable th) {
                                if (sVar != null) {
                                    sVar.a();
                                }
                                throw th;
                            }
                        } else {
                            if (sVar == null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z3 = z2 & z4;
                        }
                        i3 = i - 1;
                        if (!z3) {
                            if (sVar != null) {
                                throw e;
                            }
                            tVar = pVar.p;
                            if (tVar != null) {
                                tVar.a(sVar);
                            }
                            if (pVar.u || sVar.k()) {
                                return sVar;
                            }
                            try {
                                throw new HttpResponseException(sVar);
                            } catch (Throwable th2) {
                                sVar.a();
                                throw th2;
                            }
                        }
                        sVar2 = sVar;
                    } else {
                        sb = null;
                    }
                    sVar = new s(pVar, zVarB);
                    e = null;
                    if (sVar == null) {
                        if (sVar == null) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z3 = z2 & z4;
                    } else if (sVar.k()) {
                        wVar = pVar.n;
                        if (wVar != null) {
                            zB = wVar.b(pVar, sVar, z2);
                        } else {
                            zB = false;
                        }
                        if (!zB) {
                            if (!pVar.o(sVar.g(), sVar.e())) {
                                zB = true;
                            } else if (z2) {
                                jC = pVar.s.c();
                                if (jC != -1) {
                                    pVar.x.a(jC);
                                    zB = true;
                                }
                            }
                        }
                        z3 = z2 & zB;
                        if (z3) {
                            sVar.j();
                        }
                    } else {
                        if (sVar == null) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z3 = z2 & z4;
                    }
                    i3 = i - 1;
                    if (!z3) {
                        if (sVar != null) {
                            throw e;
                        }
                        tVar = pVar.p;
                        if (tVar != null) {
                            tVar.a(sVar);
                        }
                        if (pVar.u) {
                        }
                        return sVar;
                    }
                    sVar2 = sVar;
                } catch (Throwable th3) {
                    InputStream inputStreamB = zVarB.b();
                    if (inputStreamB != null) {
                        inputStreamB.close();
                    }
                    throw th3;
                }
                zVarB = yVarB.b();
            } catch (IOException e2) {
                e = e2;
                if (!pVar.v && ((nVar = pVar.o) == null || !nVar.a(pVar, z2))) {
                    throw e;
                }
                if (z5) {
                    logger.log(Level.WARNING, "exception thrown while executing request", (Throwable) e);
                }
                sVar = null;
            }
            sb2 = null;
            strS = pVar.f7779b.s();
            if (!pVar.w) {
                if (strS == null) {
                    pVar.f7779b.Q("Google-HTTP-Java-Client/1.26.0 (gzip)");
                } else {
                    pVar.f7779b.Q(strS + " Google-HTTP-Java-Client/1.26.0 (gzip)");
                }
            }
            m.v(pVar.f7779b, sb, sb2, logger, yVarB);
            if (!pVar.w) {
                pVar.f7779b.Q(strS);
            }
            iVar = pVar.h;
            if (iVar != null) {
                z = true;
            } else {
                z = true;
            }
            if (iVar != null) {
                strC = pVar.h.c();
                if (z5) {
                    tVar2 = iVar;
                    tVar2 = new b.d.b.a.d.t(iVar, logger, Level.CONFIG, pVar.f7782e);
                }
                tVar2 = iVar;
                jVar = pVar.r;
                if (jVar == null) {
                    jA = pVar.h.d();
                    name = null;
                } else {
                    name = jVar.getName();
                    kVar = new k(tVar2, pVar.r);
                    if (z) {
                        jA = b.d.b.a.d.n.a(kVar);
                    } else {
                        jA = -1;
                    }
                    a0Var2 = kVar;
                }
                if (z5) {
                    if (strC != null) {
                        StringBuilder sb4 = new StringBuilder();
                        i = i3;
                        sb4.append("Content-Type: ");
                        sb4.append(strC);
                        string = sb4.toString();
                        sb.append(string);
                        sb.append(b.d.b.a.d.b0.f2752a);
                        if (sb2 != null) {
                            a0Var2 = tVar2;
                            sb2.append(" -H '" + string + "'");
                        }
                    } else {
                        a0Var2 = tVar2;
                        i = i3;
                    }
                    if (name != null) {
                        str = "Content-Encoding: " + name;
                        sb.append(str);
                        sb.append(b.d.b.a.d.b0.f2752a);
                        if (sb2 != null) {
                            sb2.append(" -H '" + str + "'");
                        }
                    }
                    if (jA >= 0) {
                        sb.append("Content-Length: " + jA);
                        sb.append(b.d.b.a.d.b0.f2752a);
                    }
                } else {
                    i = i3;
                }
                if (sb2 != null) {
                    a0Var2 = tVar2;
                    sb2.append(" -d '@-'");
                }
                a0Var2 = tVar2;
                yVarB.i(strC);
                yVarB.g(name);
                yVarB.h(jA);
                yVarB.j(a0Var2);
                a0Var = a0Var2;
            } else {
                i = i3;
            }
            if (z5) {
                a0Var = iVar;
                logger.config(sb.toString());
                if (sb2 != null) {
                    sb2.append(" -- '");
                    sb2.append(strK.replaceAll("'", "'\"'\"'"));
                    sb2.append("'");
                    if (a0Var != null) {
                        sb2.append(" << $$$");
                    }
                    logger.config(sb2.toString());
                }
            }
            if (z) {
                z2 = false;
            } else {
                z2 = false;
            }
            pVar = this;
            yVarB.k(pVar.l, pVar.m);
        }
    }

    public i b() {
        return this.h;
    }

    public int c() {
        return this.f7782e;
    }

    public boolean d() {
        return this.t;
    }

    public m e() {
        return this.f7779b;
    }

    public n f() {
        return this.o;
    }

    public final b.d.b.a.d.v g() {
        return this.q;
    }

    public String h() {
        return this.j;
    }

    public m i() {
        return this.f7780c;
    }

    public t j() {
        return this.p;
    }

    public boolean k() {
        return this.u;
    }

    public v l() {
        return this.i;
    }

    public w m() {
        return this.n;
    }

    public h n() {
        return this.k;
    }

    public boolean o(int i, m mVar) {
        String strQ = mVar.q();
        if (!d() || !u.a(i) || strQ == null) {
            return false;
        }
        z(new h(this.k.v(strQ)));
        if (i == 303) {
            v("GET");
            q(null);
        }
        this.f7779b.B(null);
        this.f7779b.K(null);
        this.f7779b.N(null);
        this.f7779b.L(null);
        this.f7779b.P(null);
        this.f7779b.O(null);
        return true;
    }

    public boolean p() {
        return this.f7783f;
    }

    public p q(i iVar) {
        this.h = iVar;
        return this;
    }

    public p r(j jVar) {
        this.r = jVar;
        return this;
    }

    public p s(n nVar) {
        this.o = nVar;
        return this;
    }

    public p t(l lVar) {
        this.f7778a = lVar;
        return this;
    }

    public p u(b.d.b.a.d.v vVar) {
        this.q = vVar;
        return this;
    }

    public p v(String str) {
        b.d.b.a.d.x.a(str == null || o.i(str));
        this.j = str;
        return this;
    }

    public p w(t tVar) {
        this.p = tVar;
        return this;
    }

    public p x(boolean z) {
        this.u = z;
        return this;
    }

    public p y(w wVar) {
        this.n = wVar;
        return this;
    }

    public p z(h hVar) {
        b.d.b.a.d.x.d(hVar);
        this.k = hVar;
        return this;
    }
}
