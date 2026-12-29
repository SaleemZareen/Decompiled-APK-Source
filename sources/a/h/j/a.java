package a.h.j;

import android.text.SpannableStringBuilder;
import java.util.Locale;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: BidiFormatter.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final d f383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f385f;
    static final a g;
    static final a h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f388c;

    /* JADX INFO: renamed from: a.h.j.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BidiFormatter.java */
    public static final class C0010a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f390b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f391c;

        public C0010a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean z) {
            return z ? a.h : a.g;
        }

        private void c(boolean z) {
            this.f389a = z;
            this.f391c = a.f383d;
            this.f390b = 2;
        }

        public a a() {
            return (this.f390b == 2 && this.f391c == a.f383d) ? b(this.f389a) : new a(this.f389a, this.f390b, this.f391c);
        }
    }

    /* JADX INFO: compiled from: BidiFormatter.java */
    private static class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f392f = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f394b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f395c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f396d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private char f397e;

        static {
            for (int i = 0; i < 1792; i++) {
                f392f[i] = Character.getDirectionality(i);
            }
        }

        b(CharSequence charSequence, boolean z) {
            this.f393a = charSequence;
            this.f394b = z;
            this.f395c = charSequence.length();
        }

        private static byte c(char c2) {
            return c2 < 1792 ? f392f[c2] : Character.getDirectionality(c2);
        }

        private byte f() {
            char cCharAt;
            int i = this.f396d;
            do {
                int i2 = this.f396d;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f393a;
                int i3 = i2 - 1;
                this.f396d = i3;
                cCharAt = charSequence.charAt(i3);
                this.f397e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f396d = i;
            this.f397e = ';';
            return (byte) 13;
        }

        private byte g() {
            char cCharAt;
            do {
                int i = this.f396d;
                if (i >= this.f395c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f393a;
                this.f396d = i + 1;
                cCharAt = charSequence.charAt(i);
                this.f397e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char cCharAt;
            int i = this.f396d;
            while (true) {
                int i2 = this.f396d;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f393a;
                int i3 = i2 - 1;
                this.f396d = i3;
                char cCharAt2 = charSequence.charAt(i3);
                this.f397e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i4 = this.f396d;
                        if (i4 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.f393a;
                        int i5 = i4 - 1;
                        this.f396d = i5;
                        cCharAt = charSequence2.charAt(i5);
                        this.f397e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f396d = i;
            this.f397e = '>';
            return (byte) 13;
        }

        private byte i() {
            char cCharAt;
            int i = this.f396d;
            while (true) {
                int i2 = this.f396d;
                if (i2 >= this.f395c) {
                    this.f396d = i;
                    this.f397e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f393a;
                this.f396d = i2 + 1;
                char cCharAt2 = charSequence.charAt(i2);
                this.f397e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i3 = this.f396d;
                        if (i3 >= this.f395c) {
                            break;
                        }
                        CharSequence charSequence2 = this.f393a;
                        this.f396d = i3 + 1;
                        cCharAt = charSequence2.charAt(i3);
                        this.f397e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        byte a() {
            char cCharAt = this.f393a.charAt(this.f396d - 1);
            this.f397e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f393a, this.f396d);
                this.f396d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f396d--;
            byte bC = c(this.f397e);
            if (!this.f394b) {
                return bC;
            }
            char c2 = this.f397e;
            if (c2 == '>') {
                return h();
            }
            return c2 == ';' ? f() : bC;
        }

        byte b() {
            char cCharAt = this.f393a.charAt(this.f396d);
            this.f397e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f393a, this.f396d);
                this.f396d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f396d++;
            byte bC = c(this.f397e);
            if (!this.f394b) {
                return bC;
            }
            char c2 = this.f397e;
            if (c2 == '<') {
                return i();
            }
            return c2 == '&' ? g() : bC;
        }

        int d() {
            this.f396d = 0;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (this.f396d < this.f395c && i == 0) {
                byte b2 = b();
                if (b2 != 0) {
                    if (b2 == 1 || b2 == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (b2 != 9) {
                        switch (b2) {
                            case 14:
                            case 15:
                                i3++;
                                i2 = -1;
                                continue;
                            case 16:
                            case 17:
                                i3++;
                                i2 = 1;
                                continue;
                            case 18:
                                i3--;
                                i2 = 0;
                                continue;
                        }
                    }
                } else if (i3 == 0) {
                    return -1;
                }
                i = i3;
            }
            if (i == 0) {
                return 0;
            }
            if (i2 != 0) {
                return i2;
            }
            while (this.f396d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i == i3) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i == i3) {
                            return 1;
                        }
                        break;
                    case 18:
                        i3++;
                        continue;
                    default:
                        continue;
                }
                i3--;
            }
            return 0;
        }

        int e() {
            this.f396d = this.f395c;
            int i = 0;
            int i2 = 0;
            while (this.f396d > 0) {
                byte bA = a();
                if (bA == 0) {
                    if (i == 0) {
                        return -1;
                    }
                    if (i2 == 0) {
                        i2 = i;
                    }
                } else if (bA == 1 || bA == 2) {
                    if (i == 0) {
                        return 1;
                    }
                    if (i2 == 0) {
                        i2 = i;
                    }
                } else if (bA != 9) {
                    switch (bA) {
                        case 14:
                        case 15:
                            if (i2 == i) {
                                return -1;
                            }
                            i--;
                            break;
                        case 16:
                        case 17:
                            if (i2 == i) {
                                return 1;
                            }
                            i--;
                            break;
                        case 18:
                            i++;
                            break;
                        default:
                            if (i2 == 0) {
                                i2 = i;
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }

    static {
        d dVar = e.f411c;
        f383d = dVar;
        f384e = Character.toString((char) 8206);
        f385f = Character.toString((char) 8207);
        g = new a(false, 2, dVar);
        h = new a(true, 2, dVar);
    }

    a(boolean z, int i, d dVar) {
        this.f386a = z;
        this.f387b = i;
        this.f388c = dVar;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0010a().a();
    }

    static boolean e(Locale locale) {
        return f.b(locale) == 1;
    }

    private String f(CharSequence charSequence, d dVar) {
        boolean zA = dVar.a(charSequence, 0, charSequence.length());
        if (!this.f386a && (zA || b(charSequence) == 1)) {
            return f384e;
        }
        if (this.f386a) {
            return (!zA || b(charSequence) == -1) ? f385f : BuildConfig.FLAVOR;
        }
        return BuildConfig.FLAVOR;
    }

    private String g(CharSequence charSequence, d dVar) {
        boolean zA = dVar.a(charSequence, 0, charSequence.length());
        if (!this.f386a && (zA || a(charSequence) == 1)) {
            return f384e;
        }
        if (this.f386a) {
            return (!zA || a(charSequence) == -1) ? f385f : BuildConfig.FLAVOR;
        }
        return BuildConfig.FLAVOR;
    }

    public boolean d() {
        return (this.f387b & 2) != 0;
    }

    public CharSequence h(CharSequence charSequence) {
        return i(charSequence, this.f388c, true);
    }

    public CharSequence i(CharSequence charSequence, d dVar, boolean z) {
        if (charSequence == null) {
            return null;
        }
        boolean zA = dVar.a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (d() && z) {
            spannableStringBuilder.append((CharSequence) g(charSequence, zA ? e.f410b : e.f409a));
        }
        if (zA != this.f386a) {
            spannableStringBuilder.append(zA ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            spannableStringBuilder.append((CharSequence) f(charSequence, zA ? e.f410b : e.f409a));
        }
        return spannableStringBuilder;
    }

    public String j(String str) {
        return k(str, this.f388c, true);
    }

    public String k(String str, d dVar, boolean z) {
        if (str == null) {
            return null;
        }
        return i(str, dVar, z).toString();
    }
}
