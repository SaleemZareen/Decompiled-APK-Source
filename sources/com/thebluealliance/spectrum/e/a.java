package com.thebluealliance.spectrum.e;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* JADX INFO: compiled from: ColorItem.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private EventBus f11362f;
    private ImageView g;
    private int h;
    private boolean i;
    private int j;

    /* JADX INFO: renamed from: com.thebluealliance.spectrum.e.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ColorItem.java */
    /* JADX INFO: loaded from: classes2.dex */
    class C0348a extends AnimatorListenerAdapter {
        C0348a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.setItemCheckmarkAttributes(1.0f);
        }
    }

    /* JADX INFO: compiled from: ColorItem.java */
    /* JADX INFO: loaded from: classes2.dex */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.g.setVisibility(4);
            a.this.setItemCheckmarkAttributes(0.0f);
        }
    }

    public a(Context context, int i, boolean z, EventBus eventBus) {
        super(context);
        this.i = false;
        this.j = 0;
        this.h = i;
        this.i = z;
        this.f11362f = eventBus;
        e();
        setChecked(this.i);
    }

    private Drawable c() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        int i = this.j;
        if (i != 0) {
            gradientDrawable.setStroke(i, com.thebluealliance.spectrum.e.b.b(this.h) ? -1 : -16777216);
        }
        gradientDrawable.setColor(this.h);
        return gradientDrawable;
    }

    private Drawable d() {
        if (Build.VERSION.SDK_INT >= 21) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(-16777216);
            return new RippleDrawable(ColorStateList.valueOf(com.thebluealliance.spectrum.e.b.a(this.h)), null, gradientDrawable);
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.setAlpha(80);
        stateListDrawable.setEnterFadeDuration(250);
        stateListDrawable.setExitFadeDuration(250);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(com.thebluealliance.spectrum.e.b.a(this.h));
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable2);
        stateListDrawable.addState(new int[0], new ColorDrawable(0));
        return stateListDrawable;
    }

    private void e() {
        g();
        this.f11362f.register(this);
        setOnClickListener(this);
        LayoutInflater.from(getContext()).inflate(com.thebluealliance.spectrum.c.f11353a, (ViewGroup) this, true);
        ImageView imageView = (ImageView) findViewById(com.thebluealliance.spectrum.b.f11352a);
        this.g = imageView;
        imageView.setColorFilter(com.thebluealliance.spectrum.e.b.b(this.h) ? -1 : -16777216);
    }

    private void f() {
        this.g.setVisibility(this.i ? 0 : 4);
        setItemCheckmarkAttributes(1.0f);
    }

    private void g() {
        setForeground(d());
        if (Build.VERSION.SDK_INT < 16) {
            setBackgroundDrawable(c());
        } else {
            setBackground(c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setItemCheckmarkAttributes(float f2) {
        this.g.setAlpha(f2);
        this.g.setScaleX(f2);
        this.g.setScaleY(f2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f11362f.post(new c(this.h));
    }

    @Subscribe
    public void onSelectedColorChanged(c cVar) {
        setChecked(cVar.a() == this.h);
    }

    public void setChecked(boolean z) {
        boolean z2 = this.i;
        this.i = z;
        if (!z2 && z) {
            setItemCheckmarkAttributes(0.0f);
            this.g.setVisibility(0);
            this.g.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).setListener(new C0348a()).start();
        } else {
            if (!z2 || z) {
                f();
                return;
            }
            this.g.setVisibility(0);
            setItemCheckmarkAttributes(1.0f);
            this.g.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(250L).setListener(new b()).start();
        }
    }

    public void setOutlineWidth(int i) {
        this.j = i;
        g();
    }
}
