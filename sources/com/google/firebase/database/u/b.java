package com.google.firebase.database.u;

/* JADX INFO: compiled from: ChildKey.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements Comparable<b> {
    private static final b g = new b("[MIN_KEY]");
    private static final b h = new b("[MAX_KEY]");
    private static final b i = new b(".priority");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f9017f;

    /* JADX INFO: renamed from: com.google.firebase.database.u.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChildKey.java */
    private static class C0270b extends b {
        private final int j;

        C0270b(String str, int i) {
            super(str);
            this.j = i;
        }

        @Override // com.google.firebase.database.u.b, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(b bVar) {
            return super.compareTo(bVar);
        }

        @Override // com.google.firebase.database.u.b
        public String toString() {
            return "IntegerChildName(\"" + ((b) this).f9017f + "\")";
        }

        @Override // com.google.firebase.database.u.b
        protected int u() {
            return this.j;
        }

        @Override // com.google.firebase.database.u.b
        protected boolean v() {
            return true;
        }
    }

    public static b i(String str) {
        Integer numK = com.google.firebase.database.s.h0.l.k(str);
        if (numK != null) {
            return new C0270b(str, numK.intValue());
        }
        if (str.equals(".priority")) {
            return i;
        }
        com.google.firebase.database.s.h0.l.f(!str.contains("/"));
        return new b(str);
    }

    public static b k() {
        return h;
    }

    public static b m() {
        return g;
    }

    public static b p() {
        return i;
    }

    public boolean H() {
        return equals(i);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return this.f9017f.equals(((b) obj).f9017f);
    }

    public String g() {
        return this.f9017f;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public int compareTo(b bVar) {
        b bVar2;
        if (this == bVar) {
            return 0;
        }
        b bVar3 = g;
        if (this == bVar3 || bVar == (bVar2 = h)) {
            return -1;
        }
        if (bVar == bVar3 || this == bVar2) {
            return 1;
        }
        if (!v()) {
            if (bVar.v()) {
                return 1;
            }
            return this.f9017f.compareTo(bVar.f9017f);
        }
        if (!bVar.v()) {
            return -1;
        }
        int iA = com.google.firebase.database.s.h0.l.a(u(), bVar.u());
        return iA == 0 ? com.google.firebase.database.s.h0.l.a(this.f9017f.length(), bVar.f9017f.length()) : iA;
    }

    public int hashCode() {
        return this.f9017f.hashCode();
    }

    public String toString() {
        return "ChildKey(\"" + this.f9017f + "\")";
    }

    protected int u() {
        return 0;
    }

    protected boolean v() {
        return false;
    }

    private b(String str) {
        this.f9017f = str;
    }
}
