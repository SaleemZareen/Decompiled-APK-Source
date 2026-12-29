package com.google.api.client.http;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.GZIPInputStream;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: HttpResponse.java */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f7786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f7789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    z f7790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f7791f;
    private final String g;
    private final p h;
    private int i;
    private boolean j;
    private boolean k;

    s(p pVar, z zVar) throws IOException {
        StringBuilder sb;
        this.h = pVar;
        this.i = pVar.c();
        this.j = pVar.p();
        this.f7790e = zVar;
        this.f7787b = zVar.c();
        int i = zVar.i();
        boolean z = false;
        i = i < 0 ? 0 : i;
        this.f7791f = i;
        String strH = zVar.h();
        this.g = strH;
        Logger logger = v.f7792a;
        if (this.j && logger.isLoggable(Level.CONFIG)) {
            z = true;
        }
        if (z) {
            sb = new StringBuilder();
            sb.append("-------------- RESPONSE --------------");
            String str = b.d.b.a.d.b0.f2752a;
            sb.append(str);
            String strJ = zVar.j();
            if (strJ != null) {
                sb.append(strJ);
            } else {
                sb.append(i);
                if (strH != null) {
                    sb.append(' ');
                    sb.append(strH);
                }
            }
            sb.append(str);
        } else {
            sb = null;
        }
        pVar.i().k(zVar, z ? sb : null);
        String strD = zVar.d();
        strD = strD == null ? pVar.i().m() : strD;
        this.f7788c = strD;
        this.f7789d = strD != null ? new o(strD) : null;
        if (z) {
            logger.config(sb.toString());
        }
    }

    private boolean i() throws IOException {
        int iG = g();
        if (!f().h().equals("HEAD") && iG / 100 != 1 && iG != 204 && iG != 304) {
            return true;
        }
        j();
        return false;
    }

    public void a() throws IOException {
        j();
        this.f7790e.a();
    }

    public InputStream b() throws IOException {
        if (!this.k) {
            InputStream inputStreamB = this.f7790e.b();
            if (inputStreamB != null) {
                try {
                    String str = this.f7787b;
                    if (str != null && str.contains("gzip")) {
                        inputStreamB = new GZIPInputStream(inputStreamB);
                    }
                    Logger logger = v.f7792a;
                    if (this.j) {
                        Level level = Level.CONFIG;
                        if (logger.isLoggable(level)) {
                            inputStreamB = new b.d.b.a.d.r(inputStreamB, logger, level, this.i);
                        }
                    }
                    this.f7786a = inputStreamB;
                } catch (EOFException unused) {
                    inputStreamB.close();
                } catch (Throwable th) {
                    inputStreamB.close();
                    throw th;
                }
            }
            this.k = true;
        }
        return this.f7786a;
    }

    public Charset c() {
        o oVar = this.f7789d;
        return (oVar == null || oVar.e() == null) ? b.d.b.a.d.g.f2758b : this.f7789d.e();
    }

    public String d() {
        return this.f7788c;
    }

    public m e() {
        return this.h.i();
    }

    public p f() {
        return this.h;
    }

    public int g() {
        return this.f7791f;
    }

    public String h() {
        return this.g;
    }

    public void j() throws IOException {
        InputStream inputStreamB = b();
        if (inputStreamB != null) {
            inputStreamB.close();
        }
    }

    public boolean k() {
        return u.b(this.f7791f);
    }

    public <T> T l(Class<T> cls) throws IOException {
        if (i()) {
            return (T) this.h.g().a(b(), c(), cls);
        }
        return null;
    }

    public String m() throws IOException {
        InputStream inputStreamB = b();
        if (inputStreamB == null) {
            return BuildConfig.FLAVOR;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        b.d.b.a.d.n.b(inputStreamB, byteArrayOutputStream);
        return byteArrayOutputStream.toString(c().name());
    }
}
