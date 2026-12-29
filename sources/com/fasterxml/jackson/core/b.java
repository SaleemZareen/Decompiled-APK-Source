package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.io.l;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringReader;
import java.io.Writer;

/* JADX INFO: compiled from: JsonFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements Serializable {
    protected static final int p = a.a();
    protected static final int q = e.a.a();
    protected static final int r = c.a.a();
    private static final j s = com.fasterxml.jackson.core.o.e.m;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final transient com.fasterxml.jackson.core.n.b f4239f;
    protected final transient com.fasterxml.jackson.core.n.a g;
    protected h h;
    protected int i;
    protected int j;
    protected int k;
    protected com.fasterxml.jackson.core.io.b l;
    protected com.fasterxml.jackson.core.io.d m;
    protected com.fasterxml.jackson.core.io.i n;
    protected j o;

    /* JADX INFO: compiled from: JsonFactory.java */
    public enum a {
        INTERN_FIELD_NAMES(true),
        CANONICALIZE_FIELD_NAMES(true),
        FAIL_ON_SYMBOL_HASH_OVERFLOW(true),
        USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING(true);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f4240f;

        a(boolean z) {
            this.f4240f = z;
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
            return this.f4240f;
        }

        public boolean h(int i) {
            return (i & i()) != 0;
        }

        public int i() {
            return 1 << ordinal();
        }
    }

    public b() {
        this(null);
    }

    protected com.fasterxml.jackson.core.io.c a(Object obj, boolean z) {
        return new com.fasterxml.jackson.core.io.c(l(), obj, z);
    }

    protected c b(Writer writer, com.fasterxml.jackson.core.io.c cVar) throws IOException {
        com.fasterxml.jackson.core.m.i iVar = new com.fasterxml.jackson.core.m.i(cVar, this.k, this.h, writer);
        com.fasterxml.jackson.core.io.b bVar = this.l;
        if (bVar != null) {
            iVar.V(bVar);
        }
        j jVar = this.o;
        if (jVar != s) {
            iVar.a0(jVar);
        }
        return iVar;
    }

    protected e c(InputStream inputStream, com.fasterxml.jackson.core.io.c cVar) throws IOException {
        return new com.fasterxml.jackson.core.m.a(cVar, inputStream).c(this.j, this.h, this.g, this.f4239f, this.i);
    }

    protected e d(Reader reader, com.fasterxml.jackson.core.io.c cVar) throws IOException {
        return new com.fasterxml.jackson.core.m.f(cVar, this.j, reader, this.h, this.f4239f.q(this.i));
    }

    protected e e(char[] cArr, int i, int i2, com.fasterxml.jackson.core.io.c cVar, boolean z) throws IOException {
        return new com.fasterxml.jackson.core.m.f(cVar, this.j, null, this.h, this.f4239f.q(this.i), cArr, i, i + i2, z);
    }

    protected c f(OutputStream outputStream, com.fasterxml.jackson.core.io.c cVar) throws IOException {
        com.fasterxml.jackson.core.m.g gVar = new com.fasterxml.jackson.core.m.g(cVar, this.k, this.h, outputStream);
        com.fasterxml.jackson.core.io.b bVar = this.l;
        if (bVar != null) {
            gVar.V(bVar);
        }
        j jVar = this.o;
        if (jVar != s) {
            gVar.a0(jVar);
        }
        return gVar;
    }

    protected Writer g(OutputStream outputStream, com.fasterxml.jackson.core.a aVar, com.fasterxml.jackson.core.io.c cVar) throws IOException {
        return aVar == com.fasterxml.jackson.core.a.UTF8 ? new l(cVar, outputStream) : new OutputStreamWriter(outputStream, aVar.g());
    }

    protected final InputStream h(InputStream inputStream, com.fasterxml.jackson.core.io.c cVar) throws IOException {
        InputStream inputStreamA;
        com.fasterxml.jackson.core.io.d dVar = this.m;
        return (dVar == null || (inputStreamA = dVar.a(cVar, inputStream)) == null) ? inputStream : inputStreamA;
    }

    protected final OutputStream i(OutputStream outputStream, com.fasterxml.jackson.core.io.c cVar) throws IOException {
        OutputStream outputStreamA;
        com.fasterxml.jackson.core.io.i iVar = this.n;
        return (iVar == null || (outputStreamA = iVar.a(cVar, outputStream)) == null) ? outputStream : outputStreamA;
    }

    protected final Reader j(Reader reader, com.fasterxml.jackson.core.io.c cVar) throws IOException {
        Reader readerB;
        com.fasterxml.jackson.core.io.d dVar = this.m;
        return (dVar == null || (readerB = dVar.b(cVar, reader)) == null) ? reader : readerB;
    }

    protected final Writer k(Writer writer, com.fasterxml.jackson.core.io.c cVar) throws IOException {
        Writer writerB;
        com.fasterxml.jackson.core.io.i iVar = this.n;
        return (iVar == null || (writerB = iVar.b(cVar, writer)) == null) ? writer : writerB;
    }

    public com.fasterxml.jackson.core.o.a l() {
        return a.USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING.h(this.i) ? com.fasterxml.jackson.core.o.b.b() : new com.fasterxml.jackson.core.o.a();
    }

    public boolean m() {
        return true;
    }

    public final b n(c.a aVar, boolean z) {
        if (z) {
            w(aVar);
        } else {
            v(aVar);
        }
        return this;
    }

    public c o(OutputStream outputStream, com.fasterxml.jackson.core.a aVar) throws IOException {
        com.fasterxml.jackson.core.io.c cVarA = a(outputStream, false);
        cVarA.r(aVar);
        return aVar == com.fasterxml.jackson.core.a.UTF8 ? f(i(outputStream, cVarA), cVarA) : b(k(g(outputStream, aVar, cVarA), cVarA), cVarA);
    }

    @Deprecated
    public c p(OutputStream outputStream, com.fasterxml.jackson.core.a aVar) throws IOException {
        return o(outputStream, aVar);
    }

    @Deprecated
    public e q(InputStream inputStream) throws IOException {
        return s(inputStream);
    }

    @Deprecated
    public e r(String str) throws IOException {
        return u(str);
    }

    protected Object readResolve() {
        return new b(this, this.h);
    }

    public e s(InputStream inputStream) throws IOException {
        com.fasterxml.jackson.core.io.c cVarA = a(inputStream, false);
        return c(h(inputStream, cVarA), cVarA);
    }

    public e t(Reader reader) throws IOException {
        com.fasterxml.jackson.core.io.c cVarA = a(reader, false);
        return d(j(reader, cVarA), cVarA);
    }

    public e u(String str) throws IOException {
        int length = str.length();
        if (this.m != null || length > 32768 || !m()) {
            return t(new StringReader(str));
        }
        com.fasterxml.jackson.core.io.c cVarA = a(str, true);
        char[] cArrG = cVarA.g(length);
        str.getChars(0, length, cArrG, 0);
        return e(cArrG, 0, length, cVarA, true);
    }

    public b v(c.a aVar) {
        this.k = (aVar.i() ^ (-1)) & this.k;
        return this;
    }

    public b w(c.a aVar) {
        this.k = aVar.i() | this.k;
        return this;
    }

    public b(h hVar) {
        this.f4239f = com.fasterxml.jackson.core.n.b.m();
        this.g = com.fasterxml.jackson.core.n.a.A();
        this.i = p;
        this.j = q;
        this.k = r;
        this.o = s;
    }

    protected b(b bVar, h hVar) {
        this.f4239f = com.fasterxml.jackson.core.n.b.m();
        this.g = com.fasterxml.jackson.core.n.a.A();
        this.i = p;
        this.j = q;
        this.k = r;
        this.o = s;
        this.i = bVar.i;
        this.j = bVar.j;
        this.k = bVar.k;
        com.fasterxml.jackson.core.io.b bVar2 = bVar.l;
        com.fasterxml.jackson.core.io.d dVar = bVar.m;
        com.fasterxml.jackson.core.io.i iVar = bVar.n;
        this.o = bVar.o;
    }
}
