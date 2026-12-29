package org.apache.http.f0;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: BasicHeaderElementIterator.java */
/* JADX INFO: loaded from: classes2.dex */
public class d implements org.apache.http.f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.apache.http.g f12597f;
    private final r g;
    private org.apache.http.e h;
    private org.apache.http.j0.d i;
    private u j;

    public d(org.apache.http.g gVar, r rVar) {
        this.h = null;
        this.i = null;
        this.j = null;
        org.apache.http.j0.a.i(gVar, "Header iterator");
        this.f12597f = gVar;
        org.apache.http.j0.a.i(rVar, "Parser");
        this.g = rVar;
    }

    private void e() {
        this.j = null;
        this.i = null;
        while (this.f12597f.hasNext()) {
            org.apache.http.d dVarC = this.f12597f.c();
            if (dVarC instanceof org.apache.http.c) {
                org.apache.http.c cVar = (org.apache.http.c) dVarC;
                org.apache.http.j0.d dVarQ = cVar.q();
                this.i = dVarQ;
                u uVar = new u(0, dVarQ.length());
                this.j = uVar;
                uVar.d(cVar.c());
                return;
            }
            String value = dVarC.getValue();
            if (value != null) {
                org.apache.http.j0.d dVar = new org.apache.http.j0.d(value.length());
                this.i = dVar;
                dVar.b(value);
                this.j = new u(0, this.i.length());
                return;
            }
        }
    }

    private void f() {
        while (true) {
            if (!this.f12597f.hasNext() && this.j == null) {
                return;
            }
            u uVar = this.j;
            if (uVar == null || uVar.a()) {
                e();
            }
            if (this.j != null) {
                while (!this.j.a()) {
                    org.apache.http.e eVarB = this.g.b(this.i, this.j);
                    if (eVarB.getName().length() != 0 || eVarB.getValue() != null) {
                        this.h = eVarB;
                        return;
                    }
                }
                if (this.j.a()) {
                    this.j = null;
                    this.i = null;
                }
            }
        }
    }

    @Override // org.apache.http.f
    public org.apache.http.e b() throws NoSuchElementException {
        if (this.h == null) {
            f();
        }
        org.apache.http.e eVar = this.h;
        if (eVar == null) {
            throw new NoSuchElementException("No more header elements available");
        }
        this.h = null;
        return eVar;
    }

    @Override // org.apache.http.f, java.util.Iterator
    public boolean hasNext() {
        if (this.h == null) {
            f();
        }
        return this.h != null;
    }

    @Override // java.util.Iterator
    public final Object next() throws NoSuchElementException {
        return b();
    }

    @Override // java.util.Iterator
    public void remove() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Remove not supported");
    }

    public d(org.apache.http.g gVar) {
        this(gVar, f.f12599b);
    }
}
