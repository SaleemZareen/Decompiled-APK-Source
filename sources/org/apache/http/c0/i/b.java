package org.apache.http.c0.i;

/* JADX INFO: compiled from: FormBodyPart.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f12451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final org.apache.http.c0.i.l.b f12452c;

    public b(String str, org.apache.http.c0.i.l.b bVar) {
        org.apache.http.j0.a.i(str, "Name");
        org.apache.http.j0.a.i(bVar, "Body");
        this.f12450a = str;
        this.f12452c = bVar;
        this.f12451b = new c();
        b(bVar);
        c(bVar);
        d(bVar);
    }

    public void a(String str, String str2) {
        org.apache.http.j0.a.i(str, "Field name");
        this.f12451b.b(new i(str, str2));
    }

    protected void b(org.apache.http.c0.i.l.b bVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("form-data; name=\"");
        sb.append(g());
        sb.append("\"");
        if (bVar.f() != null) {
            sb.append("; filename=\"");
            sb.append(bVar.f());
            sb.append("\"");
        }
        a("Content-Disposition", sb.toString());
    }

    protected void c(org.apache.http.c0.i.l.b bVar) {
        org.apache.http.c0.f fVarG = bVar instanceof org.apache.http.c0.i.l.a ? ((org.apache.http.c0.i.l.a) bVar).g() : null;
        if (fVarG != null) {
            a("Content-Type", fVarG.toString());
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(bVar.e());
        if (bVar.d() != null) {
            sb.append("; charset=");
            sb.append(bVar.d());
        }
        a("Content-Type", sb.toString());
    }

    protected void d(org.apache.http.c0.i.l.b bVar) {
        a("Content-Transfer-Encoding", bVar.b());
    }

    public org.apache.http.c0.i.l.b e() {
        return this.f12452c;
    }

    public c f() {
        return this.f12451b;
    }

    public String g() {
        return this.f12450a;
    }
}
