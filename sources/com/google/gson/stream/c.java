package com.google.gson.stream;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;

/* JADX INFO: compiled from: JsonWriter.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements Closeable, Flushable {
    private static final String[] o = new String[128];
    private static final String[] p;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Writer f9630f;
    private int[] g = new int[32];
    private int h = 0;
    private String i;
    private String j;
    private boolean k;
    private boolean l;
    private String m;
    private boolean n;

    static {
        for (int i = 0; i <= 31; i++) {
            o[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = o;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        p = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        v(6);
        this.j = ":";
        this.n = true;
        Objects.requireNonNull(writer, "out == null");
        this.f9630f = writer;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    private void I(String str) throws IOException {
        String str2;
        String[] strArr = this.l ? p : o;
        this.f9630f.write("\"");
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        this.f9630f.write(str, i, i2 - i);
                    }
                    this.f9630f.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    this.f9630f.write(str, i, i2 - i);
                }
                this.f9630f.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            this.f9630f.write(str, i, length - i);
        }
        this.f9630f.write("\"");
    }

    private void S() throws IOException {
        if (this.m != null) {
            a();
            I(this.m);
            this.m = null;
        }
    }

    private void a() throws IOException {
        int iU = u();
        if (iU == 5) {
            this.f9630f.write(44);
        } else if (iU != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        o();
        x(4);
    }

    private void b() throws IOException {
        int iU = u();
        if (iU == 1) {
            x(2);
            o();
            return;
        }
        if (iU == 2) {
            this.f9630f.append(',');
            o();
        } else {
            if (iU == 4) {
                this.f9630f.append((CharSequence) this.j);
                x(5);
                return;
            }
            if (iU != 6) {
                if (iU != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.k) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            x(7);
        }
    }

    private c g(int i, int i2, String str) throws IOException {
        int iU = u();
        if (iU != i2 && iU != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.m != null) {
            throw new IllegalStateException("Dangling name: " + this.m);
        }
        this.h--;
        if (iU == i2) {
            o();
        }
        this.f9630f.write(str);
        return this;
    }

    private void o() throws IOException {
        if (this.i == null) {
            return;
        }
        this.f9630f.write("\n");
        int i = this.h;
        for (int i2 = 1; i2 < i; i2++) {
            this.f9630f.write(this.i);
        }
    }

    private c s(int i, String str) throws IOException {
        b();
        v(i);
        this.f9630f.write(str);
        return this;
    }

    private int u() {
        int i = this.h;
        if (i != 0) {
            return this.g[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void v(int i) {
        int i2 = this.h;
        int[] iArr = this.g;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.g = iArr2;
        }
        int[] iArr3 = this.g;
        int i3 = this.h;
        this.h = i3 + 1;
        iArr3[i3] = i;
    }

    private void x(int i) {
        this.g[this.h - 1] = i;
    }

    public final void D(String str) {
        if (str.length() == 0) {
            this.i = null;
            this.j = ":";
        } else {
            this.i = str;
            this.j = ": ";
        }
    }

    public final void E(boolean z) {
        this.k = z;
    }

    public final void F(boolean z) {
        this.n = z;
    }

    public c K(double d2) throws IOException {
        S();
        if (this.k || !(Double.isNaN(d2) || Double.isInfinite(d2))) {
            b();
            this.f9630f.append((CharSequence) Double.toString(d2));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d2);
    }

    public c M(long j) throws IOException {
        S();
        b();
        this.f9630f.write(Long.toString(j));
        return this;
    }

    public c N(Boolean bool) throws IOException {
        if (bool == null) {
            return p();
        }
        S();
        b();
        this.f9630f.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public c P(Number number) throws IOException {
        if (number == null) {
            return p();
        }
        S();
        String string = number.toString();
        if (this.k || !(string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            b();
            this.f9630f.append((CharSequence) string);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    public c Q(String str) throws IOException {
        if (str == null) {
            return p();
        }
        S();
        b();
        I(str);
        return this;
    }

    public c R(boolean z) throws IOException {
        S();
        b();
        this.f9630f.write(z ? "true" : "false");
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f9630f.close();
        int i = this.h;
        if (i > 1 || (i == 1 && this.g[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.h = 0;
    }

    public c d() throws IOException {
        S();
        s(1, "[");
        return this;
    }

    public c f() throws IOException {
        S();
        s(3, "{");
        return this;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.h == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f9630f.flush();
    }

    public c h() throws IOException {
        g(1, 2, "]");
        return this;
    }

    public c i() throws IOException {
        g(3, 5, "}");
        return this;
    }

    public final boolean j() {
        return this.n;
    }

    public final boolean k() {
        return this.l;
    }

    public boolean m() {
        return this.k;
    }

    public c n(String str) throws IOException {
        Objects.requireNonNull(str, "name == null");
        if (this.m != null) {
            throw new IllegalStateException();
        }
        if (this.h == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.m = str;
        return this;
    }

    public c p() throws IOException {
        if (this.m != null) {
            if (!this.n) {
                this.m = null;
                return this;
            }
            S();
        }
        b();
        this.f9630f.write("null");
        return this;
    }

    public final void y(boolean z) {
        this.l = z;
    }
}
