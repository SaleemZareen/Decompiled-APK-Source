package androidx.recyclerview.widget;

import android.view.View;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: ViewBoundsCheck.java */
/* JADX INFO: loaded from: classes.dex */
class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f2041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f2042b = new a();

    /* JADX INFO: compiled from: ViewBoundsCheck.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2043a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2044b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f2045c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f2046d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f2047e;

        a() {
        }

        void a(int i) {
            this.f2043a = i | this.f2043a;
        }

        boolean b() {
            int i = this.f2043a;
            if ((i & 7) != 0 && (i & (c(this.f2046d, this.f2044b) << 0)) == 0) {
                return false;
            }
            int i2 = this.f2043a;
            if ((i2 & R.styleable.AppCompatTheme_tooltipForegroundColor) != 0 && (i2 & (c(this.f2046d, this.f2045c) << 4)) == 0) {
                return false;
            }
            int i3 = this.f2043a;
            if ((i3 & 1792) != 0 && (i3 & (c(this.f2047e, this.f2044b) << 8)) == 0) {
                return false;
            }
            int i4 = this.f2043a;
            return (i4 & 28672) == 0 || (i4 & (c(this.f2047e, this.f2045c) << 12)) != 0;
        }

        int c(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        void d() {
            this.f2043a = 0;
        }

        void e(int i, int i2, int i3, int i4) {
            this.f2044b = i;
            this.f2045c = i2;
            this.f2046d = i3;
            this.f2047e = i4;
        }
    }

    /* JADX INFO: compiled from: ViewBoundsCheck.java */
    interface b {
        int a();

        int b(View view);

        int c();

        int d(View view);

        View t(int i);
    }

    v(b bVar) {
        this.f2041a = bVar;
    }

    View a(int i, int i2, int i3, int i4) {
        int iC = this.f2041a.c();
        int iA = this.f2041a.a();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewT = this.f2041a.t(i);
            this.f2042b.e(iC, iA, this.f2041a.b(viewT), this.f2041a.d(viewT));
            if (i3 != 0) {
                this.f2042b.d();
                this.f2042b.a(i3);
                if (this.f2042b.b()) {
                    return viewT;
                }
            }
            if (i4 != 0) {
                this.f2042b.d();
                this.f2042b.a(i4);
                if (this.f2042b.b()) {
                    view = viewT;
                }
            }
            i += i5;
        }
        return view;
    }

    boolean b(View view, int i) {
        this.f2042b.e(this.f2041a.c(), this.f2041a.a(), this.f2041a.b(view), this.f2041a.d(view));
        if (i == 0) {
            return false;
        }
        this.f2042b.d();
        this.f2042b.a(i);
        return this.f2042b.b();
    }
}
