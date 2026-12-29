package com.fasterxml.jackson.core.m;

import com.fasterxml.jackson.core.j;
import java.io.IOException;

/* JADX INFO: compiled from: JsonGeneratorImpl.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends com.fasterxml.jackson.core.l.a {
    protected static final int[] p = com.fasterxml.jackson.core.io.a.e();
    protected final com.fasterxml.jackson.core.io.c j;
    protected int[] k;
    protected int l;
    protected com.fasterxml.jackson.core.io.b m;
    protected j n;
    protected boolean o;

    public c(com.fasterxml.jackson.core.io.c cVar, int i, com.fasterxml.jackson.core.h hVar) {
        super(i, hVar);
        this.k = p;
        this.n = com.fasterxml.jackson.core.o.e.m;
        this.j = cVar;
        if (com.fasterxml.jackson.core.c.a.ESCAPE_NON_ASCII.h(i)) {
            this.l = 127;
        }
        this.o = !com.fasterxml.jackson.core.c.a.QUOTE_FIELD_NAMES.h(i);
    }

    protected void S(String str) throws IOException {
        a(String.format("Can not %s, expecting field name (context: %s)", str, this.i.g()));
        throw null;
    }

    protected void T(String str, int i) throws IOException {
        if (i == 0) {
            if (this.i.d()) {
                this.f4241f.b(this);
                return;
            } else {
                if (this.i.e()) {
                    this.f4241f.g(this);
                    return;
                }
                return;
            }
        }
        if (i == 1) {
            this.f4241f.d(this);
            return;
        }
        if (i == 2) {
            this.f4241f.h(this);
            return;
        }
        if (i == 3) {
            this.f4241f.c(this);
        } else {
            if (i != 5) {
                b();
                throw null;
            }
            S(str);
            throw null;
        }
    }

    public com.fasterxml.jackson.core.c V(com.fasterxml.jackson.core.io.b bVar) {
        if (bVar == null) {
            this.k = p;
        } else {
            this.k = bVar.a();
        }
        return this;
    }

    public com.fasterxml.jackson.core.c W(int i) {
        if (i < 0) {
            i = 0;
        }
        this.l = i;
        return this;
    }

    public com.fasterxml.jackson.core.c a0(j jVar) {
        this.n = jVar;
        return this;
    }
}
