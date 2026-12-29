package com.fasterxml.jackson.core.m;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonProcessingException;

/* JADX INFO: compiled from: JsonReadContext.java */
/* JADX INFO: loaded from: classes.dex */
public final class d extends com.fasterxml.jackson.core.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final d f4286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected b f4287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected d f4288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f4289f;
    protected int g;
    protected int h;

    public d(d dVar, b bVar, int i, int i2, int i3) {
        this.f4286c = dVar;
        this.f4287d = bVar;
        this.f4246a = i;
        this.g = i2;
        this.h = i3;
        this.f4247b = -1;
    }

    private void h(b bVar, String str) throws JsonProcessingException {
        if (bVar.c(str)) {
            Object objB = bVar.b();
            throw new JsonParseException(objB instanceof com.fasterxml.jackson.core.e ? (com.fasterxml.jackson.core.e) objB : null, "Duplicate field '" + str + "'");
        }
    }

    public static d l(b bVar) {
        return new d(null, bVar, 0, 1, 0);
    }

    @Override // com.fasterxml.jackson.core.f
    public String b() {
        return this.f4289f;
    }

    public d i() {
        return this.f4286c;
    }

    public d j(int i, int i2) {
        d dVar = this.f4288e;
        if (dVar == null) {
            b bVar = this.f4287d;
            dVar = new d(this, bVar == null ? null : bVar.a(), 1, i, i2);
            this.f4288e = dVar;
        } else {
            dVar.p(1, i, i2);
        }
        return dVar;
    }

    public d k(int i, int i2) {
        d dVar = this.f4288e;
        if (dVar != null) {
            dVar.p(2, i, i2);
            return dVar;
        }
        b bVar = this.f4287d;
        d dVar2 = new d(this, bVar == null ? null : bVar.a(), 2, i, i2);
        this.f4288e = dVar2;
        return dVar2;
    }

    public boolean m() {
        int i = this.f4247b + 1;
        this.f4247b = i;
        return this.f4246a != 0 && i > 0;
    }

    public d n() {
        return this.f4286c;
    }

    public com.fasterxml.jackson.core.d o(Object obj) {
        return new com.fasterxml.jackson.core.d(obj, -1L, this.g, this.h);
    }

    protected void p(int i, int i2, int i3) {
        this.f4246a = i;
        this.f4247b = -1;
        this.g = i2;
        this.h = i3;
        this.f4289f = null;
        b bVar = this.f4287d;
        if (bVar != null) {
            bVar.d();
        }
    }

    public void q(String str) throws JsonProcessingException {
        this.f4289f = str;
        b bVar = this.f4287d;
        if (bVar != null) {
            h(bVar, str);
        }
    }
}
