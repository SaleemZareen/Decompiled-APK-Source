package jxl;

import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import jxl.biff.formula.x;
import jxl.biff.n;

/* JADX INFO: compiled from: WorkbookSettings.java */
/* JADX INFO: loaded from: classes2.dex */
public final class j {
    private static jxl.common.b u = jxl.common.b.a(j.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11942e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11943f;
    private boolean g;
    private File h;
    private Locale i;
    private x j;
    private String k;
    private boolean q;
    private String s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11938a = 5242880;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11939b = 1048576;
    private HashMap n = new HashMap();
    private String l = n.f11870e.a();
    private String m = n.f11871f.a();
    private boolean o = false;
    private boolean p = false;
    private boolean r = false;
    private int t = 0;

    public j() {
        this.q = false;
        this.q = false;
        try {
            t(Boolean.getBoolean("jxl.nowarnings"));
            this.f11940c = Boolean.getBoolean("jxl.nodrawings");
            Boolean.getBoolean("jxl.nonames");
            this.f11941d = Boolean.getBoolean("jxl.nogc");
            this.f11942e = Boolean.getBoolean("jxl.norat");
            this.f11943f = Boolean.getBoolean("jxl.nomergedcellchecks");
            Boolean.getBoolean("jxl.noformulaadjust");
            Boolean.getBoolean("jxl.nopropertysets");
            Boolean.getBoolean("jxl.ignoreblanks");
            Boolean.getBoolean("jxl.nocellvalidation");
            Boolean.getBoolean("jxl.autofilter");
            this.g = Boolean.getBoolean("jxl.usetemporaryfileduringwrite");
            String property = System.getProperty("jxl.temporaryfileduringwritedirectory");
            if (property != null) {
                this.h = new File(property);
            }
            this.k = System.getProperty("file.encoding");
        } catch (SecurityException e2) {
            u.f("Error accessing system properties.", e2);
        }
        try {
            if (System.getProperty("jxl.lang") == null || System.getProperty("jxl.country") == null) {
                this.i = Locale.getDefault();
            } else {
                this.i = new Locale(System.getProperty("jxl.lang"), System.getProperty("jxl.country"));
            }
            if (System.getProperty("jxl.encoding") != null) {
                this.k = System.getProperty("jxl.encoding");
            }
        } catch (SecurityException e3) {
            u.f("Error accessing system properties.", e3);
            this.i = Locale.getDefault();
        }
    }

    public int a() {
        return this.f11939b;
    }

    public boolean b() {
        return this.f11940c;
    }

    public String c() {
        return this.k;
    }

    public boolean d() {
        return this.q;
    }

    public String e() {
        return this.l;
    }

    public String f() {
        return this.m;
    }

    public x g() {
        if (this.j == null) {
            x xVar = (x) this.n.get(this.i);
            this.j = xVar;
            if (xVar == null) {
                x xVar2 = new x(this.i);
                this.j = xVar2;
                this.n.put(this.i, xVar2);
            }
        }
        return this.j;
    }

    public boolean h() {
        return this.f11941d;
    }

    public int i() {
        return this.t;
    }

    public int j() {
        return this.f11938a;
    }

    public boolean k() {
        return this.f11943f;
    }

    public boolean l() {
        return this.f11942e;
    }

    public boolean m() {
        return this.o;
    }

    public boolean n() {
        return this.p;
    }

    public File o() {
        return this.h;
    }

    public boolean p() {
        return this.g;
    }

    public boolean q() {
        return this.r;
    }

    public String r() {
        return this.s;
    }

    public void s(Locale locale) {
        this.i = locale;
    }

    public void t(boolean z) {
        u.d(z);
    }
}
