package retrofit2;

import e.b0;
import e.c0;
import e.g0;
import e.h0;
import e.y;
import e.z;
import java.io.IOException;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: RequestBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
final class q {
    private static final char[] l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final Pattern m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f12911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f12912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private z.a f12913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g0.a f12914e = new g0.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y.a f12915f;
    private b0 g;
    private final boolean h;
    private c0.a i;
    private e.w.a j;
    private h0 k;

    /* JADX INFO: compiled from: RequestBuilder.java */
    private static class a extends h0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h0 f12916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b0 f12917b;

        a(h0 h0Var, b0 b0Var) {
            this.f12916a = h0Var;
            this.f12917b = b0Var;
        }

        @Override // e.h0
        public long a() throws IOException {
            return this.f12916a.a();
        }

        @Override // e.h0
        public b0 b() {
            return this.f12917b;
        }

        @Override // e.h0
        public void h(f.d dVar) throws IOException {
            this.f12916a.h(dVar);
        }
    }

    q(String str, z zVar, String str2, y yVar, b0 b0Var, boolean z, boolean z2, boolean z3) {
        this.f12910a = str;
        this.f12911b = zVar;
        this.f12912c = str2;
        this.g = b0Var;
        this.h = z;
        if (yVar != null) {
            this.f12915f = yVar.f();
        } else {
            this.f12915f = new y.a();
        }
        if (z2) {
            this.j = new e.w.a();
        } else if (z3) {
            c0.a aVar = new c0.a();
            this.i = aVar;
            aVar.d(c0.f11381f);
        }
    }

    private static String i(String str, boolean z) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z && (iCodePointAt == 47 || iCodePointAt == 37))) {
                f.c cVar = new f.c();
                cVar.v0(str, 0, iCharCount);
                j(cVar, str, iCharCount, length, z);
                return cVar.y();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str;
    }

    private static void j(f.c cVar, String str, int i, int i2, boolean z) {
        f.c cVar2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    if (cVar2 == null) {
                        cVar2 = new f.c();
                    }
                    cVar2.z0(iCodePointAt);
                    while (!cVar2.x0()) {
                        int i3 = cVar2.readByte() & 255;
                        cVar.g0(37);
                        char[] cArr = l;
                        cVar.g0(cArr[(i3 >> 4) & 15]);
                        cVar.g0(cArr[i3 & 15]);
                    }
                } else {
                    cVar.z0(iCodePointAt);
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    void a(String str, String str2, boolean z) {
        if (z) {
            this.j.b(str, str2);
        } else {
            this.j.a(str, str2);
        }
    }

    void b(String str, String str2) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            this.f12915f.a(str, str2);
            return;
        }
        try {
            this.g = b0.b(str2);
        } catch (IllegalArgumentException e2) {
            throw new IllegalArgumentException("Malformed content type: " + str2, e2);
        }
    }

    void c(y yVar) {
        this.f12915f.b(yVar);
    }

    void d(y yVar, h0 h0Var) {
        this.i.a(yVar, h0Var);
    }

    void e(c0.b bVar) {
        this.i.b(bVar);
    }

    void f(String str, String str2, boolean z) {
        if (this.f12912c == null) {
            throw new AssertionError();
        }
        String strI = i(str2, z);
        String strReplace = this.f12912c.replace("{" + str + "}", strI);
        if (!m.matcher(strReplace).matches()) {
            this.f12912c = strReplace;
            return;
        }
        throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
    }

    void g(String str, String str2, boolean z) {
        String str3 = this.f12912c;
        if (str3 != null) {
            z.a aVarQ = this.f12911b.q(str3);
            this.f12913d = aVarQ;
            if (aVarQ == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f12911b + ", Relative: " + this.f12912c);
            }
            this.f12912c = null;
        }
        if (z) {
            this.f12913d.a(str, str2);
        } else {
            this.f12913d.b(str, str2);
        }
    }

    <T> void h(Class<T> cls, T t) {
        this.f12914e.f(cls, t);
    }

    g0.a k() {
        z zVarD;
        z.a aVar = this.f12913d;
        if (aVar != null) {
            zVarD = aVar.c();
        } else {
            zVarD = this.f12911b.D(this.f12912c);
            if (zVarD == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f12911b + ", Relative: " + this.f12912c);
            }
        }
        h0 aVar2 = this.k;
        if (aVar2 == null) {
            e.w.a aVar3 = this.j;
            if (aVar3 != null) {
                aVar2 = aVar3.c();
            } else {
                c0.a aVar4 = this.i;
                if (aVar4 != null) {
                    aVar2 = aVar4.c();
                } else if (this.h) {
                    aVar2 = h0.d(null, new byte[0]);
                }
            }
        }
        b0 b0Var = this.g;
        if (b0Var != null) {
            if (aVar2 != null) {
                aVar2 = new a(aVar2, b0Var);
            } else {
                this.f12915f.a("Content-Type", b0Var.toString());
            }
        }
        g0.a aVar5 = this.f12914e;
        aVar5.g(zVarD);
        aVar5.c(this.f12915f.e());
        aVar5.d(this.f12910a, aVar2);
        return aVar5;
    }

    void l(h0 h0Var) {
        this.k = h0Var;
    }

    void m(Object obj) {
        this.f12912c = obj.toString();
    }
}
