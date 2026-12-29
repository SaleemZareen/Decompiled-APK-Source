package e.m0.h;

import e.i0;
import e.q;
import e.r;
import e.y;
import e.z;
import java.util.List;

/* JADX INFO: compiled from: HttpHeaders.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e {
    static {
        f.f.p("\"\\");
        f.f.p("\t ,=");
    }

    public static long a(y yVar) {
        return h(yVar.c("Content-Length"));
    }

    public static long b(i0 i0Var) {
        return a(i0Var.i());
    }

    public static boolean c(i0 i0Var) {
        if (i0Var.p().f().equals("HEAD")) {
            return false;
        }
        int iD = i0Var.d();
        return (((iD >= 100 && iD < 200) || iD == 204 || iD == 304) && b(i0Var) == -1 && !"chunked".equalsIgnoreCase(i0Var.g("Transfer-Encoding"))) ? false : true;
    }

    public static int d(String str, int i) {
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static void e(r rVar, z zVar, y yVar) {
        if (rVar == r.f11551a) {
            return;
        }
        List<q> listF = q.f(zVar, yVar);
        if (listF.isEmpty()) {
            return;
        }
        rVar.b(zVar, listF);
    }

    public static int f(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    public static int g(String str, int i) {
        char cCharAt;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\t')) {
            i++;
        }
        return i;
    }

    private static long h(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }
}
