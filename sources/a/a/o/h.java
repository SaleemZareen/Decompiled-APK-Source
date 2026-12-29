package a.a.o;

import a.h.l.a0;
import a.h.l.y;
import a.h.l.z;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: ViewPropertyAnimatorCompatSet.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Interpolator f121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    z f122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f123e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f120b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a0 f124f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList<y> f119a = new ArrayList<>();

    /* JADX INFO: compiled from: ViewPropertyAnimatorCompatSet.java */
    class a extends a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f125a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f126b = 0;

        a() {
        }

        @Override // a.h.l.z
        public void b(View view) {
            int i = this.f126b + 1;
            this.f126b = i;
            if (i == h.this.f119a.size()) {
                z zVar = h.this.f122d;
                if (zVar != null) {
                    zVar.b(null);
                }
                d();
            }
        }

        @Override // a.h.l.a0, a.h.l.z
        public void c(View view) {
            if (this.f125a) {
                return;
            }
            this.f125a = true;
            z zVar = h.this.f122d;
            if (zVar != null) {
                zVar.c(null);
            }
        }

        void d() {
            this.f126b = 0;
            this.f125a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f123e) {
            Iterator<y> it = this.f119a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.f123e = false;
        }
    }

    void b() {
        this.f123e = false;
    }

    public h c(y yVar) {
        if (!this.f123e) {
            this.f119a.add(yVar);
        }
        return this;
    }

    public h d(y yVar, y yVar2) {
        this.f119a.add(yVar);
        yVar2.h(yVar.c());
        this.f119a.add(yVar2);
        return this;
    }

    public h e(long j) {
        if (!this.f123e) {
            this.f120b = j;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f123e) {
            this.f121c = interpolator;
        }
        return this;
    }

    public h g(z zVar) {
        if (!this.f123e) {
            this.f122d = zVar;
        }
        return this;
    }

    public void h() {
        if (this.f123e) {
            return;
        }
        for (y yVar : this.f119a) {
            long j = this.f120b;
            if (j >= 0) {
                yVar.d(j);
            }
            Interpolator interpolator = this.f121c;
            if (interpolator != null) {
                yVar.e(interpolator);
            }
            if (this.f122d != null) {
                yVar.f(this.f124f);
            }
            yVar.j();
        }
        this.f123e = true;
    }
}
