package e.m0.h;

import e.b0;
import e.j0;

/* JADX INFO: compiled from: RealResponseBody.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends j0 {
    private final String g;
    private final long h;
    private final f.e i;

    public h(String str, long j, f.e eVar) {
        this.g = str;
        this.h = j;
        this.i = eVar;
    }

    @Override // e.j0
    public long d() {
        return this.h;
    }

    @Override // e.j0
    public b0 f() {
        String str = this.g;
        if (str != null) {
            return b0.c(str);
        }
        return null;
    }

    @Override // e.j0
    public f.e i() {
        return this.i;
    }
}
