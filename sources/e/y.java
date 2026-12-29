package e;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: Headers.java */
/* JADX INFO: loaded from: classes2.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f11570a;

    /* JADX INFO: compiled from: Headers.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<String> f11571a = new ArrayList(20);

        public a a(String str, String str2) {
            y.a(str);
            y.b(str2, str);
            d(str, str2);
            return this;
        }

        public a b(y yVar) {
            int iH = yVar.h();
            for (int i = 0; i < iH; i++) {
                d(yVar.e(i), yVar.i(i));
            }
            return this;
        }

        a c(String str) {
            int iIndexOf = str.indexOf(":", 1);
            if (iIndexOf != -1) {
                d(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
                return this;
            }
            if (str.startsWith(":")) {
                d(BuildConfig.FLAVOR, str.substring(1));
                return this;
            }
            d(BuildConfig.FLAVOR, str);
            return this;
        }

        a d(String str, String str2) {
            this.f11571a.add(str);
            this.f11571a.add(str2.trim());
            return this;
        }

        public y e() {
            return new y(this);
        }

        public a f(String str) {
            int i = 0;
            while (i < this.f11571a.size()) {
                if (str.equalsIgnoreCase(this.f11571a.get(i))) {
                    this.f11571a.remove(i);
                    this.f11571a.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        public a g(String str, String str2) {
            y.a(str);
            y.b(str2, str);
            f(str);
            d(str, str2);
            return this;
        }
    }

    y(a aVar) {
        List<String> list = aVar.f11571a;
        this.f11570a = (String[]) list.toArray(new String[list.size()]);
    }

    static void a(String str) {
        Objects.requireNonNull(str, "name == null");
        if (str.isEmpty()) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= ' ' || cCharAt >= 127) {
                throw new IllegalArgumentException(e.m0.e.p("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
            }
        }
    }

    static void b(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("value for name " + str2 + " == null");
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ((cCharAt <= 31 && cCharAt != '\t') || cCharAt >= 127) {
                throw new IllegalArgumentException(e.m0.e.p("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str2, str));
            }
        }
    }

    private static String d(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    public static y g(String... strArr) {
        Objects.requireNonNull(strArr, "namesAndValues == null");
        if (strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr2 = (String[]) strArr.clone();
        for (int i = 0; i < strArr2.length; i++) {
            if (strArr2[i] == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i] = strArr2[i].trim();
        }
        for (int i2 = 0; i2 < strArr2.length; i2 += 2) {
            String str = strArr2[i2];
            String str2 = strArr2[i2 + 1];
            a(str);
            b(str2, str);
        }
        return new y(strArr2);
    }

    public String c(String str) {
        return d(this.f11570a, str);
    }

    public String e(int i) {
        return this.f11570a[i * 2];
    }

    public boolean equals(Object obj) {
        return (obj instanceof y) && Arrays.equals(((y) obj).f11570a, this.f11570a);
    }

    public a f() {
        a aVar = new a();
        Collections.addAll(aVar.f11571a, this.f11570a);
        return aVar;
    }

    public int h() {
        return this.f11570a.length / 2;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f11570a);
    }

    public String i(int i) {
        return this.f11570a[(i * 2) + 1];
    }

    public List<String> j(String str) {
        int iH = h();
        ArrayList arrayList = null;
        for (int i = 0; i < iH; i++) {
            if (str.equalsIgnoreCase(e(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(i(i));
            }
        }
        return arrayList != null ? Collections.unmodifiableList(arrayList) : Collections.emptyList();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int iH = h();
        for (int i = 0; i < iH; i++) {
            sb.append(e(i));
            sb.append(": ");
            sb.append(i(i));
            sb.append("\n");
        }
        return sb.toString();
    }

    private y(String[] strArr) {
        this.f11570a = strArr;
    }
}
