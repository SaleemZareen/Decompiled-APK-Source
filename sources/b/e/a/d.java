package b.e.a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.TypeCastException;

/* JADX INFO: compiled from: Spotlight.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.e.a.e f2806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f[] f2807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f2808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TimeInterpolator f2809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ViewGroup f2810f;
    private final b.e.a.a g;

    /* JADX INFO: compiled from: Spotlight.kt */
    public static final class a {
        private static final long h = TimeUnit.SECONDS.toMillis(1);
        private static final DecelerateInterpolator i = new DecelerateInterpolator(2.0f);
        private static final int j = b.e.a.c.f2804a;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f[] f2811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f2812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TimeInterpolator f2813c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f2814d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ViewGroup f2815e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private b.e.a.a f2816f;
        private final Activity g;

        public a(Activity activity) {
            kotlin.n.c.f.c(activity, "activity");
            this.g = activity;
            this.f2812b = h;
            this.f2813c = i;
            this.f2814d = j;
        }

        public final d a() {
            b.e.a.e eVar = new b.e.a.e(this.g, null, 0, this.f2814d);
            f[] fVarArr = this.f2811a;
            if (fVarArr == null) {
                throw new IllegalArgumentException("targets should not be null. ".toString());
            }
            ViewGroup viewGroup = this.f2815e;
            if (viewGroup == null) {
                Window window = this.g.getWindow();
                kotlin.n.c.f.b(window, "activity.window");
                View decorView = window.getDecorView();
                if (decorView == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
                }
                viewGroup = (ViewGroup) decorView;
            }
            return new d(eVar, fVarArr, this.f2812b, this.f2813c, viewGroup, this.f2816f, null);
        }

        public final a b(int i2) {
            this.f2814d = i2;
            return this;
        }

        public final a c(b.e.a.a aVar) {
            kotlin.n.c.f.c(aVar, "listener");
            this.f2816f = aVar;
            return this;
        }

        public final a d(List<f> list) {
            kotlin.n.c.f.c(list, "targets");
            Object[] array = list.toArray(new f[0]);
            if (array == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            this.f2811a = (f[]) array;
            return this;
        }
    }

    /* JADX INFO: compiled from: Spotlight.kt */
    public static final class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            kotlin.n.c.f.c(animator, "animation");
            d.this.f2806b.removeAllViews();
            d.this.f2810f.removeView(d.this.f2806b);
            b.e.a.a aVar = d.this.g;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    /* JADX INFO: compiled from: Spotlight.kt */
    public static final class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f2818a;

        c(f fVar) {
            this.f2818a = fVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            kotlin.n.c.f.c(animator, "animation");
            b.e.a.b bVarC = this.f2818a.c();
            if (bVarC != null) {
                bVarC.b();
            }
        }
    }

    /* JADX INFO: renamed from: b.e.a.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Spotlight.kt */
    public static final class C0101d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2820b;

        /* JADX INFO: renamed from: b.e.a.d$d$a */
        /* JADX INFO: compiled from: Spotlight.kt */
        public static final class a extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ f f2821a;

            a(f fVar) {
                this.f2821a = fVar;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                kotlin.n.c.f.c(animator, "animation");
                b.e.a.b bVarC = this.f2821a.c();
                if (bVarC != null) {
                    bVarC.b();
                }
            }
        }

        C0101d(int i) {
            this.f2820b = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            kotlin.n.c.f.c(animator, "animation");
            b.e.a.b bVarC = d.this.f2807c[d.this.f2805a].c();
            if (bVarC != null) {
                bVarC.a();
            }
            if (this.f2820b >= d.this.f2807c.length) {
                d.this.j();
                return;
            }
            f[] fVarArr = d.this.f2807c;
            int i = this.f2820b;
            f fVar = fVarArr[i];
            d.this.f2805a = i;
            d.this.f2806b.d(fVar, new a(fVar));
        }
    }

    /* JADX INFO: compiled from: Spotlight.kt */
    public static final class e extends AnimatorListenerAdapter {
        e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            kotlin.n.c.f.c(animator, "animation");
            d.this.l(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            kotlin.n.c.f.c(animator, "animation");
            b.e.a.a aVar = d.this.g;
            if (aVar != null) {
                aVar.b();
            }
        }
    }

    private d(b.e.a.e eVar, f[] fVarArr, long j, TimeInterpolator timeInterpolator, ViewGroup viewGroup, b.e.a.a aVar) {
        this.f2806b = eVar;
        this.f2807c = fVarArr;
        this.f2808d = j;
        this.f2809e = timeInterpolator;
        this.f2810f = viewGroup;
        this.g = aVar;
        this.f2805a = -1;
        viewGroup.addView(eVar, -1, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        this.f2806b.a(this.f2808d, this.f2809e, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(int i) {
        if (this.f2805a != -1) {
            this.f2806b.b(new C0101d(i));
            return;
        }
        f fVar = this.f2807c[i];
        this.f2805a = i;
        this.f2806b.d(fVar, new c(fVar));
    }

    private final void n() {
        this.f2806b.c(this.f2808d, this.f2809e, new e());
    }

    public final void i() {
        j();
    }

    public final void k() {
        l(this.f2805a + 1);
    }

    public final void m() {
        n();
    }

    public /* synthetic */ d(b.e.a.e eVar, f[] fVarArr, long j, TimeInterpolator timeInterpolator, ViewGroup viewGroup, b.e.a.a aVar, kotlin.n.c.d dVar) {
        this(eVar, fVarArr, j, timeInterpolator, viewGroup, aVar);
    }
}
