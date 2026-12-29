package org.apache.http.conn.ssl;

/* JADX INFO: compiled from: SubjectName.java */
/* JADX INFO: loaded from: classes2.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12542b;

    h(String str, int i) {
        org.apache.http.j0.a.i(str, "Value");
        this.f12541a = str;
        org.apache.http.j0.a.j(i, "Type");
        this.f12542b = i;
    }

    public int a() {
        return this.f12542b;
    }

    public String b() {
        return this.f12541a;
    }

    public String toString() {
        return this.f12541a;
    }
}
