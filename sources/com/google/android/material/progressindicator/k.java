package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import java.util.Arrays;

/* JADX INFO: compiled from: LinearIndeterminateDisjointAnimatorDelegate.java */
/* JADX INFO: loaded from: classes.dex */
final class k extends g<ObjectAnimator> {
    private static final int[] l = {533, 567, 850, 750};
    private static final int[] m = {1267, com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS, 333, 0};
    private static final Property<k, Float> n = new b(Float.class, "animationFraction");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f7554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Interpolator[] f7555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f7556f;
    private int g;
    private boolean h;
    private float i;
    private boolean j;
    a.u.a.a.b k;

    /* JADX INFO: compiled from: LinearIndeterminateDisjointAnimatorDelegate.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (k.this.j) {
                k.this.f7554d.setRepeatCount(-1);
                k kVar = k.this;
                kVar.k.a(kVar.f7544a);
                k.this.j = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            k kVar = k.this;
            kVar.g = (kVar.g + 1) % k.this.f7556f.f7535c.length;
            k.this.h = true;
        }
    }

    /* JADX INFO: compiled from: LinearIndeterminateDisjointAnimatorDelegate.java */
    static class b extends Property<k, Float> {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(k kVar) {
            return Float.valueOf(kVar.q());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, Float f2) {
            kVar.u(f2.floatValue());
        }
    }

    public k(Context context, l lVar) {
        super(2);
        this.g = 0;
        this.k = null;
        this.f7556f = lVar;
        this.f7555e = new Interpolator[]{a.u.a.a.d.b(context, b.d.a.d.a.f2496c), a.u.a.a.d.b(context, b.d.a.d.a.f2497d), a.u.a.a.d.b(context, b.d.a.d.a.f2498e), a.u.a.a.d.b(context, b.d.a.d.a.f2499f)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float q() {
        return this.i;
    }

    private void r() {
        if (this.f7554d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, n, 0.0f, 1.0f);
            this.f7554d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.f7554d.setInterpolator(null);
            this.f7554d.setRepeatCount(-1);
            this.f7554d.addListener(new a());
        }
    }

    private void s() {
        if (this.h) {
            Arrays.fill(this.f7546c, b.d.a.d.r.a.a(this.f7556f.f7535c[this.g], this.f7544a.getAlpha()));
            this.h = false;
        }
    }

    private void v(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            this.f7545b[i2] = Math.max(0.0f, Math.min(1.0f, this.f7555e[i2].getInterpolation(b(i, m[i2], l[i2]))));
        }
    }

    @Override // com.google.android.material.progressindicator.g
    public void a() {
        ObjectAnimator objectAnimator = this.f7554d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.g
    public void c() {
        t();
    }

    @Override // com.google.android.material.progressindicator.g
    public void d(a.u.a.a.b bVar) {
        this.k = bVar;
    }

    @Override // com.google.android.material.progressindicator.g
    public void f() {
        if (!this.f7544a.isVisible()) {
            a();
        } else {
            this.j = true;
            this.f7554d.setRepeatCount(0);
        }
    }

    @Override // com.google.android.material.progressindicator.g
    public void g() {
        r();
        t();
        this.f7554d.start();
    }

    @Override // com.google.android.material.progressindicator.g
    public void h() {
        this.k = null;
    }

    void t() {
        this.g = 0;
        int iA = b.d.a.d.r.a.a(this.f7556f.f7535c[0], this.f7544a.getAlpha());
        int[] iArr = this.f7546c;
        iArr[0] = iA;
        iArr[1] = iA;
    }

    void u(float f2) {
        this.i = f2;
        v((int) (f2 * 1800.0f));
        s();
        this.f7544a.invalidateSelf();
    }
}
