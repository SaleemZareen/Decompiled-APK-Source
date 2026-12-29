package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import java.util.Arrays;

/* JADX INFO: compiled from: LinearIndeterminateContiguousAnimatorDelegate.java */
/* JADX INFO: loaded from: classes.dex */
final class j extends g<ObjectAnimator> {
    private static final Property<j, Float> j = new b(Float.class, "animationFraction");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f7550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a.m.a.a.b f7551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f7552f;
    private int g;
    private boolean h;
    private float i;

    /* JADX INFO: compiled from: LinearIndeterminateContiguousAnimatorDelegate.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            j jVar = j.this;
            jVar.g = (jVar.g + 1) % j.this.f7552f.f7535c.length;
            j.this.h = true;
        }
    }

    /* JADX INFO: compiled from: LinearIndeterminateContiguousAnimatorDelegate.java */
    static class b extends Property<j, Float> {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(j jVar) {
            return Float.valueOf(jVar.n());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(j jVar, Float f2) {
            jVar.r(f2.floatValue());
        }
    }

    public j(l lVar) {
        super(3);
        this.g = 1;
        this.f7552f = lVar;
        this.f7551e = new a.m.a.a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float n() {
        return this.i;
    }

    private void o() {
        if (this.f7550d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, j, 0.0f, 1.0f);
            this.f7550d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.f7550d.setInterpolator(null);
            this.f7550d.setRepeatCount(-1);
            this.f7550d.addListener(new a());
        }
    }

    private void p() {
        if (!this.h || this.f7545b[3] >= 1.0f) {
            return;
        }
        int[] iArr = this.f7546c;
        iArr[2] = iArr[1];
        iArr[1] = iArr[0];
        iArr[0] = b.d.a.d.r.a.a(this.f7552f.f7535c[this.g], this.f7544a.getAlpha());
        this.h = false;
    }

    private void s(int i) {
        this.f7545b[0] = 0.0f;
        float fB = b(i, 0, 667);
        float[] fArr = this.f7545b;
        float interpolation = this.f7551e.getInterpolation(fB);
        fArr[2] = interpolation;
        fArr[1] = interpolation;
        float[] fArr2 = this.f7545b;
        float interpolation2 = this.f7551e.getInterpolation(fB + 0.49925038f);
        fArr2[4] = interpolation2;
        fArr2[3] = interpolation2;
        this.f7545b[5] = 1.0f;
    }

    @Override // com.google.android.material.progressindicator.g
    public void a() {
        ObjectAnimator objectAnimator = this.f7550d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.g
    public void c() {
        q();
    }

    @Override // com.google.android.material.progressindicator.g
    public void d(a.u.a.a.b bVar) {
    }

    @Override // com.google.android.material.progressindicator.g
    public void f() {
    }

    @Override // com.google.android.material.progressindicator.g
    public void g() {
        o();
        q();
        this.f7550d.start();
    }

    @Override // com.google.android.material.progressindicator.g
    public void h() {
    }

    void q() {
        this.h = true;
        this.g = 1;
        Arrays.fill(this.f7546c, b.d.a.d.r.a.a(this.f7552f.f7535c[0], this.f7544a.getAlpha()));
    }

    void r(float f2) {
        this.i = f2;
        s((int) (f2 * 333.0f));
        p();
        this.f7544a.invalidateSelf();
    }
}
