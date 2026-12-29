package com.google.firebase.database.u;

import java.util.Comparator;

/* JADX INFO: compiled from: Index.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class h implements Comparator<m> {
    public static h b(String str) {
        if (str.equals(".value")) {
            return u.j();
        }
        if (str.equals(".key")) {
            return j.j();
        }
        if (str.equals(".priority")) {
            throw new IllegalStateException("queryDefinition shouldn't ever be .priority since it's the default");
        }
        return new p(new com.google.firebase.database.s.l(str));
    }

    public int a(m mVar, m mVar2, boolean z) {
        return z ? compare(mVar2, mVar) : compare(mVar, mVar2);
    }

    public abstract String c();

    public boolean d(n nVar, n nVar2) {
        return compare(new m(b.m(), nVar), new m(b.m(), nVar2)) != 0;
    }

    public abstract boolean e(n nVar);

    public abstract m f(b bVar, n nVar);

    public abstract m g();

    public m h() {
        return m.b();
    }
}
