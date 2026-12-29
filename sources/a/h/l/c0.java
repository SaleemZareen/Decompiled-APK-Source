package a.h.l;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: compiled from: WindowInsetsCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c0 f434b = new a().a().a().b().c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f435a;

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c0 f443a;

        d() {
            this(new c0((c0) null));
        }

        c0 a() {
            return this.f443a;
        }

        void b(a.h.e.b bVar) {
        }

        void c(a.h.e.b bVar) {
        }

        d(c0 c0Var) {
            this.f443a = c0Var;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class g extends f {
        g(c0 c0Var, WindowInsets windowInsets) {
            super(c0Var, windowInsets);
        }

        @Override // a.h.l.c0.i
        c0 a() {
            return c0.p(this.f444b.consumeDisplayCutout());
        }

        @Override // a.h.l.c0.i
        a.h.l.c d() {
            return a.h.l.c.a(this.f444b.getDisplayCutout());
        }

        @Override // a.h.l.c0.i
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof g) {
                return Objects.equals(this.f444b, ((g) obj).f444b);
            }
            return false;
        }

        @Override // a.h.l.c0.i
        public int hashCode() {
            return this.f444b.hashCode();
        }

        g(c0 c0Var, g gVar) {
            super(c0Var, gVar);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c0 f448a;

        i(c0 c0Var) {
            this.f448a = c0Var;
        }

        c0 a() {
            return this.f448a;
        }

        c0 b() {
            return this.f448a;
        }

        c0 c() {
            return this.f448a;
        }

        a.h.l.c d() {
            return null;
        }

        a.h.e.b e() {
            return g();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return j() == iVar.j() && i() == iVar.i() && a.h.k.c.a(g(), iVar.g()) && a.h.k.c.a(f(), iVar.f()) && a.h.k.c.a(d(), iVar.d());
        }

        a.h.e.b f() {
            return a.h.e.b.f322e;
        }

        a.h.e.b g() {
            return a.h.e.b.f322e;
        }

        c0 h(int i, int i2, int i3, int i4) {
            return c0.f434b;
        }

        public int hashCode() {
            return a.h.k.c.b(Boolean.valueOf(j()), Boolean.valueOf(i()), g(), f(), d());
        }

        boolean i() {
            return false;
        }

        boolean j() {
            return false;
        }
    }

    private c0(WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            this.f435a = new h(this, windowInsets);
            return;
        }
        if (i2 >= 28) {
            this.f435a = new g(this, windowInsets);
            return;
        }
        if (i2 >= 21) {
            this.f435a = new f(this, windowInsets);
        } else if (i2 >= 20) {
            this.f435a = new e(this, windowInsets);
        } else {
            this.f435a = new i(this);
        }
    }

    static a.h.e.b l(a.h.e.b bVar, int i2, int i3, int i4, int i5) {
        int iMax = Math.max(0, bVar.f323a - i2);
        int iMax2 = Math.max(0, bVar.f324b - i3);
        int iMax3 = Math.max(0, bVar.f325c - i4);
        int iMax4 = Math.max(0, bVar.f326d - i5);
        return (iMax == i2 && iMax2 == i3 && iMax3 == i4 && iMax4 == i5) ? bVar : a.h.e.b.a(iMax, iMax2, iMax3, iMax4);
    }

    public static c0 p(WindowInsets windowInsets) {
        a.h.k.h.c(windowInsets);
        return new c0(windowInsets);
    }

    public c0 a() {
        return this.f435a.a();
    }

    public c0 b() {
        return this.f435a.b();
    }

    public c0 c() {
        return this.f435a.c();
    }

    public a.h.e.b d() {
        return this.f435a.e();
    }

    public int e() {
        return i().f326d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c0) {
            return a.h.k.c.a(this.f435a, ((c0) obj).f435a);
        }
        return false;
    }

    public int f() {
        return i().f323a;
    }

    public int g() {
        return i().f325c;
    }

    public int h() {
        return i().f324b;
    }

    public int hashCode() {
        i iVar = this.f435a;
        if (iVar == null) {
            return 0;
        }
        return iVar.hashCode();
    }

    public a.h.e.b i() {
        return this.f435a.g();
    }

    public boolean j() {
        return !i().equals(a.h.e.b.f322e);
    }

    public c0 k(int i2, int i3, int i4, int i5) {
        return this.f435a.h(i2, i3, i4, i5);
    }

    public boolean m() {
        return this.f435a.i();
    }

    @Deprecated
    public c0 n(int i2, int i3, int i4, int i5) {
        a aVar = new a(this);
        aVar.c(a.h.e.b.a(i2, i3, i4, i5));
        return aVar.a();
    }

    public WindowInsets o() {
        i iVar = this.f435a;
        if (iVar instanceof e) {
            return ((e) iVar).f444b;
        }
        return null;
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class b extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Field f437c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static boolean f438d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static Constructor<WindowInsets> f439e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static boolean f440f = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WindowInsets f441b;

        b() {
            this.f441b = d();
        }

        private static WindowInsets d() {
            if (!f438d) {
                try {
                    f437c = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e2) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e2);
                }
                f438d = true;
            }
            Field field = f437c;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e3) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e3);
                }
            }
            if (!f440f) {
                try {
                    f439e = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e4);
                }
                f440f = true;
            }
            Constructor<WindowInsets> constructor = f439e;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e5) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e5);
                }
            }
            return null;
        }

        @Override // a.h.l.c0.d
        c0 a() {
            return c0.p(this.f441b);
        }

        @Override // a.h.l.c0.d
        void c(a.h.e.b bVar) {
            WindowInsets windowInsets = this.f441b;
            if (windowInsets != null) {
                this.f441b = windowInsets.replaceSystemWindowInsets(bVar.f323a, bVar.f324b, bVar.f325c, bVar.f326d);
            }
        }

        b(c0 c0Var) {
            this.f441b = c0Var.o();
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class c extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final WindowInsets.Builder f442b;

        c() {
            this.f442b = new WindowInsets.Builder();
        }

        @Override // a.h.l.c0.d
        c0 a() {
            return c0.p(this.f442b.build());
        }

        @Override // a.h.l.c0.d
        void b(a.h.e.b bVar) {
            this.f442b.setStableInsets(bVar.c());
        }

        @Override // a.h.l.c0.d
        void c(a.h.e.b bVar) {
            this.f442b.setSystemWindowInsets(bVar.c());
        }

        c(c0 c0Var) {
            WindowInsets.Builder builder;
            WindowInsets windowInsetsO = c0Var.o();
            if (windowInsetsO != null) {
                builder = new WindowInsets.Builder(windowInsetsO);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.f442b = builder;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class f extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private a.h.e.b f446d;

        f(c0 c0Var, WindowInsets windowInsets) {
            super(c0Var, windowInsets);
            this.f446d = null;
        }

        @Override // a.h.l.c0.i
        c0 b() {
            return c0.p(this.f444b.consumeStableInsets());
        }

        @Override // a.h.l.c0.i
        c0 c() {
            return c0.p(this.f444b.consumeSystemWindowInsets());
        }

        @Override // a.h.l.c0.i
        final a.h.e.b f() {
            if (this.f446d == null) {
                this.f446d = a.h.e.b.a(this.f444b.getStableInsetLeft(), this.f444b.getStableInsetTop(), this.f444b.getStableInsetRight(), this.f444b.getStableInsetBottom());
            }
            return this.f446d;
        }

        @Override // a.h.l.c0.i
        boolean i() {
            return this.f444b.isConsumed();
        }

        f(c0 c0Var, f fVar) {
            super(c0Var, fVar);
            this.f446d = null;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class h extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private a.h.e.b f447e;

        h(c0 c0Var, WindowInsets windowInsets) {
            super(c0Var, windowInsets);
            this.f447e = null;
        }

        @Override // a.h.l.c0.i
        a.h.e.b e() {
            if (this.f447e == null) {
                this.f447e = a.h.e.b.b(this.f444b.getMandatorySystemGestureInsets());
            }
            return this.f447e;
        }

        @Override // a.h.l.c0.e, a.h.l.c0.i
        c0 h(int i, int i2, int i3, int i4) {
            return c0.p(this.f444b.inset(i, i2, i3, i4));
        }

        h(c0 c0Var, h hVar) {
            super(c0Var, hVar);
            this.f447e = null;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class e extends i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final WindowInsets f444b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private a.h.e.b f445c;

        e(c0 c0Var, WindowInsets windowInsets) {
            super(c0Var);
            this.f445c = null;
            this.f444b = windowInsets;
        }

        @Override // a.h.l.c0.i
        final a.h.e.b g() {
            if (this.f445c == null) {
                this.f445c = a.h.e.b.a(this.f444b.getSystemWindowInsetLeft(), this.f444b.getSystemWindowInsetTop(), this.f444b.getSystemWindowInsetRight(), this.f444b.getSystemWindowInsetBottom());
            }
            return this.f445c;
        }

        @Override // a.h.l.c0.i
        c0 h(int i, int i2, int i3, int i4) {
            a aVar = new a(c0.p(this.f444b));
            aVar.c(c0.l(g(), i, i2, i3, i4));
            aVar.b(c0.l(f(), i, i2, i3, i4));
            return aVar.a();
        }

        @Override // a.h.l.c0.i
        boolean j() {
            return this.f444b.isRound();
        }

        e(c0 c0Var, e eVar) {
            this(c0Var, new WindowInsets(eVar.f444b));
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f436a;

        public a() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                this.f436a = new c();
            } else if (i >= 20) {
                this.f436a = new b();
            } else {
                this.f436a = new d();
            }
        }

        public c0 a() {
            return this.f436a.a();
        }

        public a b(a.h.e.b bVar) {
            this.f436a.b(bVar);
            return this;
        }

        public a c(a.h.e.b bVar) {
            this.f436a.c(bVar);
            return this;
        }

        public a(c0 c0Var) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                this.f436a = new c(c0Var);
            } else if (i >= 20) {
                this.f436a = new b(c0Var);
            } else {
                this.f436a = new d(c0Var);
            }
        }
    }

    public c0(c0 c0Var) {
        if (c0Var != null) {
            i iVar = c0Var.f435a;
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29 && (iVar instanceof h)) {
                this.f435a = new h(this, (h) iVar);
                return;
            }
            if (i2 >= 28 && (iVar instanceof g)) {
                this.f435a = new g(this, (g) iVar);
                return;
            }
            if (i2 >= 21 && (iVar instanceof f)) {
                this.f435a = new f(this, (f) iVar);
                return;
            } else if (i2 >= 20 && (iVar instanceof e)) {
                this.f435a = new e(this, (e) iVar);
                return;
            } else {
                this.f435a = new i(this);
                return;
            }
        }
        this.f435a = new i(this);
    }
}
