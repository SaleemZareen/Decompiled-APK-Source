package jxl.write;

import jxl.biff.t;

/* JADX INFO: compiled from: DateFormats.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f12191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f12192b;

    /* JADX INFO: compiled from: DateFormats.java */
    private static class a implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f12193a;

        public a(int i, String str) {
            this.f12193a = i;
        }

        @Override // jxl.biff.t
        public boolean a() {
            return true;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return (obj instanceof a) && this.f12193a == ((a) obj).f12193a;
        }

        @Override // jxl.biff.t
        public void g(int i) {
        }

        public int hashCode() {
            return this.f12193a;
        }

        @Override // jxl.biff.t
        public boolean k() {
            return true;
        }

        @Override // jxl.biff.t
        public int n() {
            return this.f12193a;
        }
    }

    static {
        a aVar = new a(14, "M/d/yy");
        f12191a = aVar;
        f12192b = aVar;
    }
}
