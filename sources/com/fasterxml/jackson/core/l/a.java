package com.fasterxml.jackson.core.l;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.i;
import com.fasterxml.jackson.core.m.e;
import java.io.IOException;
import java.math.BigDecimal;

/* JADX INFO: compiled from: GeneratorBase.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends com.fasterxml.jackson.core.c {
    protected int g;
    protected boolean h;
    protected e i;

    protected a(int i, h hVar) {
        this.g = i;
        this.i = e.l(com.fasterxml.jackson.core.c.a.STRICT_DUPLICATE_DETECTION.h(i) ? com.fasterxml.jackson.core.m.b.e(this) : null);
        this.h = com.fasterxml.jackson.core.c.a.WRITE_NUMBERS_AS_STRINGS.h(i);
    }

    protected String M(BigDecimal bigDecimal) throws IOException {
        if (!com.fasterxml.jackson.core.c.a.WRITE_BIGDECIMAL_AS_PLAIN.h(this.g)) {
            return bigDecimal.toString();
        }
        int iScale = bigDecimal.scale();
        if (iScale >= -9999 && iScale <= 9999) {
            return bigDecimal.toPlainString();
        }
        a(String.format("Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]", Integer.valueOf(iScale), 9999, 9999));
        throw null;
    }

    protected i N() {
        return new com.fasterxml.jackson.core.o.e();
    }

    protected final int P(int i, int i2) throws IOException {
        if (i2 >= 56320 && i2 <= 57343) {
            return ((i - 55296) << 10) + 65536 + (i2 - 56320);
        }
        a("Incomplete surrogate pair: first char 0x" + Integer.toHexString(i) + ", second 0x" + Integer.toHexString(i2));
        throw null;
    }

    public f Q() {
        return this.i;
    }

    public final boolean R(com.fasterxml.jackson.core.c.a aVar) {
        return (aVar.i() & this.g) != 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    @Override // com.fasterxml.jackson.core.c
    public com.fasterxml.jackson.core.c g() {
        if (d() != null) {
            return this;
        }
        f(N());
        return this;
    }
}
