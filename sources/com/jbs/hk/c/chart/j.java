package com.jbs.hk.c.chart;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Handler;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.ScaleAnimation;
import com.jbs.hk.c.database.Hkb_category;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: C4093h.java */
/* JADX INFO: loaded from: classes2.dex */
public class j extends View implements h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Handler f10143f;
    public long g;
    private i h;
    private AnimationSet i;
    private b j;

    /* JADX INFO: compiled from: C4093h.java */
    private class a implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public h f10144a;

        /* JADX INFO: renamed from: com.jbs.hk.c.chart.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: C4093h.java */
        class RunnableC0300a implements Runnable {
            RunnableC0300a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f10144a.a();
            }
        }

        public a(h hVar) {
            this.f10144a = hVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            j jVar = j.this;
            jVar.f10143f.postDelayed(new RunnableC0300a(), (jVar.g * 2) / 3);
        }
    }

    /* JADX INFO: compiled from: C4093h.java */
    public interface b {
        void a(float f2, float f3, float f4);
    }

    public j(Context context, long j) {
        super(context);
        this.f10143f = new Handler();
        AnimationSet animationSet = new AnimationSet(true);
        this.i = animationSet;
        this.g = j;
        animationSet.setDuration(j * 2);
        this.i.setInterpolator(new DecelerateInterpolator());
        this.i.addAnimation(new ScaleAnimation(0.5f, 1.0f, 0.5f, 1.0f, 1, 0.5f, 1, 0.5f));
        this.i.addAnimation(new AlphaAnimation(0.0f, 1.0f));
    }

    @Override // com.jbs.hk.c.chart.h
    public void a() {
        setVisibility(0);
        startAnimation(this.i);
    }

    public void b() {
        animate().setInterpolator(new DecelerateInterpolator()).setDuration(this.g).scaleX(1.15f).scaleY(1.15f);
    }

    public void c(int i, ArrayList<com.jbs.hk.c.chart.b> arrayList, e eVar, List<Hkb_category> list) {
        i iVar = new i(eVar);
        this.h = iVar;
        iVar.h(i, arrayList, list);
    }

    public void d() {
        animate().setInterpolator(new DecelerateInterpolator()).setDuration(this.g).scaleX(1.0f).scaleY(1.0f);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.h.i(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.h.a(i, i2);
        this.h.b();
        b bVar = this.j;
        if (bVar != null) {
            bVar.a(this.h.k(), this.h.l(), this.h.j());
        }
    }

    public void setObserverAnimation(h hVar) {
        this.i.setAnimationListener(new a(hVar));
    }

    public void setOnSizeChangedListener(b bVar) {
        this.j = bVar;
    }
}
