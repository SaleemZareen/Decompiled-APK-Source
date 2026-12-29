package e;

import java.util.concurrent.TimeUnit;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: CacheControl.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f11426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f11427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f11429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f11430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f11431f;
    private final boolean g;
    private final int h;
    private final int i;
    private final boolean j;
    private final boolean k;
    private final boolean l;
    String m;

    /* JADX INFO: compiled from: CacheControl.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f11432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f11433b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f11434c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f11435d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f11436e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f11437f;
        boolean g;
        boolean h;

        public i a() {
            return new i(this);
        }

        public a b(int i, TimeUnit timeUnit) {
            if (i >= 0) {
                long seconds = timeUnit.toSeconds(i);
                this.f11435d = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxStale < 0: " + i);
        }

        public a c() {
            this.f11432a = true;
            return this;
        }

        public a d() {
            this.f11437f = true;
            return this;
        }
    }

    static {
        a aVar = new a();
        aVar.c();
        aVar.a();
        a aVar2 = new a();
        aVar2.d();
        aVar2.b(Integer.MAX_VALUE, TimeUnit.SECONDS);
        aVar2.a();
    }

    private i(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str) {
        this.f11426a = z;
        this.f11427b = z2;
        this.f11428c = i;
        this.f11429d = i2;
        this.f11430e = z3;
        this.f11431f = z4;
        this.g = z5;
        this.h = i3;
        this.i = i4;
        this.j = z6;
        this.k = z7;
        this.l = z8;
        this.m = str;
    }

    private String a() {
        StringBuilder sb = new StringBuilder();
        if (this.f11426a) {
            sb.append("no-cache, ");
        }
        if (this.f11427b) {
            sb.append("no-store, ");
        }
        if (this.f11428c != -1) {
            sb.append("max-age=");
            sb.append(this.f11428c);
            sb.append(", ");
        }
        if (this.f11429d != -1) {
            sb.append("s-maxage=");
            sb.append(this.f11429d);
            sb.append(", ");
        }
        if (this.f11430e) {
            sb.append("private, ");
        }
        if (this.f11431f) {
            sb.append("public, ");
        }
        if (this.g) {
            sb.append("must-revalidate, ");
        }
        if (this.h != -1) {
            sb.append("max-stale=");
            sb.append(this.h);
            sb.append(", ");
        }
        if (this.i != -1) {
            sb.append("min-fresh=");
            sb.append(this.i);
            sb.append(", ");
        }
        if (this.j) {
            sb.append("only-if-cached, ");
        }
        if (this.k) {
            sb.append("no-transform, ");
        }
        if (this.l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return BuildConfig.FLAVOR;
        }
        sb.delete(sb.length() - 2, sb.length());
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00da  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:53:0x0104  */
    /* JADX WARN: Code duplicated, block: B:55:0x010c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0112  */
    /* JADX WARN: Code duplicated, block: B:58:0x011b  */
    /* JADX WARN: Code duplicated, block: B:59:0x011e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0126  */
    /* JADX WARN: Code duplicated, block: B:62:0x0129  */
    /* JADX WARN: Code duplicated, block: B:64:0x0131  */
    /* JADX WARN: Code duplicated, block: B:87:0x0133 A[SYNTHETIC] */
    public static i k(y yVar) {
        int i;
        int iF;
        String strTrim;
        int iF2;
        String strTrim2;
        int iH = yVar.h();
        boolean z = true;
        String str = null;
        boolean z2 = false;
        boolean z3 = false;
        int iD = -1;
        int iD2 = -1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int iD3 = -1;
        int iD4 = -1;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        for (int i2 = 0; i2 < iH; i2++) {
            String strE = yVar.e(i2);
            String strI = yVar.i(i2);
            if (strE.equalsIgnoreCase("Cache-Control")) {
                if (str == null) {
                    str = strI;
                }
                for (i = 0; i < strI.length(); i = iF2) {
                    iF = e.m0.h.e.f(strI, i, "=,;");
                    strTrim = strI.substring(i, iF).trim();
                    if (iF != strI.length() || strI.charAt(iF) == ',' || strI.charAt(iF) == ';') {
                        iF2 = iF + 1;
                        strTrim2 = null;
                    } else {
                        int iG = e.m0.h.e.g(strI, iF + 1);
                        if (iG >= strI.length() || strI.charAt(iG) != '\"') {
                            iF2 = e.m0.h.e.f(strI, iG, ",;");
                            strTrim2 = strI.substring(iG, iF2).trim();
                        } else {
                            int i3 = iG + 1;
                            int iF3 = e.m0.h.e.f(strI, i3, "\"");
                            strTrim2 = strI.substring(i3, iF3);
                            iF2 = iF3 + 1;
                        }
                    }
                    if ("no-cache".equalsIgnoreCase(strTrim)) {
                        z2 = true;
                    } else if ("no-store".equalsIgnoreCase(strTrim)) {
                        z3 = true;
                    } else if ("max-age".equalsIgnoreCase(strTrim)) {
                        iD = e.m0.h.e.d(strTrim2, -1);
                    } else if ("s-maxage".equalsIgnoreCase(strTrim)) {
                        iD2 = e.m0.h.e.d(strTrim2, -1);
                    } else if ("private".equalsIgnoreCase(strTrim)) {
                        z4 = true;
                    } else if ("public".equalsIgnoreCase(strTrim)) {
                        z5 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(strTrim)) {
                        z6 = true;
                    } else if ("max-stale".equalsIgnoreCase(strTrim)) {
                        iD3 = e.m0.h.e.d(strTrim2, Integer.MAX_VALUE);
                    } else if ("min-fresh".equalsIgnoreCase(strTrim)) {
                        iD4 = e.m0.h.e.d(strTrim2, -1);
                    } else if ("only-if-cached".equalsIgnoreCase(strTrim)) {
                        z7 = true;
                    } else if ("no-transform".equalsIgnoreCase(strTrim)) {
                        z8 = true;
                    } else if ("immutable".equalsIgnoreCase(strTrim)) {
                        z9 = true;
                    }
                }
            } else {
                if (strE.equalsIgnoreCase("Pragma")) {
                }
            }
            z = false;
            while (i < strI.length()) {
                iF = e.m0.h.e.f(strI, i, "=,;");
                strTrim = strI.substring(i, iF).trim();
                if (iF != strI.length()) {
                    iF2 = iF + 1;
                    strTrim2 = null;
                } else {
                    iF2 = iF + 1;
                    strTrim2 = null;
                }
                if ("no-cache".equalsIgnoreCase(strTrim)) {
                    z2 = true;
                } else if ("no-store".equalsIgnoreCase(strTrim)) {
                    z3 = true;
                } else if ("max-age".equalsIgnoreCase(strTrim)) {
                    iD = e.m0.h.e.d(strTrim2, -1);
                } else if ("s-maxage".equalsIgnoreCase(strTrim)) {
                    iD2 = e.m0.h.e.d(strTrim2, -1);
                } else if ("private".equalsIgnoreCase(strTrim)) {
                    z4 = true;
                } else if ("public".equalsIgnoreCase(strTrim)) {
                    z5 = true;
                } else if ("must-revalidate".equalsIgnoreCase(strTrim)) {
                    z6 = true;
                } else if ("max-stale".equalsIgnoreCase(strTrim)) {
                    iD3 = e.m0.h.e.d(strTrim2, Integer.MAX_VALUE);
                } else if ("min-fresh".equalsIgnoreCase(strTrim)) {
                    iD4 = e.m0.h.e.d(strTrim2, -1);
                } else if ("only-if-cached".equalsIgnoreCase(strTrim)) {
                    z7 = true;
                } else if ("no-transform".equalsIgnoreCase(strTrim)) {
                    z8 = true;
                } else if ("immutable".equalsIgnoreCase(strTrim)) {
                    z9 = true;
                }
            }
        }
        return new i(z2, z3, iD, iD2, z4, z5, z6, iD3, iD4, z7, z8, z9, !z ? null : str);
    }

    public boolean b() {
        return this.f11430e;
    }

    public boolean c() {
        return this.f11431f;
    }

    public int d() {
        return this.f11428c;
    }

    public int e() {
        return this.h;
    }

    public int f() {
        return this.i;
    }

    public boolean g() {
        return this.g;
    }

    public boolean h() {
        return this.f11426a;
    }

    public boolean i() {
        return this.f11427b;
    }

    public boolean j() {
        return this.j;
    }

    public String toString() {
        String str = this.m;
        if (str != null) {
            return str;
        }
        String strA = a();
        this.m = strA;
        return strA;
    }

    i(a aVar) {
        this.f11426a = aVar.f11432a;
        this.f11427b = aVar.f11433b;
        this.f11428c = aVar.f11434c;
        this.f11429d = -1;
        this.f11430e = false;
        this.f11431f = false;
        this.g = false;
        this.h = aVar.f11435d;
        this.i = aVar.f11436e;
        this.j = aVar.f11437f;
        this.k = aVar.g;
        this.l = aVar.h;
    }
}
