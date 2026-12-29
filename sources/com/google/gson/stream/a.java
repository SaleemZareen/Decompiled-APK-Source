package com.google.gson.stream;

import com.google.gson.v.f;
import com.google.gson.v.n.e;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Objects;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: JsonReader.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements Closeable {
    private static final char[] u = ")]}'\n".toCharArray();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Reader f9628f;
    private boolean g = false;
    private final char[] h = new char[1024];
    private int i = 0;
    private int j = 0;
    private int k = 0;
    private int l = 0;
    int m = 0;
    private long n;
    private int o;
    private String p;
    private int[] q;
    private int r;
    private String[] s;
    private int[] t;

    /* JADX INFO: renamed from: com.google.gson.stream.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JsonReader.java */
    static class C0287a extends f {
        C0287a() {
        }

        @Override // com.google.gson.v.f
        public void a(a aVar) throws IOException {
            if (aVar instanceof e) {
                ((e) aVar).i0();
                return;
            }
            int iG = aVar.m;
            if (iG == 0) {
                iG = aVar.g();
            }
            if (iG == 13) {
                aVar.m = 9;
                return;
            }
            if (iG == 12) {
                aVar.m = 8;
                return;
            }
            if (iG == 14) {
                aVar.m = 10;
                return;
            }
            throw new IllegalStateException("Expected a name but was " + aVar.M() + aVar.p());
        }
    }

    static {
        f.f9654a = new C0287a();
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.q = iArr;
        this.r = 0;
        this.r = 0 + 1;
        iArr[0] = 6;
        this.s = new String[32];
        this.t = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f9628f = reader;
    }

    private int D(boolean z) throws IOException {
        char[] cArr = this.h;
        int i = this.i;
        int i2 = this.j;
        while (true) {
            if (i == i2) {
                this.i = i;
                if (!j(1)) {
                    if (!z) {
                        return -1;
                    }
                    throw new EOFException("End of input" + p());
                }
                i = this.i;
                i2 = this.j;
            }
            int i3 = i + 1;
            char c2 = cArr[i];
            if (c2 == '\n') {
                this.k++;
                this.l = i3;
            } else if (c2 != ' ' && c2 != '\r' && c2 != '\t') {
                if (c2 == '/') {
                    this.i = i3;
                    if (i3 == i2) {
                        this.i = i3 - 1;
                        boolean zJ = j(2);
                        this.i++;
                        if (!zJ) {
                            return c2;
                        }
                    }
                    d();
                    int i4 = this.i;
                    char c3 = cArr[i4];
                    if (c3 == '*') {
                        this.i = i4 + 1;
                        if (!V("*/")) {
                            c0("Unterminated comment");
                            throw null;
                        }
                        i = this.i + 2;
                        i2 = this.j;
                    } else {
                        if (c3 != '/') {
                            return c2;
                        }
                        this.i = i4 + 1;
                        W();
                        i = this.i;
                        i2 = this.j;
                    }
                } else {
                    if (c2 != '#') {
                        this.i = i3;
                        return c2;
                    }
                    this.i = i3;
                    d();
                    W();
                    i = this.i;
                    i2 = this.j;
                }
            }
            i = i3;
        }
    }

    private String F(char c2) throws IOException {
        int i;
        char[] cArr = this.h;
        StringBuilder sb = null;
        do {
            int i2 = this.i;
            int i3 = this.j;
            while (true) {
                int i4 = i3;
                i = i2;
                while (true) {
                    if (i2 < i4) {
                        int i5 = i2 + 1;
                        char c3 = cArr[i2];
                        if (c3 == c2) {
                            this.i = i5;
                            int i6 = (i5 - i) - 1;
                            if (sb == null) {
                                return new String(cArr, i, i6);
                            }
                            sb.append(cArr, i, i6);
                            return sb.toString();
                        }
                        if (c3 == '\\') {
                            this.i = i5;
                            int i7 = (i5 - i) - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max((i7 + 1) * 2, 16));
                            }
                            sb.append(cArr, i, i7);
                            sb.append(R());
                            i2 = this.i;
                            i3 = this.j;
                        } else {
                            if (c3 == '\n') {
                                this.k++;
                                this.l = i5;
                            }
                            i2 = i5;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i2 - i) * 2, 16));
            }
            sb.append(cArr, i, i2 - i);
            this.i = i2;
        } while (j(1));
        c0("Unterminated string");
        throw null;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    private String K() throws IOException {
        String string;
        int i = 0;
        StringBuilder sb = null;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.i;
                if (i3 + i2 < this.j) {
                    char c2 = this.h[i3 + i2];
                    if (c2 != '\t' && c2 != '\n' && c2 != '\f' && c2 != '\r' && c2 != ' ') {
                        if (c2 != '#') {
                            if (c2 != ',') {
                                if (c2 != '/' && c2 != '=') {
                                    if (c2 != '{' && c2 != '}' && c2 != ':') {
                                        if (c2 != ';') {
                                            switch (c2) {
                                                case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 91 */:
                                                case R.styleable.AppCompatTheme_searchViewStyle /* 93 */:
                                                    break;
                                                case R.styleable.AppCompatTheme_ratingBarStyleSmall /* 92 */:
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        d();
                    }
                    i = i2;
                } else if (i2 >= this.h.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(this.h, this.i, i2);
                    this.i += i2;
                    if (!j(1)) {
                    }
                } else if (!j(i2 + 1)) {
                    i = i2;
                }
                if (sb == null) {
                    string = new String(this.h, this.i, i);
                } else {
                    sb.append(this.h, this.i, i);
                    string = sb.toString();
                }
                this.i += i;
                return string;
            }
        }
    }

    private int N() throws IOException {
        int i;
        String str;
        String str2;
        char c2 = this.h[this.i];
        if (c2 == 't' || c2 == 'T') {
            i = 5;
            str = "true";
            str2 = "TRUE";
        } else if (c2 == 'f' || c2 == 'F') {
            i = 6;
            str = "false";
            str2 = "FALSE";
        } else {
            if (c2 != 'n' && c2 != 'N') {
                return 0;
            }
            i = 7;
            str = "null";
            str2 = "NULL";
        }
        int length = str.length();
        for (int i2 = 1; i2 < length; i2++) {
            if (this.i + i2 >= this.j && !j(i2 + 1)) {
                return 0;
            }
            char c3 = this.h[this.i + i2];
            if (c3 != str.charAt(i2) && c3 != str2.charAt(i2)) {
                return 0;
            }
        }
        if ((this.i + length < this.j || j(length + 1)) && o(this.h[this.i + length])) {
            return 0;
        }
        this.i += length;
        this.m = i;
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:92:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:94:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:99:0x00f2  */
    private int P() throws IOException {
        char c2;
        char[] cArr = this.h;
        int i = this.i;
        int i2 = this.j;
        int i3 = 0;
        int i4 = 0;
        char c3 = 0;
        boolean z = true;
        long j = 0;
        boolean z2 = false;
        while (true) {
            if (i + i4 != i2) {
                c2 = cArr[i + i4];
                if (c2 != '+') {
                    if (c2 != 'E' || c2 == 'e') {
                        i3 = 0;
                        if (c3 == 2 && c3 != 4) {
                            return 0;
                        }
                        c3 = 5;
                    } else if (c2 == '-') {
                        i3 = 0;
                        if (c3 == 0) {
                            c3 = 1;
                            z2 = true;
                        } else if (c3 != 5) {
                            return 0;
                        }
                    } else if (c2 == '.') {
                        i3 = 0;
                        if (c3 != 2) {
                            return 0;
                        }
                        c3 = 3;
                    } else {
                        if (c2 < '0' || c2 > '9') {
                            if (!o(c2)) {
                                break;
                            }
                            return 0;
                        }
                        if (c3 == 1 || c3 == 0) {
                            j = -(c2 - '0');
                            i3 = 0;
                            c3 = 2;
                        } else {
                            if (c3 == 2) {
                                if (j == 0) {
                                    return 0;
                                }
                                long j2 = (10 * j) - ((long) (c2 - '0'));
                                z &= j > -922337203685477580L || (j == -922337203685477580L && j2 < j);
                                j = j2;
                            } else if (c3 == 3) {
                                i3 = 0;
                                c3 = 4;
                            } else if (c3 == 5 || c3 == 6) {
                                i3 = 0;
                                c3 = 7;
                            }
                            i3 = 0;
                        }
                    }
                    i4++;
                } else {
                    i3 = 0;
                    if (c3 != 5) {
                        return 0;
                    }
                }
                c3 = 6;
                i4++;
            } else {
                if (i4 == cArr.length) {
                    return i3;
                }
                if (!j(i4 + 1)) {
                    break;
                }
                i = this.i;
                i2 = this.j;
                c2 = cArr[i + i4];
                if (c2 != '+') {
                    if (c2 != 'E') {
                        i3 = 0;
                        if (c3 == 2) {
                        }
                        c3 = 5;
                    } else {
                        i3 = 0;
                        if (c3 == 2) {
                        }
                        c3 = 5;
                    }
                    i4++;
                } else {
                    i3 = 0;
                    if (c3 != 5) {
                        return 0;
                    }
                }
                c3 = 6;
                i4++;
            }
        }
        if (c3 == 2 && z && ((j != Long.MIN_VALUE || z2) && (j != 0 || !z2))) {
            if (!z2) {
                j = -j;
            }
            this.n = j;
            this.i += i4;
            this.m = 15;
            return 15;
        }
        if (c3 != 2 && c3 != 4 && c3 != 7) {
            return 0;
        }
        this.o = i4;
        this.m = 16;
        return 16;
    }

    private void Q(int i) {
        int i2 = this.r;
        int[] iArr = this.q;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            int[] iArr3 = new int[i2 * 2];
            String[] strArr = new String[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.t, 0, iArr3, 0, this.r);
            System.arraycopy(this.s, 0, strArr, 0, this.r);
            this.q = iArr2;
            this.t = iArr3;
            this.s = strArr;
        }
        int[] iArr4 = this.q;
        int i3 = this.r;
        this.r = i3 + 1;
        iArr4[i3] = i;
    }

    private char R() throws IOException {
        int i;
        int i2;
        if (this.i == this.j && !j(1)) {
            c0("Unterminated escape sequence");
            throw null;
        }
        char[] cArr = this.h;
        int i3 = this.i;
        int i4 = i3 + 1;
        this.i = i4;
        char c2 = cArr[i3];
        if (c2 == '\n') {
            this.k++;
            this.l = i4;
        } else if (c2 != '\"' && c2 != '\'' && c2 != '/' && c2 != '\\') {
            if (c2 == 'b') {
                return '\b';
            }
            if (c2 == 'f') {
                return '\f';
            }
            if (c2 == 'n') {
                return '\n';
            }
            if (c2 == 'r') {
                return '\r';
            }
            if (c2 == 't') {
                return '\t';
            }
            if (c2 != 'u') {
                c0("Invalid escape sequence");
                throw null;
            }
            if (i4 + 4 > this.j && !j(4)) {
                c0("Unterminated escape sequence");
                throw null;
            }
            char c3 = 0;
            int i5 = this.i;
            int i6 = i5 + 4;
            while (i5 < i6) {
                char c4 = this.h[i5];
                char c5 = (char) (c3 << 4);
                if (c4 < '0' || c4 > '9') {
                    if (c4 >= 'a' && c4 <= 'f') {
                        i = c4 - 'a';
                    } else {
                        if (c4 < 'A' || c4 > 'F') {
                            throw new NumberFormatException("\\u" + new String(this.h, this.i, 4));
                        }
                        i = c4 - 'A';
                    }
                    i2 = i + 10;
                } else {
                    i2 = c4 - '0';
                }
                c3 = (char) (c5 + i2);
                i5++;
            }
            this.i += 4;
            return c3;
        }
        return c2;
    }

    private void T(char c2) throws IOException {
        char[] cArr = this.h;
        do {
            int i = this.i;
            int i2 = this.j;
            while (i < i2) {
                int i3 = i + 1;
                char c3 = cArr[i];
                if (c3 == c2) {
                    this.i = i3;
                    return;
                }
                if (c3 == '\\') {
                    this.i = i3;
                    R();
                    i = this.i;
                    i2 = this.j;
                } else {
                    if (c3 == '\n') {
                        this.k++;
                        this.l = i3;
                    }
                    i = i3;
                }
            }
            this.i = i;
        } while (j(1));
        c0("Unterminated string");
        throw null;
    }

    private boolean V(String str) throws IOException {
        int length = str.length();
        while (true) {
            if (this.i + length > this.j && !j(length)) {
                return false;
            }
            char[] cArr = this.h;
            int i = this.i;
            if (cArr[i] != '\n') {
                for (int i2 = 0; i2 < length; i2++) {
                    if (this.h[this.i + i2] == str.charAt(i2)) {
                    }
                }
                return true;
            }
            this.k++;
            this.l = i + 1;
            this.i++;
        }
    }

    private void W() throws IOException {
        char c2;
        do {
            if (this.i >= this.j && !j(1)) {
                return;
            }
            char[] cArr = this.h;
            int i = this.i;
            int i2 = i + 1;
            this.i = i2;
            c2 = cArr[i];
            if (c2 == '\n') {
                this.k++;
                this.l = i2;
                return;
            }
        } while (c2 != '\r');
    }

    private void a0() throws IOException {
        do {
            int i = 0;
            while (true) {
                int i2 = this.i;
                if (i2 + i < this.j) {
                    char c2 = this.h[i2 + i];
                    if (c2 != '\t' && c2 != '\n' && c2 != '\f' && c2 != '\r' && c2 != ' ') {
                        if (c2 != '#') {
                            if (c2 != ',') {
                                if (c2 != '/' && c2 != '=') {
                                    if (c2 != '{' && c2 != '}' && c2 != ':') {
                                        if (c2 != ';') {
                                            switch (c2) {
                                                case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 91 */:
                                                case R.styleable.AppCompatTheme_searchViewStyle /* 93 */:
                                                    break;
                                                case R.styleable.AppCompatTheme_ratingBarStyleSmall /* 92 */:
                                                    break;
                                                default:
                                                    i++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        d();
                    }
                    this.i += i;
                    return;
                }
                this.i = i2 + i;
            }
        } while (j(1));
    }

    private IOException c0(String str) throws IOException {
        throw new MalformedJsonException(str + p());
    }

    private void d() throws IOException {
        if (this.g) {
            return;
        }
        c0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    private void f() throws IOException {
        D(true);
        int i = this.i - 1;
        this.i = i;
        char[] cArr = u;
        if (i + cArr.length > this.j && !j(cArr.length)) {
            return;
        }
        int i2 = 0;
        while (true) {
            char[] cArr2 = u;
            if (i2 >= cArr2.length) {
                this.i += cArr2.length;
                return;
            } else if (this.h[this.i + i2] != cArr2[i2]) {
                return;
            } else {
                i2++;
            }
        }
    }

    private boolean j(int i) throws IOException {
        int i2;
        int i3;
        char[] cArr = this.h;
        int i4 = this.l;
        int i5 = this.i;
        this.l = i4 - i5;
        int i6 = this.j;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.j = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.j = 0;
        }
        this.i = 0;
        do {
            Reader reader = this.f9628f;
            int i8 = this.j;
            int i9 = reader.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.j + i9;
            this.j = i2;
            if (this.k == 0 && (i3 = this.l) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.i++;
                this.l = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    private boolean o(char c2) throws IOException {
        if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
            return false;
        }
        if (c2 != '#') {
            if (c2 == ',') {
                return false;
            }
            if (c2 != '/' && c2 != '=') {
                if (c2 == '{' || c2 == '}' || c2 == ':') {
                    return false;
                }
                if (c2 != ';') {
                    switch (c2) {
                        case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 91 */:
                        case R.styleable.AppCompatTheme_searchViewStyle /* 93 */:
                            return false;
                        case R.styleable.AppCompatTheme_ratingBarStyleSmall /* 92 */:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        d();
        return false;
    }

    public void E() throws IOException {
        int iG = this.m;
        if (iG == 0) {
            iG = g();
        }
        if (iG == 7) {
            this.m = 0;
            int[] iArr = this.t;
            int i = this.r - 1;
            iArr[i] = iArr[i] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + M() + p());
    }

    public String I() throws IOException {
        String str;
        int iG = this.m;
        if (iG == 0) {
            iG = g();
        }
        if (iG == 10) {
            str = K();
        } else if (iG == 8) {
            str = F('\'');
        } else if (iG == 9) {
            str = F('\"');
        } else if (iG == 11) {
            str = this.p;
            this.p = null;
        } else if (iG == 15) {
            str = Long.toString(this.n);
        } else {
            if (iG != 16) {
                throw new IllegalStateException("Expected a string but was " + M() + p());
            }
            str = new String(this.h, this.i, this.o);
            this.i += this.o;
        }
        this.m = 0;
        int[] iArr = this.t;
        int i = this.r - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    public b M() throws IOException {
        int iG = this.m;
        if (iG == 0) {
            iG = g();
        }
        switch (iG) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case 5:
            case 6:
                return b.BOOLEAN;
            case 7:
                return b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case 16:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final void S(boolean z) {
        this.g = z;
    }

    public void a() throws IOException {
        int iG = this.m;
        if (iG == 0) {
            iG = g();
        }
        if (iG == 3) {
            Q(1);
            this.t[this.r - 1] = 0;
            this.m = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + M() + p());
        }
    }

    public void b() throws IOException {
        int iG = this.m;
        if (iG == 0) {
            iG = g();
        }
        if (iG == 1) {
            Q(3);
            this.m = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + M() + p());
        }
    }

    public void b0() throws IOException {
        int i = 0;
        do {
            int iG = this.m;
            if (iG == 0) {
                iG = g();
            }
            if (iG == 3) {
                Q(1);
            } else {
                if (iG == 1) {
                    Q(3);
                } else if (iG == 4 || iG == 2) {
                    this.r--;
                    i--;
                } else if (iG == 14 || iG == 10) {
                    a0();
                } else if (iG == 8 || iG == 12) {
                    T('\'');
                } else if (iG == 9 || iG == 13) {
                    T('\"');
                } else if (iG == 16) {
                    this.i += this.o;
                }
                this.m = 0;
            }
            i++;
            this.m = 0;
        } while (i != 0);
        int[] iArr = this.t;
        int i2 = this.r;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.s[i2 - 1] = "null";
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.m = 0;
        this.q[0] = 8;
        this.r = 1;
        this.f9628f.close();
    }

    int g() throws IOException {
        int iD;
        int[] iArr = this.q;
        int i = this.r;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int iD2 = D(true);
            if (iD2 != 44) {
                if (iD2 != 59) {
                    if (iD2 == 93) {
                        this.m = 4;
                        return 4;
                    }
                    c0("Unterminated array");
                    throw null;
                }
                d();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                iArr[i - 1] = 4;
                if (i2 == 5 && (iD = D(true)) != 44) {
                    if (iD != 59) {
                        if (iD == 125) {
                            this.m = 2;
                            return 2;
                        }
                        c0("Unterminated object");
                        throw null;
                    }
                    d();
                }
                int iD3 = D(true);
                if (iD3 == 34) {
                    this.m = 13;
                    return 13;
                }
                if (iD3 == 39) {
                    d();
                    this.m = 12;
                    return 12;
                }
                if (iD3 == 125) {
                    if (i2 != 5) {
                        this.m = 2;
                        return 2;
                    }
                    c0("Expected name");
                    throw null;
                }
                d();
                this.i--;
                if (o((char) iD3)) {
                    this.m = 14;
                    return 14;
                }
                c0("Expected name");
                throw null;
            }
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int iD4 = D(true);
                if (iD4 != 58) {
                    if (iD4 != 61) {
                        c0("Expected ':'");
                        throw null;
                    }
                    d();
                    if (this.i < this.j || j(1)) {
                        char[] cArr = this.h;
                        int i3 = this.i;
                        if (cArr[i3] == '>') {
                            this.i = i3 + 1;
                        }
                    }
                }
            } else if (i2 == 6) {
                if (this.g) {
                    f();
                }
                this.q[this.r - 1] = 7;
            } else if (i2 == 7) {
                if (D(false) == -1) {
                    this.m = 17;
                    return 17;
                }
                d();
                this.i--;
            } else if (i2 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iD5 = D(true);
        if (iD5 == 34) {
            this.m = 9;
            return 9;
        }
        if (iD5 == 39) {
            d();
            this.m = 8;
            return 8;
        }
        if (iD5 != 44 && iD5 != 59) {
            if (iD5 == 91) {
                this.m = 3;
                return 3;
            }
            if (iD5 != 93) {
                if (iD5 == 123) {
                    this.m = 1;
                    return 1;
                }
                this.i--;
                int iN = N();
                if (iN != 0) {
                    return iN;
                }
                int iP = P();
                if (iP != 0) {
                    return iP;
                }
                if (!o(this.h[this.i])) {
                    c0("Expected value");
                    throw null;
                }
                d();
                this.m = 10;
                return 10;
            }
            if (i2 == 1) {
                this.m = 4;
                return 4;
            }
        }
        if (i2 != 1 && i2 != 2) {
            c0("Unexpected value");
            throw null;
        }
        d();
        this.i--;
        this.m = 7;
        return 7;
    }

    public void h() throws IOException {
        int iG = this.m;
        if (iG == 0) {
            iG = g();
        }
        if (iG != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + M() + p());
        }
        int i = this.r - 1;
        this.r = i;
        int[] iArr = this.t;
        int i2 = i - 1;
        iArr[i2] = iArr[i2] + 1;
        this.m = 0;
    }

    public void i() throws IOException {
        int iG = this.m;
        if (iG == 0) {
            iG = g();
        }
        if (iG != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + M() + p());
        }
        int i = this.r - 1;
        this.r = i;
        this.s[i] = null;
        int[] iArr = this.t;
        int i2 = i - 1;
        iArr[i2] = iArr[i2] + 1;
        this.m = 0;
    }

    public String k() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = this.r;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.q[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(this.t[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String[] strArr = this.s;
                if (strArr[i2] != null) {
                    sb.append(strArr[i2]);
                }
            }
        }
        return sb.toString();
    }

    public boolean m() throws IOException {
        int iG = this.m;
        if (iG == 0) {
            iG = g();
        }
        return (iG == 2 || iG == 4) ? false : true;
    }

    public final boolean n() {
        return this.g;
    }

    String p() {
        return " at line " + (this.k + 1) + " column " + ((this.i - this.l) + 1) + " path " + k();
    }

    public boolean s() throws IOException {
        int iG = this.m;
        if (iG == 0) {
            iG = g();
        }
        if (iG == 5) {
            this.m = 0;
            int[] iArr = this.t;
            int i = this.r - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iG == 6) {
            this.m = 0;
            int[] iArr2 = this.t;
            int i2 = this.r - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + M() + p());
    }

    public String toString() {
        return getClass().getSimpleName() + p();
    }

    public double u() throws IOException {
        int iG = this.m;
        if (iG == 0) {
            iG = g();
        }
        if (iG == 15) {
            this.m = 0;
            int[] iArr = this.t;
            int i = this.r - 1;
            iArr[i] = iArr[i] + 1;
            return this.n;
        }
        if (iG == 16) {
            this.p = new String(this.h, this.i, this.o);
            this.i += this.o;
        } else if (iG == 8 || iG == 9) {
            this.p = F(iG == 8 ? '\'' : '\"');
        } else if (iG == 10) {
            this.p = K();
        } else if (iG != 11) {
            throw new IllegalStateException("Expected a double but was " + M() + p());
        }
        this.m = 11;
        double d2 = Double.parseDouble(this.p);
        if (!this.g && (Double.isNaN(d2) || Double.isInfinite(d2))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + d2 + p());
        }
        this.p = null;
        this.m = 0;
        int[] iArr2 = this.t;
        int i2 = this.r - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return d2;
    }

    public int v() throws IOException {
        int iG = this.m;
        if (iG == 0) {
            iG = g();
        }
        if (iG == 15) {
            long j = this.n;
            int i = (int) j;
            if (j == i) {
                this.m = 0;
                int[] iArr = this.t;
                int i2 = this.r - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new NumberFormatException("Expected an int but was " + this.n + p());
        }
        if (iG == 16) {
            this.p = new String(this.h, this.i, this.o);
            this.i += this.o;
        } else {
            if (iG != 8 && iG != 9 && iG != 10) {
                throw new IllegalStateException("Expected an int but was " + M() + p());
            }
            if (iG == 10) {
                this.p = K();
            } else {
                this.p = F(iG == 8 ? '\'' : '\"');
            }
            try {
                int i3 = Integer.parseInt(this.p);
                this.m = 0;
                int[] iArr2 = this.t;
                int i4 = this.r - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        }
        this.m = 11;
        double d2 = Double.parseDouble(this.p);
        int i5 = (int) d2;
        if (i5 != d2) {
            throw new NumberFormatException("Expected an int but was " + this.p + p());
        }
        this.p = null;
        this.m = 0;
        int[] iArr3 = this.t;
        int i6 = this.r - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    public long x() throws IOException {
        int iG = this.m;
        if (iG == 0) {
            iG = g();
        }
        if (iG == 15) {
            this.m = 0;
            int[] iArr = this.t;
            int i = this.r - 1;
            iArr[i] = iArr[i] + 1;
            return this.n;
        }
        if (iG == 16) {
            this.p = new String(this.h, this.i, this.o);
            this.i += this.o;
        } else {
            if (iG != 8 && iG != 9 && iG != 10) {
                throw new IllegalStateException("Expected a long but was " + M() + p());
            }
            if (iG == 10) {
                this.p = K();
            } else {
                this.p = F(iG == 8 ? '\'' : '\"');
            }
            try {
                long j = Long.parseLong(this.p);
                this.m = 0;
                int[] iArr2 = this.t;
                int i2 = this.r - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        }
        this.m = 11;
        double d2 = Double.parseDouble(this.p);
        long j2 = (long) d2;
        if (j2 != d2) {
            throw new NumberFormatException("Expected a long but was " + this.p + p());
        }
        this.p = null;
        this.m = 0;
        int[] iArr3 = this.t;
        int i3 = this.r - 1;
        iArr3[i3] = iArr3[i3] + 1;
        return j2;
    }

    public String y() throws IOException {
        String strF;
        int iG = this.m;
        if (iG == 0) {
            iG = g();
        }
        if (iG == 14) {
            strF = K();
        } else if (iG == 12) {
            strF = F('\'');
        } else {
            if (iG != 13) {
                throw new IllegalStateException("Expected a name but was " + M() + p());
            }
            strF = F('\"');
        }
        this.m = 0;
        this.s[this.r - 1] = strF;
        return strF;
    }
}
