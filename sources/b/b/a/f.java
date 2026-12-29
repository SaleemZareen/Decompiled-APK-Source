package b.b.a;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: BubbleShowCaseBuilder.kt */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<Activity> f2148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Drawable f2149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f2151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f2152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f2153f;
    private Integer g;
    private Integer h;
    private Integer i;
    private d.b j;
    private boolean k;
    private boolean l;
    private String m;
    private Boolean n;
    private Boolean o;
    private final ArrayList<d.a> p;
    private WeakReference<View> q;
    private g r;
    private o s;
    private ViewTreeObserver.OnGlobalLayoutListener t;

    /* JADX INFO: compiled from: BubbleShowCaseBuilder.kt */
    static final class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ d g;
        final /* synthetic */ View h;

        a(d dVar, View view) {
            this.g = dVar;
            this.h = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            this.g.K();
            this.h.getViewTreeObserver().removeOnGlobalLayoutListener(f.this.t);
        }
    }

    public f(Activity activity) {
        kotlin.n.c.f.c(activity, "activity");
        this.p = new ArrayList<>();
        this.f2148a = new WeakReference<>(activity);
    }

    private final d c() {
        if (this.n == null) {
            this.n = Boolean.TRUE;
        }
        if (this.o == null) {
            this.o = Boolean.TRUE;
        }
        return new d(this);
    }

    public final f A(o oVar) {
        kotlin.n.c.f.c(oVar, "sequenceShowCaseListener");
        this.s = oVar;
        return this;
    }

    public final d B() {
        d dVarC = c();
        WeakReference<View> weakReference = this.q;
        if (weakReference == null) {
            dVarC.K();
        } else {
            if (weakReference == null) {
                kotlin.n.c.f.f();
                throw null;
            }
            View view = weakReference.get();
            if (view == null) {
                kotlin.n.c.f.f();
                throw null;
            }
            kotlin.n.c.f.b(view, "targetView!!");
            if (view.getHeight() == 0 || view.getWidth() == 0) {
                this.t = new a(dVarC, view);
                view.getViewTreeObserver().addOnGlobalLayoutListener(this.t);
            } else {
                dVarC.K();
            }
        }
        return dVarC;
    }

    public final f C(View view) {
        kotlin.n.c.f.c(view, "targetView");
        this.q = new WeakReference<>(view);
        return this;
    }

    public final f D(String str) {
        kotlin.n.c.f.c(str, "title");
        this.f2150c = str;
        return this;
    }

    public final f b(int i) {
        this.f2153f = Integer.valueOf(i);
        return this;
    }

    public final f d(int i) {
        WeakReference<Activity> weakReference = this.f2148a;
        if (weakReference != null) {
            this.f2152e = androidx.core.content.a.f(weakReference.get(), i);
            return this;
        }
        kotlin.n.c.f.f();
        throw null;
    }

    public final WeakReference<Activity> e() {
        return this.f2148a;
    }

    public final ArrayList<d.a> f() {
        return this.p;
    }

    public final Integer g() {
        return this.f2153f;
    }

    public final g h() {
        return this.r;
    }

    public final Drawable i() {
        return this.f2152e;
    }

    public final boolean j() {
        return this.l;
    }

    public final boolean k() {
        return this.k;
    }

    public final d.b l() {
        return this.j;
    }

    public final Drawable m() {
        return this.f2149b;
    }

    public final Boolean n() {
        return this.n;
    }

    public final Boolean o() {
        return this.o;
    }

    public final o p() {
        return this.s;
    }

    public final String q() {
        return this.m;
    }

    public final String r() {
        return this.f2151d;
    }

    public final Integer s() {
        return this.i;
    }

    public final WeakReference<View> t() {
        return this.q;
    }

    public final Integer u() {
        return this.g;
    }

    public final String v() {
        return this.f2150c;
    }

    public final Integer w() {
        return this.h;
    }

    public final f x(boolean z) {
        this.n = Boolean.valueOf(z);
        return this;
    }

    public final f y(boolean z) {
        this.o = Boolean.valueOf(z);
        return this;
    }

    public final f z(g gVar) {
        kotlin.n.c.f.c(gVar, "bubbleShowCaseListener");
        this.r = gVar;
        return this;
    }
}
