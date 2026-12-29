package com.google.common.base;

import java.util.Arrays;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<java.lang.Character>] */
/* JADX INFO: compiled from: CharMatcher.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class a extends n {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final a f7804b = new a();

        private a() {
            super("CharMatcher.any()");
        }

        @Override // com.google.common.base.c
        public int f(CharSequence charSequence, int i) {
            int length = charSequence.length();
            com.google.common.base.k.l(i, length);
            if (i == length) {
                return -1;
            }
            return i;
        }

        @Override // com.google.common.base.c
        public boolean o(char c2) {
            return true;
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class b extends n {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final b f7805b = new b();

        b() {
            super("CharMatcher.ascii()");
        }

        @Override // com.google.common.base.c
        public boolean o(char c2) {
            return c2 <= 127;
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class C0230c extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f7806a = new C0230c();

        private C0230c() {
        }

        @Override // com.google.common.base.c
        public boolean o(char c2) {
            if (c2 != ' ' && c2 != 133 && c2 != 5760) {
                if (c2 == 8199) {
                    return false;
                }
                if (c2 != 8287 && c2 != 12288 && c2 != 8232 && c2 != 8233) {
                    switch (c2) {
                        case '\t':
                        case '\n':
                        case 11:
                        case '\f':
                        case '\r':
                            break;
                        default:
                            return c2 >= 8192 && c2 <= 8202;
                    }
                }
            }
            return true;
        }

        public String toString() {
            return "CharMatcher.breakingWhitespace()";
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class d extends p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final d f7807d = new d();

        private d() {
            super("CharMatcher.digit()", u(), t());
        }

        private static char[] t() {
            char[] cArr = new char[31];
            for (int i = 0; i < 31; i++) {
                cArr[i] = (char) ("0٠۰߀०০੦૦୦௦౦೦൦๐໐༠၀႐០᠐᥆᧐᭐᮰᱀᱐꘠꣐꤀꩐０".charAt(i) + '\t');
            }
            return cArr;
        }

        private static char[] u() {
            return "0٠۰߀०০੦૦୦௦౦೦൦๐໐༠၀႐០᠐᥆᧐᭐᮰᱀᱐꘠꣐꤀꩐０".toCharArray();
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    static abstract class e extends c {
        e() {
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class f extends p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final f f7808d = new f();

        private f() {
            super("CharMatcher.invisible()", "\u0000\u007f\u00ad\u0600\u061c\u06dd\u070f\u1680\u180e\u2000\u2028\u205f\u2066\u2067\u2068\u2069\u206a\u3000\ud800\ufeff\ufff9\ufffa".toCharArray(), "  \u00ad\u0604\u061c\u06dd\u070f\u1680\u180e\u200f \u2064\u2066\u2067\u2068\u2069\u206f\u3000\uf8ff\ufeff\ufff9\ufffb".toCharArray());
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class g extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f7809a;

        g(char c2) {
            this.f7809a = c2;
        }

        @Override // com.google.common.base.c
        public boolean o(char c2) {
            return c2 == this.f7809a;
        }

        public String toString() {
            return "CharMatcher.is('" + c.q(this.f7809a) + "')";
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class h extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final h f7810a = new h();

        private h() {
        }

        @Override // com.google.common.base.c
        public boolean o(char c2) {
            return Character.isDigit(c2);
        }

        public String toString() {
            return "CharMatcher.javaDigit()";
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class i extends n {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final i f7811b = new i();

        private i() {
            super("CharMatcher.javaIsoControl()");
        }

        @Override // com.google.common.base.c
        public boolean o(char c2) {
            return c2 <= 31 || (c2 >= 127 && c2 <= 159);
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class j extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f7812a = new j();

        private j() {
        }

        @Override // com.google.common.base.c
        public boolean o(char c2) {
            return Character.isLetter(c2);
        }

        public String toString() {
            return "CharMatcher.javaLetter()";
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class k extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final k f7813a = new k();

        private k() {
        }

        @Override // com.google.common.base.c
        public boolean o(char c2) {
            return Character.isLetterOrDigit(c2);
        }

        public String toString() {
            return "CharMatcher.javaLetterOrDigit()";
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class l extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final l f7814a = new l();

        private l() {
        }

        @Override // com.google.common.base.c
        public boolean o(char c2) {
            return Character.isLowerCase(c2);
        }

        public String toString() {
            return "CharMatcher.javaLowerCase()";
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class m extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final m f7815a = new m();

        private m() {
        }

        @Override // com.google.common.base.c
        public boolean o(char c2) {
            return Character.isUpperCase(c2);
        }

        public String toString() {
            return "CharMatcher.javaUpperCase()";
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    static abstract class n extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f7816a;

        n(String str) {
            com.google.common.base.k.i(str);
            this.f7816a = str;
        }

        public final String toString() {
            return this.f7816a;
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class o extends n {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final o f7817b = new o();

        private o() {
            super("CharMatcher.none()");
        }

        @Override // com.google.common.base.c
        public int f(CharSequence charSequence, int i) {
            com.google.common.base.k.l(i, charSequence.length());
            return -1;
        }

        @Override // com.google.common.base.c
        public boolean o(char c2) {
            return false;
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static class p extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f7818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char[] f7819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final char[] f7820c;

        p(String str, char[] cArr, char[] cArr2) {
            this.f7818a = str;
            this.f7819b = cArr;
            this.f7820c = cArr2;
            com.google.common.base.k.d(cArr.length == cArr2.length);
            int i = 0;
            while (i < cArr.length) {
                com.google.common.base.k.d(cArr[i] <= cArr2[i]);
                int i2 = i + 1;
                if (i2 < cArr.length) {
                    com.google.common.base.k.d(cArr2[i] < cArr[i2]);
                }
                i = i2;
            }
        }

        @Override // com.google.common.base.c
        public boolean o(char c2) {
            int iBinarySearch = Arrays.binarySearch(this.f7819b, c2);
            if (iBinarySearch >= 0) {
                return true;
            }
            int i = (iBinarySearch ^ (-1)) - 1;
            return i >= 0 && c2 <= this.f7820c[i];
        }

        public String toString() {
            return this.f7818a;
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class q extends p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final q f7821d = new q();

        private q() {
            super("CharMatcher.singleWidth()", "\u0000־א׳\u0600ݐ\u0e00Ḁ℀ﭐﹰ｡".toCharArray(), "ӹ־ת״ۿݿ\u0e7f₯℺﷿\ufeffￜ".toCharArray());
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    static final class r extends n {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final int f7822b = Integer.numberOfLeadingZeros(31);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final r f7823c = new r();

        r() {
            super("CharMatcher.whitespace()");
        }

        @Override // com.google.common.base.c
        public boolean o(char c2) {
            return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c2) >>> f7822b) == c2;
        }
    }

    static {
        s();
        d();
        c();
        e();
        i();
        k();
        l();
        n();
        m();
        j();
        g();
        r();
        b();
        p();
    }

    protected c() {
    }

    public static c b() {
        return a.f7804b;
    }

    public static c c() {
        return b.f7805b;
    }

    public static c d() {
        return C0230c.f7806a;
    }

    public static c e() {
        return d.f7807d;
    }

    public static c g() {
        return f.f7808d;
    }

    public static c h(char c2) {
        return new g(c2);
    }

    public static c i() {
        return h.f7810a;
    }

    public static c j() {
        return i.f7811b;
    }

    public static c k() {
        return j.f7812a;
    }

    public static c l() {
        return k.f7813a;
    }

    public static c m() {
        return l.f7814a;
    }

    public static c n() {
        return m.f7815a;
    }

    public static c p() {
        return o.f7817b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String q(char c2) {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i2 = 0; i2 < 4; i2++) {
            cArr[5 - i2] = "0123456789ABCDEF".charAt(c2 & 15);
            c2 = (char) (c2 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public static c r() {
        return q.f7821d;
    }

    public static c s() {
        return r.f7823c;
    }

    public int f(CharSequence charSequence, int i2) {
        int length = charSequence.length();
        com.google.common.base.k.l(i2, length);
        while (i2 < length) {
            if (o(charSequence.charAt(i2))) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public abstract boolean o(char c2);
}
