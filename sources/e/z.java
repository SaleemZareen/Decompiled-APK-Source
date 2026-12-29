package e;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: HttpUrl.java */
/* JADX INFO: loaded from: classes2.dex */
public final class z {
    private static final char[] j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f11572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f11574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f11575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f11576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<String> f11577f;
    private final List<String> g;
    private final String h;
    private final String i;

    /* JADX INFO: compiled from: HttpUrl.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f11578a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f11581d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final List<String> f11583f;
        List<String> g;
        String h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f11579b = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f11580c = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f11582e = -1;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f11583f = arrayList;
            arrayList.add(BuildConfig.FLAVOR);
        }

        private static String d(String str, int i, int i2) {
            return e.m0.e.c(z.u(str, i, i2, false));
        }

        private boolean i(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        private boolean j(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private static int l(String str, int i, int i2) {
            try {
                int i3 = Integer.parseInt(z.a(str, i, i2, BuildConfig.FLAVOR, false, false, false, true, null));
                if (i3 <= 0 || i3 > 65535) {
                    return -1;
                }
                return i3;
            } catch (NumberFormatException unused) {
            }
        }

        private void n() {
            List<String> list = this.f11583f;
            if (!list.remove(list.size() - 1).isEmpty() || this.f11583f.isEmpty()) {
                this.f11583f.add(BuildConfig.FLAVOR);
            } else {
                List<String> list2 = this.f11583f;
                list2.set(list2.size() - 1, BuildConfig.FLAVOR);
            }
        }

        private static int p(String str, int i, int i2) {
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt == ':') {
                    return i;
                }
                if (cCharAt == '[') {
                    do {
                        i++;
                        if (i >= i2) {
                            break;
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        private void q(String str, int i, int i2, boolean z, boolean z2) {
            String strA = z.a(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true, null);
            if (i(strA)) {
                return;
            }
            if (j(strA)) {
                n();
                return;
            }
            List<String> list = this.f11583f;
            if (list.get(list.size() - 1).isEmpty()) {
                List<String> list2 = this.f11583f;
                list2.set(list2.size() - 1, strA);
            } else {
                this.f11583f.add(strA);
            }
            if (z) {
                this.f11583f.add(BuildConfig.FLAVOR);
            }
        }

        private void t(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f11583f.clear();
                this.f11583f.add(BuildConfig.FLAVOR);
                i++;
            } else {
                List<String> list = this.f11583f;
                list.set(list.size() - 1, BuildConfig.FLAVOR);
            }
            while (true) {
                int i3 = i;
                if (i3 >= i2) {
                    return;
                }
                i = e.m0.e.n(str, i3, i2, "/\\");
                boolean z = i < i2;
                q(str, i3, i, z, true);
                if (z) {
                    i++;
                }
            }
        }

        private static int v(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i);
            if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i);
                    if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        private static int w(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        public a a(String str, String str2) {
            Objects.requireNonNull(str, "encodedName == null");
            if (this.g == null) {
                this.g = new ArrayList();
            }
            this.g.add(z.b(str, " \"'<>#&=", true, false, true, true));
            this.g.add(str2 != null ? z.b(str2, " \"'<>#&=", true, false, true, true) : null);
            return this;
        }

        public a b(String str, String str2) {
            Objects.requireNonNull(str, "name == null");
            if (this.g == null) {
                this.g = new ArrayList();
            }
            this.g.add(z.b(str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true));
            this.g.add(str2 != null ? z.b(str2, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true) : null);
            return this;
        }

        public z c() {
            if (this.f11578a == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.f11581d != null) {
                return new z(this);
            }
            throw new IllegalStateException("host == null");
        }

        int e() {
            int i = this.f11582e;
            return i != -1 ? i : z.e(this.f11578a);
        }

        public a f(String str) {
            this.g = str != null ? z.B(z.b(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        public a g(String str) {
            this.h = str != null ? z.b(str, BuildConfig.FLAVOR, false, false, false, false) : null;
            return this;
        }

        public a h(String str) {
            Objects.requireNonNull(str, "host == null");
            String strD = d(str, 0, str.length());
            if (strD != null) {
                this.f11581d = strD;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + str);
        }

        a k(z zVar, String str) {
            int iN;
            int i;
            int iF = e.m0.e.F(str, 0, str.length());
            int iG = e.m0.e.G(str, iF, str.length());
            int iV = v(str, iF, iG);
            if (iV != -1) {
                if (str.regionMatches(true, iF, "https:", 0, 6)) {
                    this.f11578a = "https";
                    iF += 6;
                } else {
                    if (!str.regionMatches(true, iF, "http:", 0, 5)) {
                        throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, iV) + "'");
                    }
                    this.f11578a = "http";
                    iF += 5;
                }
            } else {
                if (zVar == null) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
                }
                this.f11578a = zVar.f11572a;
            }
            int iW = w(str, iF, iG);
            char c2 = '?';
            char c3 = '#';
            if (iW >= 2 || zVar == null || !zVar.f11572a.equals(this.f11578a)) {
                int i2 = iF + iW;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    iN = e.m0.e.n(str, i2, iG, "@/\\?#");
                    byte bCharAt = iN != iG ? str.charAt(iN) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c3 || bCharAt == 47 || bCharAt == 92 || bCharAt == c2) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (z) {
                            i = iN;
                            this.f11580c += "%40" + z.a(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        } else {
                            int iM = e.m0.e.m(str, i2, iN, ':');
                            i = iN;
                            String strA = z.a(str, i2, iM, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                strA = this.f11579b + "%40" + strA;
                            }
                            this.f11579b = strA;
                            if (iM != i) {
                                this.f11580c = z.a(str, iM + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        }
                        i2 = i + 1;
                    }
                    c2 = '?';
                    c3 = '#';
                }
                int iP = p(str, i2, iN);
                int i3 = iP + 1;
                if (i3 < iN) {
                    this.f11581d = d(str, i2, iP);
                    int iL = l(str, i3, iN);
                    this.f11582e = iL;
                    if (iL == -1) {
                        throw new IllegalArgumentException("Invalid URL port: \"" + str.substring(i3, iN) + '\"');
                    }
                } else {
                    this.f11581d = d(str, i2, iP);
                    this.f11582e = z.e(this.f11578a);
                }
                if (this.f11581d == null) {
                    throw new IllegalArgumentException("Invalid URL host: \"" + str.substring(i2, iP) + '\"');
                }
                iF = iN;
            } else {
                this.f11579b = zVar.k();
                this.f11580c = zVar.g();
                this.f11581d = zVar.f11575d;
                this.f11582e = zVar.f11576e;
                this.f11583f.clear();
                this.f11583f.addAll(zVar.i());
                if (iF == iG || str.charAt(iF) == '#') {
                    f(zVar.j());
                }
            }
            int iN2 = e.m0.e.n(str, iF, iG, "?#");
            t(str, iF, iN2);
            if (iN2 < iG && str.charAt(iN2) == '?') {
                int iM2 = e.m0.e.m(str, iN2, iG, '#');
                this.g = z.B(z.a(str, iN2 + 1, iM2, " \"'<>#", true, false, true, true, null));
                iN2 = iM2;
            }
            if (iN2 < iG && str.charAt(iN2) == '#') {
                this.h = z.a(str, 1 + iN2, iG, BuildConfig.FLAVOR, true, false, false, false, null);
            }
            return this;
        }

        public a m(String str) {
            Objects.requireNonNull(str, "password == null");
            this.f11580c = z.b(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }

        public a o(int i) {
            if (i > 0 && i <= 65535) {
                this.f11582e = i;
                return this;
            }
            throw new IllegalArgumentException("unexpected port: " + i);
        }

        public a r(String str) {
            this.g = str != null ? z.B(z.b(str, " \"'<>#", false, false, true, true)) : null;
            return this;
        }

        a s() {
            int size = this.f11583f.size();
            for (int i = 0; i < size; i++) {
                this.f11583f.set(i, z.b(this.f11583f.get(i), "[]", true, true, false, true));
            }
            List<String> list = this.g;
            if (list != null) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str = this.g.get(i2);
                    if (str != null) {
                        this.g.set(i2, z.b(str, "\\^`{|}", true, true, true, true));
                    }
                }
            }
            String str2 = this.h;
            if (str2 != null) {
                this.h = z.b(str2, " \"#<>\\^`{|}", true, true, false, false);
            }
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.f11578a;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (!this.f11579b.isEmpty() || !this.f11580c.isEmpty()) {
                sb.append(this.f11579b);
                if (!this.f11580c.isEmpty()) {
                    sb.append(':');
                    sb.append(this.f11580c);
                }
                sb.append('@');
            }
            String str2 = this.f11581d;
            if (str2 != null) {
                if (str2.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.f11581d);
                    sb.append(']');
                } else {
                    sb.append(this.f11581d);
                }
            }
            if (this.f11582e != -1 || this.f11578a != null) {
                int iE = e();
                String str3 = this.f11578a;
                if (str3 == null || iE != z.e(str3)) {
                    sb.append(':');
                    sb.append(iE);
                }
            }
            z.t(sb, this.f11583f);
            if (this.g != null) {
                sb.append('?');
                z.o(sb, this.g);
            }
            if (this.h != null) {
                sb.append('#');
                sb.append(this.h);
            }
            return sb.toString();
        }

        public a u(String str) {
            Objects.requireNonNull(str, "scheme == null");
            if (str.equalsIgnoreCase("http")) {
                this.f11578a = "http";
            } else {
                if (!str.equalsIgnoreCase("https")) {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
                this.f11578a = "https";
            }
            return this;
        }

        public a x(String str) {
            Objects.requireNonNull(str, "username == null");
            this.f11579b = z.b(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }
    }

    z(a aVar) {
        this.f11572a = aVar.f11578a;
        this.f11573b = v(aVar.f11579b, false);
        this.f11574c = v(aVar.f11580c, false);
        this.f11575d = aVar.f11581d;
        this.f11576e = aVar.e();
        this.f11577f = w(aVar.f11583f, false);
        List<String> list = aVar.g;
        this.g = list != null ? w(list, true) : null;
        String str = aVar.h;
        this.h = str != null ? v(str, false) : null;
        this.i = aVar.toString();
    }

    static List<String> B(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            }
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    static String a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || !z4)) {
                if (str2.indexOf(iCodePointAt) == -1 && ((iCodePointAt != 37 || (z && (!z2 || y(str, iCharCount, i2)))) && (iCodePointAt != 43 || !z3))) {
                    iCharCount += Character.charCount(iCodePointAt);
                }
            }
            f.c cVar = new f.c();
            cVar.v0(str, i, iCharCount);
            d(cVar, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
            return cVar.y();
        }
        return str.substring(i, i2);
    }

    static String b(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return a(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }

    static String c(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        return a(str, 0, str.length(), str2, z, z2, z3, z4, charset);
    }

    static void d(f.c cVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        f.c cVar2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z3) {
                    cVar.p0(z ? "+" : "%2B");
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z4) || str2.indexOf(iCodePointAt) != -1 || (iCodePointAt == 37 && (!z || (z2 && !y(str, i, i2)))))) {
                    if (cVar2 == null) {
                        cVar2 = new f.c();
                    }
                    if (charset == null || charset.equals(StandardCharsets.UTF_8)) {
                        cVar2.z0(iCodePointAt);
                    } else {
                        cVar2.n0(str, i, Character.charCount(iCodePointAt) + i, charset);
                    }
                    while (!cVar2.x0()) {
                        int i3 = cVar2.readByte() & 255;
                        cVar.g0(37);
                        char[] cArr = j;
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

    public static int e(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public static z l(String str) {
        a aVar = new a();
        aVar.k(null, str);
        return aVar.c();
    }

    static void o(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    public static z r(String str) {
        try {
            return l(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    static void t(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append(list.get(i));
        }
    }

    static String u(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                f.c cVar = new f.c();
                cVar.v0(str, i, i3);
                x(cVar, str, i3, i2, z);
                return cVar.y();
            }
        }
        return str.substring(i, i2);
    }

    static String v(String str, boolean z) {
        return u(str, 0, str.length(), z);
    }

    private List<String> w(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? v(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    static void x(f.c cVar, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (iCodePointAt == 37 && (i3 = i + 2) < i2) {
                int iJ = e.m0.e.j(str.charAt(i + 1));
                int iJ2 = e.m0.e.j(str.charAt(i3));
                if (iJ == -1 || iJ2 == -1) {
                    cVar.z0(iCodePointAt);
                } else {
                    cVar.g0((iJ << 4) + iJ2);
                    i = i3;
                }
            } else if (iCodePointAt == 43 && z) {
                cVar.g0(32);
            } else {
                cVar.z0(iCodePointAt);
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    static boolean y(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && e.m0.e.j(str.charAt(i + 1)) != -1 && e.m0.e.j(str.charAt(i3)) != -1;
    }

    public String A() {
        if (this.g == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        o(sb, this.g);
        return sb.toString();
    }

    public String C() {
        a aVarQ = q("/...");
        aVarQ.x(BuildConfig.FLAVOR);
        aVarQ.m(BuildConfig.FLAVOR);
        return aVarQ.c().toString();
    }

    public z D(String str) {
        a aVarQ = q(str);
        if (aVarQ != null) {
            return aVarQ.c();
        }
        return null;
    }

    public String E() {
        return this.f11572a;
    }

    public URI F() {
        a aVarP = p();
        aVarP.s();
        String string = aVarP.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e2) {
            try {
                return URI.create(string.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", BuildConfig.FLAVOR));
            } catch (Exception unused) {
                throw new RuntimeException(e2);
            }
        }
    }

    public URL G() {
        try {
            return new URL(this.i);
        } catch (MalformedURLException e2) {
            throw new RuntimeException(e2);
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof z) && ((z) obj).i.equals(this.i);
    }

    public String f() {
        if (this.h == null) {
            return null;
        }
        return this.i.substring(this.i.indexOf(35) + 1);
    }

    public String g() {
        if (this.f11574c.isEmpty()) {
            return BuildConfig.FLAVOR;
        }
        return this.i.substring(this.i.indexOf(58, this.f11572a.length() + 3) + 1, this.i.indexOf(64));
    }

    public String h() {
        int iIndexOf = this.i.indexOf(47, this.f11572a.length() + 3);
        String str = this.i;
        return this.i.substring(iIndexOf, e.m0.e.n(str, iIndexOf, str.length(), "?#"));
    }

    public int hashCode() {
        return this.i.hashCode();
    }

    public List<String> i() {
        int iIndexOf = this.i.indexOf(47, this.f11572a.length() + 3);
        String str = this.i;
        int iN = e.m0.e.n(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iN) {
            int i = iIndexOf + 1;
            int iM = e.m0.e.m(this.i, i, iN, '/');
            arrayList.add(this.i.substring(i, iM));
            iIndexOf = iM;
        }
        return arrayList;
    }

    public String j() {
        if (this.g == null) {
            return null;
        }
        int iIndexOf = this.i.indexOf(63) + 1;
        String str = this.i;
        return this.i.substring(iIndexOf, e.m0.e.m(str, iIndexOf, str.length(), '#'));
    }

    public String k() {
        if (this.f11573b.isEmpty()) {
            return BuildConfig.FLAVOR;
        }
        int length = this.f11572a.length() + 3;
        String str = this.i;
        return this.i.substring(length, e.m0.e.n(str, length, str.length(), ":@"));
    }

    public String m() {
        return this.f11575d;
    }

    public boolean n() {
        return this.f11572a.equals("https");
    }

    public a p() {
        a aVar = new a();
        aVar.f11578a = this.f11572a;
        aVar.f11579b = k();
        aVar.f11580c = g();
        aVar.f11581d = this.f11575d;
        aVar.f11582e = this.f11576e != e(this.f11572a) ? this.f11576e : -1;
        aVar.f11583f.clear();
        aVar.f11583f.addAll(i());
        aVar.f(j());
        aVar.h = f();
        return aVar;
    }

    public a q(String str) {
        try {
            a aVar = new a();
            aVar.k(this, str);
            return aVar;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public List<String> s() {
        return this.f11577f;
    }

    public String toString() {
        return this.i;
    }

    public int z() {
        return this.f11576e;
    }
}
