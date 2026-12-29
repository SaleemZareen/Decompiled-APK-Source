package a.h.j;

import java.util.Locale;

/* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a.h.j.d f409a = new C0012e(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a.h.j.d f410b = new C0012e(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a.h.j.d f411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a.h.j.d f412d;

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class a implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final a f413b = new a(true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f414a;

        private a(boolean z) {
            this.f414a = z;
        }

        @Override // a.h.j.e.c
        public int a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            boolean z = false;
            while (i < i3) {
                int iA = e.a(Character.getDirectionality(charSequence.charAt(i)));
                if (iA != 0) {
                    if (iA != 1) {
                        continue;
                    } else if (!this.f414a) {
                        return 1;
                    }
                    i++;
                } else if (this.f414a) {
                    return 0;
                }
                z = true;
                i++;
            }
            if (z) {
                return this.f414a ? 1 : 0;
            }
            return 2;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f415a = new b();

        private b() {
        }

        @Override // a.h.j.e.c
        public int a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int iB = 2;
            while (i < i3 && iB == 2) {
                iB = e.b(Character.getDirectionality(charSequence.charAt(i)));
                i++;
            }
            return iB;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private interface c {
        int a(CharSequence charSequence, int i, int i2);
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static abstract class d implements a.h.j.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f416a;

        d(c cVar) {
            this.f416a = cVar;
        }

        private boolean c(CharSequence charSequence, int i, int i2) {
            int iA = this.f416a.a(charSequence, i, i2);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return b();
            }
            return false;
        }

        @Override // a.h.j.d
        public boolean a(CharSequence charSequence, int i, int i2) {
            if (charSequence == null || i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            }
            return this.f416a == null ? b() : c(charSequence, i, i2);
        }

        protected abstract boolean b();
    }

    /* JADX INFO: renamed from: a.h.j.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class C0012e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f417b;

        C0012e(c cVar, boolean z) {
            super(cVar);
            this.f417b = z;
        }

        @Override // a.h.j.e.d
        protected boolean b() {
            return this.f417b;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class f extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f f418b = new f();

        f() {
            super(null);
        }

        @Override // a.h.j.e.d
        protected boolean b() {
            return a.h.j.f.b(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f415a;
        f411c = new C0012e(bVar, false);
        f412d = new C0012e(bVar, true);
        a aVar = a.f413b;
        f fVar = f.f418b;
    }

    static int a(int i) {
        if (i != 0) {
            return (i == 1 || i == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i) {
        if (i != 0) {
            if (i == 1 || i == 2) {
                return 0;
            }
            switch (i) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
