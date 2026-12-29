package com.skydoves.balloon;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Build;
import android.view.View;
import android.view.ViewAnimationUtils;
import kotlin.l;
import kotlin.n.c.f;

/* JADX INFO: compiled from: ViewExtension.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: compiled from: ViewExtension.kt */
    public static final class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.n.b.a f11348a;

        a(kotlin.n.b.a aVar) {
            this.f11348a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            this.f11348a.a();
        }
    }

    public static final void a(View view, kotlin.n.b.a<l> aVar) {
        f.c(view, "$this$circularUnRevealed");
        f.c(aVar, "doAfterFinish");
        if (Build.VERSION.SDK_INT >= 21) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, (view.getLeft() + view.getRight()) / 2, (view.getTop() + view.getBottom()) / 2, Math.max(view.getWidth(), view.getHeight()), 0.0f);
            animatorCreateCircularReveal.setDuration(500L);
            animatorCreateCircularReveal.start();
            animatorCreateCircularReveal.addListener(new a(aVar));
        }
    }
}
