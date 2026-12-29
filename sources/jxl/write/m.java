package jxl.write;

import java.io.IOException;

/* JADX INFO: compiled from: WritableWorkbook.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f12203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f12204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f12205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f12206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f12207e;

    static {
        j.b bVar = j.o;
        j jVar = new j(bVar);
        f12203a = jVar;
        j jVar2 = new j(bVar, 10, j.p, false, jxl.k.m.f11979d, jxl.k.e.h);
        f12204b = jVar2;
        f12205c = new i(jVar, f.f12194a);
        f12206d = new i(jVar2);
        f12207e = new i(new b(";;;"));
    }

    protected m() {
    }

    public abstract void f() throws WriteException, IOException;

    public abstract l g(String str, int i);

    public abstract void h() throws IOException;
}
