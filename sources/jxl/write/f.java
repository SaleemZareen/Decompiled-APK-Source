package jxl.write;

import jxl.biff.t;

/* JADX INFO: compiled from: NumberFormats.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f12194a = new a(0, "#");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f12195b = new a(9, "0%");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f12196c = new a(41, "#,##0;(#,##0)");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f12197d = new a(42, "#,##0;(#,##0)");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t f12198e = new a(43, "#,##0.00;(#,##0.00)");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t f12199f = new a(44, "#,##0.00;(#,##0.00)");

    /* JADX INFO: compiled from: NumberFormats.java */
    private static class a implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f12200a;

        public a(int i, String str) {
            this.f12200a = i;
        }

        @Override // jxl.biff.t
        public boolean a() {
            return true;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return (obj instanceof a) && this.f12200a == ((a) obj).f12200a;
        }

        @Override // jxl.biff.t
        public void g(int i) {
        }

        public int hashCode() {
            return this.f12200a;
        }

        @Override // jxl.biff.t
        public boolean k() {
            return true;
        }

        @Override // jxl.biff.t
        public int n() {
            return this.f12200a;
        }
    }
}
