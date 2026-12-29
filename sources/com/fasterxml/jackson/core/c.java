package com.fasterxml.jackson.core;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: JsonGenerator.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements Closeable, Flushable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected i f4241f;

    /* JADX INFO: compiled from: JsonGenerator.java */
    public enum a {
        AUTO_CLOSE_TARGET(true),
        AUTO_CLOSE_JSON_CONTENT(true),
        FLUSH_PASSED_TO_STREAM(true),
        QUOTE_FIELD_NAMES(true),
        QUOTE_NON_NUMERIC_NUMBERS(true),
        WRITE_NUMBERS_AS_STRINGS(false),
        WRITE_BIGDECIMAL_AS_PLAIN(false),
        ESCAPE_NON_ASCII(false),
        STRICT_DUPLICATE_DETECTION(false),
        IGNORE_UNKNOWN(false);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f4242f;
        private final int g = 1 << ordinal();

        a(boolean z) {
            this.f4242f = z;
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
            return this.f4242f;
        }

        public boolean h(int i) {
            return (i & this.g) != 0;
        }

        public int i() {
            return this.g;
        }
    }

    protected c() {
    }

    public abstract void D(String str) throws IOException;

    public abstract void E(char[] cArr, int i, int i2) throws IOException;

    public abstract void F() throws IOException;

    public abstract void I() throws IOException;

    public abstract void K(String str) throws IOException;

    protected void a(String str) throws JsonGenerationException {
        throw new JsonGenerationException(str, this);
    }

    protected final void b() {
        com.fasterxml.jackson.core.o.k.a();
        throw null;
    }

    public i d() {
        return this.f4241f;
    }

    public c f(i iVar) {
        this.f4241f = iVar;
        return this;
    }

    @Override // java.io.Flushable
    public abstract void flush() throws IOException;

    public abstract c g();

    public abstract void h(boolean z) throws IOException;

    public abstract void i() throws IOException;

    public abstract void j() throws IOException;

    public abstract void k(String str) throws IOException;

    public abstract void m() throws IOException;

    public abstract void n(double d2) throws IOException;

    public abstract void o(float f2) throws IOException;

    public abstract void p(int i) throws IOException;

    public abstract void s(long j) throws IOException;

    public abstract void u(BigDecimal bigDecimal) throws IOException;

    public abstract void v(BigInteger bigInteger) throws IOException;

    public abstract void x(char c2) throws IOException;

    public void y(j jVar) throws IOException {
        D(jVar.getValue());
    }
}
