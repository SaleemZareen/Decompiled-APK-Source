package e;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: compiled from: Cookie.java */
/* JADX INFO: loaded from: classes2.dex */
public final class q {
    private static final Pattern j = Pattern.compile("(\\d{2,4})[^\\d]*");
    private static final Pattern k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    private static final Pattern l = Pattern.compile("(\\d{1,2})[^\\d]*");
    private static final Pattern m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f11547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f11548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f11549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f11550f;
    private final boolean g;
    private final boolean h;
    private final boolean i;

    private q(String str, String str2, long j2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f11545a = str;
        this.f11546b = str2;
        this.f11547c = j2;
        this.f11548d = str3;
        this.f11549e = str4;
        this.f11550f = z;
        this.g = z2;
        this.i = z3;
        this.h = z4;
    }

    private static int a(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    private static boolean b(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !e.m0.e.L(str);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c0 A[PHI: r0
      0x00c0: PHI (r0v15 long) = (r0v2 long), (r0v5 long) binds: [B:42:0x00be, B:53:0x00e1] A[DONT_GENERATE, DONT_INLINE]] */
    static q d(long j2, z zVar, String str) {
        long j3;
        q qVar;
        String str2;
        String strSubstring;
        int length = str.length();
        char c2 = ';';
        int iM = e.m0.e.m(str, 0, length, ';');
        char c3 = '=';
        int iM2 = e.m0.e.m(str, 0, iM, '=');
        if (iM2 == iM) {
            return null;
        }
        String strK = e.m0.e.K(str, 0, iM2);
        if (strK.isEmpty() || e.m0.e.w(strK) != -1) {
            return null;
        }
        String strK2 = e.m0.e.K(str, iM2 + 1, iM);
        if (e.m0.e.w(strK2) != -1) {
            return null;
        }
        int i = iM + 1;
        String str3 = null;
        String strG = null;
        long jI = -1;
        long jH = 253402300799999L;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = true;
        boolean z4 = false;
        while (i < length) {
            int iM3 = e.m0.e.m(str, i, length, c2);
            int iM4 = e.m0.e.m(str, i, iM3, c3);
            String strK3 = e.m0.e.K(str, i, iM4);
            String strK4 = iM4 < iM3 ? e.m0.e.K(str, iM4 + 1, iM3) : BuildConfig.FLAVOR;
            if (strK3.equalsIgnoreCase("expires")) {
                try {
                    jH = h(strK4, 0, strK4.length());
                    z4 = true;
                } catch (NumberFormatException | IllegalArgumentException unused) {
                }
            } else if (strK3.equalsIgnoreCase("max-age")) {
                jI = i(strK4);
                z4 = true;
            } else if (strK3.equalsIgnoreCase("domain")) {
                strG = g(strK4);
                z3 = false;
            } else if (strK3.equalsIgnoreCase("path")) {
                str3 = strK4;
            } else if (strK3.equalsIgnoreCase("secure")) {
                z = true;
            } else if (strK3.equalsIgnoreCase("httponly")) {
                z2 = true;
            }
            i = iM3 + 1;
            c2 = ';';
            c3 = '=';
        }
        long j4 = Long.MIN_VALUE;
        if (jI == Long.MIN_VALUE) {
            j3 = j4;
        } else if (jI != -1) {
            j4 = j2 + (jI <= 9223372036854775L ? jI * 1000 : Long.MAX_VALUE);
            if (j4 < j2 || j4 > 253402300799999L) {
                j3 = 253402300799999L;
            } else {
                j3 = j4;
            }
        } else {
            j3 = jH;
        }
        String strM = zVar.m();
        if (strG == null) {
            str2 = strM;
            qVar = null;
        } else {
            if (!b(strM, strG)) {
                return null;
            }
            qVar = null;
            str2 = strG;
        }
        if (strM.length() != str2.length() && PublicSuffixDatabase.c().d(str2) == null) {
            return qVar;
        }
        if (str3 == null || !str3.startsWith("/")) {
            String strH = zVar.h();
            int iLastIndexOf = strH.lastIndexOf(47);
            strSubstring = iLastIndexOf != 0 ? strH.substring(0, iLastIndexOf) : "/";
        } else {
            strSubstring = str3;
        }
        return new q(strK, strK2, j3, str2, strSubstring, z, z2, z3, z4);
    }

    public static q e(z zVar, String str) {
        return d(System.currentTimeMillis(), zVar, str);
    }

    public static List<q> f(z zVar, y yVar) {
        List<String> listJ = yVar.j("Set-Cookie");
        int size = listJ.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            q qVarE = e(zVar, listJ.get(i));
            if (qVarE != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(qVarE);
            }
        }
        return arrayList != null ? Collections.unmodifiableList(arrayList) : Collections.emptyList();
    }

    private static String g(String str) {
        if (str.endsWith(".")) {
            throw new IllegalArgumentException();
        }
        if (str.startsWith(".")) {
            str = str.substring(1);
        }
        String strC = e.m0.e.c(str);
        if (strC != null) {
            return strC;
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0081  */
    private static long h(String str, int i, int i2) {
        int iA = a(str, i, i2, false);
        Matcher matcher = m.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int iIndexOf = -1;
        int i6 = -1;
        int i7 = -1;
        while (iA < i2) {
            int iA2 = a(str, iA + 1, i2, true);
            matcher.region(iA, iA2);
            if (i4 == -1 && matcher.usePattern(m).matches()) {
                i4 = Integer.parseInt(matcher.group(1));
                i6 = Integer.parseInt(matcher.group(2));
                i7 = Integer.parseInt(matcher.group(3));
            } else if (i5 == -1 && matcher.usePattern(l).matches()) {
                i5 = Integer.parseInt(matcher.group(1));
            } else if (iIndexOf == -1) {
                Pattern pattern = k;
                if (matcher.usePattern(pattern).matches()) {
                    iIndexOf = pattern.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
                } else if (i3 != -1 && matcher.usePattern(j).matches()) {
                    i3 = Integer.parseInt(matcher.group(1));
                }
            } else if (i3 != -1) {
            }
            iA = a(str, iA2 + 1, i2, false);
        }
        if (i3 >= 70 && i3 <= 99) {
            i3 += 1900;
        }
        if (i3 >= 0 && i3 <= 69) {
            i3 += 2000;
        }
        if (i3 < 1601) {
            throw new IllegalArgumentException();
        }
        if (iIndexOf == -1) {
            throw new IllegalArgumentException();
        }
        if (i5 < 1 || i5 > 31) {
            throw new IllegalArgumentException();
        }
        if (i4 < 0 || i4 > 23) {
            throw new IllegalArgumentException();
        }
        if (i6 < 0 || i6 > 59) {
            throw new IllegalArgumentException();
        }
        if (i7 < 0 || i7 > 59) {
            throw new IllegalArgumentException();
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(e.m0.e.h);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i3);
        gregorianCalendar.set(2, iIndexOf - 1);
        gregorianCalendar.set(5, i5);
        gregorianCalendar.set(11, i4);
        gregorianCalendar.set(12, i6);
        gregorianCalendar.set(13, i7);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    private static long i(String str) {
        try {
            long j2 = Long.parseLong(str);
            if (j2 <= 0) {
                return Long.MIN_VALUE;
            }
            return j2;
        } catch (NumberFormatException e2) {
            if (str.matches("-?\\d+")) {
                return str.startsWith("-") ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            throw e2;
        }
    }

    public String c() {
        return this.f11545a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return qVar.f11545a.equals(this.f11545a) && qVar.f11546b.equals(this.f11546b) && qVar.f11548d.equals(this.f11548d) && qVar.f11549e.equals(this.f11549e) && qVar.f11547c == this.f11547c && qVar.f11550f == this.f11550f && qVar.g == this.g && qVar.h == this.h && qVar.i == this.i;
    }

    public int hashCode() {
        int iHashCode = (((((((527 + this.f11545a.hashCode()) * 31) + this.f11546b.hashCode()) * 31) + this.f11548d.hashCode()) * 31) + this.f11549e.hashCode()) * 31;
        long j2 = this.f11547c;
        return ((((((((iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (!this.f11550f ? 1 : 0)) * 31) + (!this.g ? 1 : 0)) * 31) + (!this.h ? 1 : 0)) * 31) + (!this.i ? 1 : 0);
    }

    String j(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f11545a);
        sb.append('=');
        sb.append(this.f11546b);
        if (this.h) {
            if (this.f11547c == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(e.m0.h.d.a(new Date(this.f11547c)));
            }
        }
        if (!this.i) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.f11548d);
        }
        sb.append("; path=");
        sb.append(this.f11549e);
        if (this.f11550f) {
            sb.append("; secure");
        }
        if (this.g) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    public String k() {
        return this.f11546b;
    }

    public String toString() {
        return j(false);
    }
}
