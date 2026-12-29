package com.fasterxml.jackson.core;

import java.io.Closeable;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: JsonParser.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f4244f;
    protected transient com.fasterxml.jackson.core.o.g g;

    /* JADX INFO: compiled from: JsonParser.java */
    public enum a {
        AUTO_CLOSE_SOURCE(true),
        ALLOW_COMMENTS(false),
        ALLOW_YAML_COMMENTS(false),
        ALLOW_UNQUOTED_FIELD_NAMES(false),
        ALLOW_SINGLE_QUOTES(false),
        ALLOW_UNQUOTED_CONTROL_CHARS(false),
        ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER(false),
        ALLOW_NUMERIC_LEADING_ZEROS(false),
        ALLOW_NON_NUMERIC_NUMBERS(false),
        ALLOW_MISSING_VALUES(false),
        ALLOW_TRAILING_COMMA(false),
        STRICT_DUPLICATE_DETECTION(false),
        IGNORE_UNDEFINED(false),
        INCLUDE_SOURCE_IN_LOCATION(true);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f4245f;
        private final int g = 1 << ordinal();

        a(boolean z) {
            this.f4245f = z;
        }

        public static int a() {
            int i = 0;
            for (a aVar : values()) {
                if (aVar.g()) {
                    i |= aVar.i();
                }
            }
            return i;
        }

        public boolean g() {
            return this.f4245f;
        }

        public boolean h(int i) {
            return (i & this.g) != 0;
        }

        public int i() {
            return this.g;
        }
    }

    protected e() {
    }

    protected JsonParseException a(String str) {
        JsonParseException jsonParseException = new JsonParseException(this, str);
        jsonParseException.c(this.g);
        return jsonParseException;
    }

    public abstract BigInteger b() throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close() throws IOException;

    public byte d() throws IOException {
        int iM = m();
        if (iM >= -128 && iM <= 255) {
            return (byte) iM;
        }
        throw a("Numeric value (" + p() + ") out of range of Java byte");
    }

    public abstract d f();

    public abstract String g() throws IOException;

    public abstract g h();

    public abstract BigDecimal i() throws IOException;

    public abstract double j() throws IOException;

    public abstract float k() throws IOException;

    public abstract int m() throws IOException;

    public abstract long n() throws IOException;

    public short o() throws IOException {
        int iM = m();
        if (iM >= -32768 && iM <= 32767) {
            return (short) iM;
        }
        throw a("Numeric value (" + p() + ") out of range of Java short");
    }

    public abstract String p() throws IOException;

    public boolean s(a aVar) {
        return aVar.h(this.f4244f);
    }

    public abstract g u() throws IOException;

    public abstract e v() throws IOException;

    protected e(int i) {
        this.f4244f = i;
    }
}
