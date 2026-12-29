package com.google.firebase.database.u;

/* JADX INFO: compiled from: StringNode.java */
/* JADX INFO: loaded from: classes.dex */
public class t extends k<t> {
    private final String h;

    /* JADX INFO: compiled from: StringNode.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9049a;

        static {
            int[] iArr = new int[n.b.values().length];
            f9049a = iArr;
            try {
                iArr[n.b.V1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9049a[n.b.V2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public t(String str, n nVar) {
        super(nVar);
        this.h = str;
    }

    @Override // com.google.firebase.database.u.k
    protected k.b L() {
        return k.b.String;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.firebase.database.u.k
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public int H(t tVar) {
        return this.h.compareTo(tVar.h);
    }

    @Override // com.google.firebase.database.u.n
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public t A0(n nVar) {
        return new t(this.h, nVar);
    }

    @Override // com.google.firebase.database.u.n
    public String U1(n.b bVar) {
        int i = a.f9049a[bVar.ordinal()];
        if (i == 1) {
            return M(bVar) + "string:" + this.h;
        }
        if (i != 2) {
            throw new IllegalArgumentException("Invalid hash version for string node: " + bVar);
        }
        return M(bVar) + "string:" + com.google.firebase.database.s.h0.l.j(this.h);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.h.equals(tVar.h) && this.f9035f.equals(tVar.f9035f);
    }

    @Override // com.google.firebase.database.u.n
    public Object getValue() {
        return this.h;
    }

    public int hashCode() {
        return this.h.hashCode() + this.f9035f.hashCode();
    }
}
