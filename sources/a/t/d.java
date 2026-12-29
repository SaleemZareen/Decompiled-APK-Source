package a.t;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Fade.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends j0 {

    /* JADX INFO: compiled from: Fade.java */
    class a extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f665a;

        a(d dVar, View view) {
            this.f665a = view;
        }

        @Override // a.t.m.f
        public void e(m mVar) {
            c0.g(this.f665a, 1.0f);
            c0.a(this.f665a);
            mVar.a0(this);
        }
    }

    /* JADX INFO: compiled from: Fade.java */
    private static class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f667b = false;

        b(View view) {
            this.f666a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c0.g(this.f666a, 1.0f);
            if (this.f667b) {
                this.f666a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (a.h.l.u.O(this.f666a) && this.f666a.getLayerType() == 0) {
                this.f667b = true;
                this.f666a.setLayerType(2, null);
            }
        }
    }

    public d(int i) {
        x0(i);
    }

    private Animator y0(View view, float f2, float f3) {
        if (f2 == f3) {
            return null;
        }
        c0.g(view, f2);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, c0.f664b, f3);
        objectAnimatorOfFloat.addListener(new b(view));
        a(new a(this, view));
        return objectAnimatorOfFloat;
    }

    private static float z0(s sVar, float f2) {
        Float f3;
        return (sVar == null || (f3 = (Float) sVar.f733a.get("android:fade:transitionAlpha")) == null) ? f2 : f3.floatValue();
    }

    @Override // a.t.j0, a.t.m
    public void l(s sVar) {
        super.l(sVar);
        sVar.f733a.put("android:fade:transitionAlpha", Float.valueOf(c0.c(sVar.f734b)));
    }

    @Override // a.t.j0
    public Animator t0(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        float fZ0 = z0(sVar, 0.0f);
        return y0(view, fZ0 != 1.0f ? fZ0 : 0.0f, 1.0f);
    }

    @Override // a.t.j0
    public Animator v0(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        c0.e(view);
        return y0(view, z0(sVar, 1.0f), 0.0f);
    }
}
