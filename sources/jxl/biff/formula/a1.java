package jxl.biff.formula;

/* JADX INFO: compiled from: StringFunction.java */
/* JADX INFO: loaded from: classes2.dex */
class a1 extends c1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private w f11771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f11772f;

    static {
        jxl.common.b.a(a1.class);
    }

    a1(String str) {
        this.f11772f = str.substring(0, str.length() - 1);
    }

    w j(jxl.j jVar) {
        if (this.f11771e == null) {
            this.f11771e = w.c(this.f11772f, jVar);
        }
        return this.f11771e;
    }
}
