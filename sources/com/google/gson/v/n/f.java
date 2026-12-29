package com.google.gson.v.n;

import com.google.gson.o;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: JsonTreeWriter.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends com.google.gson.stream.c {
    private static final Writer t = new a();
    private static final o u = new o("closed");
    private final List<com.google.gson.l> q;
    private String r;
    private com.google.gson.l s;

    /* JADX INFO: compiled from: JsonTreeWriter.java */
    static class a extends Writer {
        a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    public f() {
        super(t);
        this.q = new ArrayList();
        this.s = com.google.gson.m.f9622a;
    }

    private com.google.gson.l V() {
        List<com.google.gson.l> list = this.q;
        return list.get(list.size() - 1);
    }

    private void W(com.google.gson.l lVar) {
        if (this.r != null) {
            if (!lVar.f() || j()) {
                ((com.google.gson.n) V()).n(this.r, lVar);
            }
            this.r = null;
            return;
        }
        if (this.q.isEmpty()) {
            this.s = lVar;
            return;
        }
        com.google.gson.l lVarV = V();
        if (!(lVarV instanceof com.google.gson.i)) {
            throw new IllegalStateException();
        }
        ((com.google.gson.i) lVarV).n(lVar);
    }

    @Override // com.google.gson.stream.c
    public com.google.gson.stream.c K(double d2) throws IOException {
        if (m() || !(Double.isNaN(d2) || Double.isInfinite(d2))) {
            W(new o(Double.valueOf(d2)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d2);
    }

    @Override // com.google.gson.stream.c
    public com.google.gson.stream.c M(long j) throws IOException {
        W(new o(Long.valueOf(j)));
        return this;
    }

    @Override // com.google.gson.stream.c
    public com.google.gson.stream.c N(Boolean bool) throws IOException {
        if (bool == null) {
            p();
            return this;
        }
        W(new o(bool));
        return this;
    }

    @Override // com.google.gson.stream.c
    public com.google.gson.stream.c P(Number number) throws IOException {
        if (number == null) {
            p();
            return this;
        }
        if (!m()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        W(new o(number));
        return this;
    }

    @Override // com.google.gson.stream.c
    public com.google.gson.stream.c Q(String str) throws IOException {
        if (str == null) {
            p();
            return this;
        }
        W(new o(str));
        return this;
    }

    @Override // com.google.gson.stream.c
    public com.google.gson.stream.c R(boolean z) throws IOException {
        W(new o(Boolean.valueOf(z)));
        return this;
    }

    public com.google.gson.l T() {
        if (this.q.isEmpty()) {
            return this.s;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.q);
    }

    @Override // com.google.gson.stream.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.q.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.q.add(u);
    }

    @Override // com.google.gson.stream.c
    public com.google.gson.stream.c d() throws IOException {
        com.google.gson.i iVar = new com.google.gson.i();
        W(iVar);
        this.q.add(iVar);
        return this;
    }

    @Override // com.google.gson.stream.c
    public com.google.gson.stream.c f() throws IOException {
        com.google.gson.n nVar = new com.google.gson.n();
        W(nVar);
        this.q.add(nVar);
        return this;
    }

    @Override // com.google.gson.stream.c, java.io.Flushable
    public void flush() throws IOException {
    }

    @Override // com.google.gson.stream.c
    public com.google.gson.stream.c h() throws IOException {
        if (this.q.isEmpty() || this.r != null) {
            throw new IllegalStateException();
        }
        if (!(V() instanceof com.google.gson.i)) {
            throw new IllegalStateException();
        }
        List<com.google.gson.l> list = this.q;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // com.google.gson.stream.c
    public com.google.gson.stream.c i() throws IOException {
        if (this.q.isEmpty() || this.r != null) {
            throw new IllegalStateException();
        }
        if (!(V() instanceof com.google.gson.n)) {
            throw new IllegalStateException();
        }
        List<com.google.gson.l> list = this.q;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // com.google.gson.stream.c
    public com.google.gson.stream.c n(String str) throws IOException {
        if (this.q.isEmpty() || this.r != null) {
            throw new IllegalStateException();
        }
        if (!(V() instanceof com.google.gson.n)) {
            throw new IllegalStateException();
        }
        this.r = str;
        return this;
    }

    @Override // com.google.gson.stream.c
    public com.google.gson.stream.c p() throws IOException {
        W(com.google.gson.m.f9622a);
        return this;
    }
}
