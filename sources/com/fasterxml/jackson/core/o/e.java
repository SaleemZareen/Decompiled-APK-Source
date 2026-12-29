package com.fasterxml.jackson.core.o;

import java.io.IOException;
import java.io.Serializable;

/* JADX WARN: Unexpected interfaces in signature: [java.io.Serializable] */
/* JADX INFO: compiled from: DefaultPrettyPrinter.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements com.fasterxml.jackson.core.i, Object<e> {
    public static final com.fasterxml.jackson.core.io.j m = new com.fasterxml.jackson.core.io.j(" ");
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected b f4328f;
    protected b g;
    protected final com.fasterxml.jackson.core.j h;
    protected boolean i;
    protected transient int j;
    protected h k;
    protected String l;

    /* JADX INFO: compiled from: DefaultPrettyPrinter.java */
    public static class a extends c {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f4329f = new a();

        @Override // com.fasterxml.jackson.core.o.e.b
        public void a(com.fasterxml.jackson.core.c cVar, int i) throws IOException {
            cVar.x(' ');
        }

        @Override // com.fasterxml.jackson.core.o.e.b
        public boolean b() {
            return true;
        }
    }

    /* JADX INFO: compiled from: DefaultPrettyPrinter.java */
    public interface b {
        void a(com.fasterxml.jackson.core.c cVar, int i) throws IOException;

        boolean b();
    }

    /* JADX INFO: compiled from: DefaultPrettyPrinter.java */
    public static class c implements b, Serializable {
    }

    public e() {
        this(m);
    }

    @Override // com.fasterxml.jackson.core.i
    public void a(com.fasterxml.jackson.core.c cVar) throws IOException {
        cVar.x('{');
        if (this.g.b()) {
            return;
        }
        this.j++;
    }

    @Override // com.fasterxml.jackson.core.i
    public void b(com.fasterxml.jackson.core.c cVar) throws IOException {
        this.f4328f.a(cVar, this.j);
    }

    @Override // com.fasterxml.jackson.core.i
    public void c(com.fasterxml.jackson.core.c cVar) throws IOException {
        com.fasterxml.jackson.core.j jVar = this.h;
        if (jVar != null) {
            cVar.y(jVar);
        }
    }

    @Override // com.fasterxml.jackson.core.i
    public void d(com.fasterxml.jackson.core.c cVar) throws IOException {
        cVar.x(this.k.b());
        this.f4328f.a(cVar, this.j);
    }

    @Override // com.fasterxml.jackson.core.i
    public void e(com.fasterxml.jackson.core.c cVar) throws IOException {
        cVar.x(this.k.c());
        this.g.a(cVar, this.j);
    }

    @Override // com.fasterxml.jackson.core.i
    public void f(com.fasterxml.jackson.core.c cVar, int i) throws IOException {
        if (!this.f4328f.b()) {
            this.j--;
        }
        if (i > 0) {
            this.f4328f.a(cVar, this.j);
        } else {
            cVar.x(' ');
        }
        cVar.x(']');
    }

    @Override // com.fasterxml.jackson.core.i
    public void g(com.fasterxml.jackson.core.c cVar) throws IOException {
        this.g.a(cVar, this.j);
    }

    @Override // com.fasterxml.jackson.core.i
    public void h(com.fasterxml.jackson.core.c cVar) throws IOException {
        if (this.i) {
            cVar.D(this.l);
        } else {
            cVar.x(this.k.d());
        }
    }

    @Override // com.fasterxml.jackson.core.i
    public void i(com.fasterxml.jackson.core.c cVar, int i) throws IOException {
        if (!this.g.b()) {
            this.j--;
        }
        if (i > 0) {
            this.g.a(cVar, this.j);
        } else {
            cVar.x(' ');
        }
        cVar.x('}');
    }

    @Override // com.fasterxml.jackson.core.i
    public void j(com.fasterxml.jackson.core.c cVar) throws IOException {
        if (!this.f4328f.b()) {
            this.j++;
        }
        cVar.x('[');
    }

    public e k(h hVar) {
        this.k = hVar;
        this.l = " " + hVar.d() + " ";
        return this;
    }

    public e(com.fasterxml.jackson.core.j jVar) {
        this.f4328f = a.f4329f;
        this.g = d.j;
        this.i = true;
        this.h = jVar;
        k(com.fasterxml.jackson.core.i.f4249b);
    }
}
