package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: FragmentAnim.java */
/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: compiled from: FragmentAnim.java */
    static class a implements androidx.core.os.a.InterfaceC0063a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f1598a;

        a(Fragment fragment) {
            this.f1598a = fragment;
        }

        @Override // androidx.core.os.a.InterfaceC0063a
        public void a() {
            if (this.f1598a.getAnimatingAway() != null) {
                View animatingAway = this.f1598a.getAnimatingAway();
                this.f1598a.setAnimatingAway(null);
                animatingAway.clearAnimation();
            }
            this.f1598a.setAnimator(null);
        }
    }

    /* JADX INFO: compiled from: FragmentAnim.java */
    static class b implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f1599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f1600b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ t.g f1601c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.core.os.a f1602d;

        /* JADX INFO: compiled from: FragmentAnim.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (b.this.f1600b.getAnimatingAway() != null) {
                    b.this.f1600b.setAnimatingAway(null);
                    b bVar = b.this;
                    bVar.f1601c.a(bVar.f1600b, bVar.f1602d);
                }
            }
        }

        b(ViewGroup viewGroup, Fragment fragment, t.g gVar, androidx.core.os.a aVar) {
            this.f1599a = viewGroup;
            this.f1600b = fragment;
            this.f1601c = gVar;
            this.f1602d = aVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f1599a.post(new a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: compiled from: FragmentAnim.java */
    static class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f1604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1605b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Fragment f1606c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ t.g f1607d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.core.os.a f1608e;

        c(ViewGroup viewGroup, View view, Fragment fragment, t.g gVar, androidx.core.os.a aVar) {
            this.f1604a = viewGroup;
            this.f1605b = view;
            this.f1606c = fragment;
            this.f1607d = gVar;
            this.f1608e = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f1604a.endViewTransition(this.f1605b);
            Animator animator2 = this.f1606c.getAnimator();
            this.f1606c.setAnimator(null);
            if (animator2 == null || this.f1604a.indexOfChild(this.f1605b) >= 0) {
                return;
            }
            this.f1607d.a(this.f1606c, this.f1608e);
        }
    }

    static void a(Fragment fragment, C0066d c0066d, t.g gVar) {
        View view = fragment.mView;
        ViewGroup viewGroup = fragment.mContainer;
        viewGroup.startViewTransition(view);
        androidx.core.os.a aVar = new androidx.core.os.a();
        aVar.d(new a(fragment));
        gVar.b(fragment, aVar);
        if (c0066d.f1609a != null) {
            e eVar = new e(c0066d.f1609a, viewGroup, view);
            fragment.setAnimatingAway(fragment.mView);
            eVar.setAnimationListener(new b(viewGroup, fragment, gVar, aVar));
            fragment.mView.startAnimation(eVar);
            return;
        }
        Animator animator = c0066d.f1610b;
        fragment.setAnimator(animator);
        animator.addListener(new c(viewGroup, view, fragment, gVar, aVar));
        animator.setTarget(fragment.mView);
        animator.start();
    }

    static C0066d b(Context context, androidx.fragment.app.e eVar, Fragment fragment, boolean z) {
        int iC;
        int nextTransition = fragment.getNextTransition();
        int nextAnim = fragment.getNextAnim();
        boolean z2 = false;
        fragment.setNextAnim(0);
        View viewB = eVar.b(fragment.mContainerId);
        if (viewB != null) {
            int i = a.l.b.f568b;
            if (viewB.getTag(i) != null) {
                viewB.setTag(i, null);
            }
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && viewGroup.getLayoutTransition() != null) {
            return null;
        }
        Animation animationOnCreateAnimation = fragment.onCreateAnimation(nextTransition, z, nextAnim);
        if (animationOnCreateAnimation != null) {
            return new C0066d(animationOnCreateAnimation);
        }
        Animator animatorOnCreateAnimator = fragment.onCreateAnimator(nextTransition, z, nextAnim);
        if (animatorOnCreateAnimator != null) {
            return new C0066d(animatorOnCreateAnimator);
        }
        if (nextAnim != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(nextAnim));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, nextAnim);
                    if (animationLoadAnimation != null) {
                        return new C0066d(animationLoadAnimation);
                    }
                    z2 = true;
                } catch (Resources.NotFoundException e2) {
                    throw e2;
                } catch (RuntimeException unused) {
                }
            }
            if (!z2) {
                try {
                    Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, nextAnim);
                    if (animatorLoadAnimator != null) {
                        return new C0066d(animatorLoadAnimator);
                    }
                } catch (RuntimeException e3) {
                    if (zEquals) {
                        throw e3;
                    }
                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, nextAnim);
                    if (animationLoadAnimation2 != null) {
                        return new C0066d(animationLoadAnimation2);
                    }
                }
            }
        }
        if (nextTransition != 0 && (iC = c(nextTransition, z)) >= 0) {
            return new C0066d(AnimationUtils.loadAnimation(context, iC));
        }
        return null;
    }

    private static int c(int i, boolean z) {
        if (i == 4097) {
            return z ? a.l.a.f565e : a.l.a.f566f;
        }
        if (i == 4099) {
            return z ? a.l.a.f563c : a.l.a.f564d;
        }
        if (i != 8194) {
            return -1;
        }
        return z ? a.l.a.f561a : a.l.a.f562b;
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FragmentAnim.java */
    static class C0066d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animation f1609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Animator f1610b;

        C0066d(Animation animation) {
            this.f1609a = animation;
            this.f1610b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        C0066d(Animator animator) {
            this.f1609a = null;
            this.f1610b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* JADX INFO: compiled from: FragmentAnim.java */
    private static class e extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ViewGroup f1611f;
        private final View g;
        private boolean h;
        private boolean i;
        private boolean j;

        e(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.j = true;
            this.f1611f = viewGroup;
            this.g = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation) {
            this.j = true;
            if (this.h) {
                return !this.i;
            }
            if (!super.getTransformation(j, transformation)) {
                this.h = true;
                a.h.l.r.a(this.f1611f, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.h || !this.j) {
                this.f1611f.endViewTransition(this.g);
                this.i = true;
            } else {
                this.j = false;
                this.f1611f.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation, float f2) {
            this.j = true;
            if (this.h) {
                return !this.i;
            }
            if (!super.getTransformation(j, transformation, f2)) {
                this.h = true;
                a.h.l.r.a(this.f1611f, this);
            }
            return true;
        }
    }
}
