package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.StateSet;
import java.util.ArrayList;

/* JADX INFO: compiled from: StateListAnimator.java */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<b> f7496a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f7497b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ValueAnimator f7498c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Animator.AnimatorListener f7499d = new a();

    /* JADX INFO: compiled from: StateListAnimator.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            k kVar = k.this;
            if (kVar.f7498c == animator) {
                kVar.f7498c = null;
            }
        }
    }

    /* JADX INFO: compiled from: StateListAnimator.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int[] f7501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ValueAnimator f7502b;

        b(int[] iArr, ValueAnimator valueAnimator) {
            this.f7501a = iArr;
            this.f7502b = valueAnimator;
        }
    }

    private void b() {
        ValueAnimator valueAnimator = this.f7498c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f7498c = null;
        }
    }

    private void e(b bVar) {
        ValueAnimator valueAnimator = bVar.f7502b;
        this.f7498c = valueAnimator;
        valueAnimator.start();
    }

    public void a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f7499d);
        this.f7496a.add(bVar);
    }

    public void c() {
        ValueAnimator valueAnimator = this.f7498c;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f7498c = null;
        }
    }

    public void d(int[] iArr) {
        b bVar;
        int size = this.f7496a.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                bVar = null;
                break;
            }
            bVar = this.f7496a.get(i);
            if (StateSet.stateSetMatches(bVar.f7501a, iArr)) {
                break;
            } else {
                i++;
            }
        }
        b bVar2 = this.f7497b;
        if (bVar == bVar2) {
            return;
        }
        if (bVar2 != null) {
            b();
        }
        this.f7497b = bVar;
        if (bVar != null) {
            e(bVar);
        }
    }
}
