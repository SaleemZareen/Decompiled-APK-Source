package com.fasterxml.jackson.core.m;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonProcessingException;

/* JADX INFO: compiled from: JsonWriteContext.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends com.fasterxml.jackson.core.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final e f4290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected b f4291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected e f4292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f4293f;
    protected boolean g;

    protected e(int i, e eVar, b bVar) {
        this.f4246a = i;
        this.f4290c = eVar;
        this.f4291d = bVar;
        this.f4247b = -1;
    }

    private final void h(b bVar, String str) throws JsonProcessingException {
        if (bVar.c(str)) {
            Object objB = bVar.b();
            throw new JsonGenerationException("Duplicate field '" + str + "'", objB instanceof com.fasterxml.jackson.core.c ? (com.fasterxml.jackson.core.c) objB : null);
        }
    }

    public static e l(b bVar) {
        return new e(0, null, bVar);
    }

    @Override // com.fasterxml.jackson.core.f
    public final String b() {
        return this.f4293f;
    }

    public e i() {
        return this.f4290c;
    }

    public e j() {
        e eVar = this.f4292e;
        if (eVar != null) {
            eVar.m(1);
            return eVar;
        }
        b bVar = this.f4291d;
        e eVar2 = new e(1, this, bVar == null ? null : bVar.a());
        this.f4292e = eVar2;
        return eVar2;
    }

    public e k() {
        e eVar = this.f4292e;
        if (eVar != null) {
            eVar.m(2);
            return eVar;
        }
        b bVar = this.f4291d;
        e eVar2 = new e(2, this, bVar == null ? null : bVar.a());
        this.f4292e = eVar2;
        return eVar2;
    }

    protected e m(int i) {
        this.f4246a = i;
        this.f4247b = -1;
        this.f4293f = null;
        this.g = false;
        b bVar = this.f4291d;
        if (bVar != null) {
            bVar.d();
        }
        return this;
    }

    public int n(String str) throws JsonProcessingException {
        if (this.f4246a != 2 || this.g) {
            return 4;
        }
        this.g = true;
        this.f4293f = str;
        b bVar = this.f4291d;
        if (bVar != null) {
            h(bVar, str);
        }
        return this.f4247b < 0 ? 0 : 1;
    }

    public int o() {
        int i = this.f4246a;
        if (i == 2) {
            if (!this.g) {
                return 5;
            }
            this.g = false;
            this.f4247b++;
            return 2;
        }
        if (i == 1) {
            int i2 = this.f4247b;
            this.f4247b = i2 + 1;
            return i2 < 0 ? 0 : 1;
        }
        int i3 = this.f4247b + 1;
        this.f4247b = i3;
        return i3 == 0 ? 0 : 3;
    }
}
