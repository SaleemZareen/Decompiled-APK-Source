package a.h.l;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<View> f506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Runnable f507b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Runnable f508c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f509d = -1;

    /* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z f510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f511b;

        a(y yVar, z zVar, View view) {
            this.f510a = zVar;
            this.f511b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f510a.a(this.f511b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f510a.b(this.f511b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f510a.c(this.f511b);
        }
    }

    /* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
    class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b0 f512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f513b;

        b(y yVar, b0 b0Var, View view) {
            this.f512a = b0Var;
            this.f513b = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f512a.a(this.f513b);
        }
    }

    /* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
    static class c implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        y f514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f515b;

        c(y yVar) {
            this.f514a = yVar;
        }

        @Override // a.h.l.z
        public void a(View view) {
            Object tag = view.getTag(2113929216);
            z zVar = tag instanceof z ? (z) tag : null;
            if (zVar != null) {
                zVar.a(view);
            }
        }

        @Override // a.h.l.z
        @SuppressLint({"WrongConstant"})
        public void b(View view) {
            int i = this.f514a.f509d;
            if (i > -1) {
                view.setLayerType(i, null);
                this.f514a.f509d = -1;
            }
            if (Build.VERSION.SDK_INT >= 16 || !this.f515b) {
                y yVar = this.f514a;
                Runnable runnable = yVar.f508c;
                if (runnable != null) {
                    yVar.f508c = null;
                    runnable.run();
                }
                Object tag = view.getTag(2113929216);
                z zVar = tag instanceof z ? (z) tag : null;
                if (zVar != null) {
                    zVar.b(view);
                }
                this.f515b = true;
            }
        }

        @Override // a.h.l.z
        public void c(View view) {
            this.f515b = false;
            if (this.f514a.f509d > -1) {
                view.setLayerType(2, null);
            }
            y yVar = this.f514a;
            Runnable runnable = yVar.f507b;
            if (runnable != null) {
                yVar.f507b = null;
                runnable.run();
            }
            Object tag = view.getTag(2113929216);
            z zVar = tag instanceof z ? (z) tag : null;
            if (zVar != null) {
                zVar.c(view);
            }
        }
    }

    y(View view) {
        this.f506a = new WeakReference<>(view);
    }

    private void g(View view, z zVar) {
        if (zVar != null) {
            view.animate().setListener(new a(this, zVar, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public y a(float f2) {
        View view = this.f506a.get();
        if (view != null) {
            view.animate().alpha(f2);
        }
        return this;
    }

    public void b() {
        View view = this.f506a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long c() {
        View view = this.f506a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public y d(long j) {
        View view = this.f506a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    public y e(Interpolator interpolator) {
        View view = this.f506a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public y f(z zVar) {
        View view = this.f506a.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                g(view, zVar);
            } else {
                view.setTag(2113929216, zVar);
                g(view, new c(this));
            }
        }
        return this;
    }

    public y h(long j) {
        View view = this.f506a.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
        return this;
    }

    public y i(b0 b0Var) {
        View view = this.f506a.get();
        if (view != null && Build.VERSION.SDK_INT >= 19) {
            view.animate().setUpdateListener(b0Var != null ? new b(this, b0Var, view) : null);
        }
        return this;
    }

    public void j() {
        View view = this.f506a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public y k(float f2) {
        View view = this.f506a.get();
        if (view != null) {
            view.animate().translationY(f2);
        }
        return this;
    }
}
