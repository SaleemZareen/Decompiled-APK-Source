package org.apache.http.g0;

/* JADX INFO: compiled from: AbstractHttpParams.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class a implements e {
    protected a() {
    }

    @Override // org.apache.http.g0.e
    public e a(String str, int i) {
        e(str, Integer.valueOf(i));
        return this;
    }

    @Override // org.apache.http.g0.e
    public int c(String str, int i) {
        Object objH = h(str);
        return objH == null ? i : ((Integer) objH).intValue();
    }

    @Override // org.apache.http.g0.e
    public long d(String str, long j) {
        Object objH = h(str);
        return objH == null ? j : ((Long) objH).longValue();
    }

    @Override // org.apache.http.g0.e
    public boolean g(String str, boolean z) {
        Object objH = h(str);
        return objH == null ? z : ((Boolean) objH).booleanValue();
    }

    @Override // org.apache.http.g0.e
    public e i(String str, boolean z) {
        e(str, z ? Boolean.TRUE : Boolean.FALSE);
        return this;
    }

    @Override // org.apache.http.g0.e
    public e k(String str, long j) {
        e(str, Long.valueOf(j));
        return this;
    }
}
