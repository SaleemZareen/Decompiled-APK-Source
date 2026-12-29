package com.facebook.login.widget;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.facebook.login.h;
import com.facebook.login.i;
import com.facebook.login.j;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: ToolTipPopup.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference<View> f3987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f3988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f3989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PopupWindow f3990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e f3991f = e.BLUE;
    private long g = 6000;
    private final ViewTreeObserver.OnScrollChangedListener h = new ViewTreeObserverOnScrollChangedListenerC0145a();

    /* JADX INFO: renamed from: com.facebook.login.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ToolTipPopup.java */
    class ViewTreeObserverOnScrollChangedListenerC0145a implements ViewTreeObserver.OnScrollChangedListener {
        ViewTreeObserverOnScrollChangedListenerC0145a() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            if (a.this.f3987b.get() == null || a.this.f3990e == null || !a.this.f3990e.isShowing()) {
                return;
            }
            if (a.this.f3990e.isAboveAnchor()) {
                a.this.f3989d.f();
            } else {
                a.this.f3989d.g();
            }
        }
    }

    /* JADX INFO: compiled from: ToolTipPopup.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.d();
        }
    }

    /* JADX INFO: compiled from: ToolTipPopup.java */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.d();
        }
    }

    /* JADX INFO: compiled from: ToolTipPopup.java */
    private class d extends FrameLayout {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ImageView f3995f;
        private ImageView g;
        private View h;
        private ImageView i;

        public d(a aVar, Context context) {
            super(context);
            e();
        }

        private void e() {
            LayoutInflater.from(getContext()).inflate(j.f3962a, this);
            this.f3995f = (ImageView) findViewById(i.f3961e);
            this.g = (ImageView) findViewById(i.f3959c);
            this.h = findViewById(i.f3957a);
            this.i = (ImageView) findViewById(i.f3958b);
        }

        public void f() {
            this.f3995f.setVisibility(4);
            this.g.setVisibility(0);
        }

        public void g() {
            this.f3995f.setVisibility(0);
            this.g.setVisibility(4);
        }
    }

    /* JADX INFO: compiled from: ToolTipPopup.java */
    public enum e {
        BLUE,
        BLACK
    }

    public a(String str, View view) {
        this.f3986a = str;
        this.f3987b = new WeakReference<>(view);
        this.f3988c = view.getContext();
    }

    private void e() {
        i();
        if (this.f3987b.get() != null) {
            this.f3987b.get().getViewTreeObserver().addOnScrollChangedListener(this.h);
        }
    }

    private void i() {
        if (this.f3987b.get() != null) {
            this.f3987b.get().getViewTreeObserver().removeOnScrollChangedListener(this.h);
        }
    }

    private void j() {
        PopupWindow popupWindow = this.f3990e;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        if (this.f3990e.isAboveAnchor()) {
            this.f3989d.f();
        } else {
            this.f3989d.g();
        }
    }

    public void d() {
        i();
        PopupWindow popupWindow = this.f3990e;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    public void f(long j) {
        this.g = j;
    }

    public void g(e eVar) {
        this.f3991f = eVar;
    }

    public void h() {
        if (this.f3987b.get() != null) {
            d dVar = new d(this, this.f3988c);
            this.f3989d = dVar;
            ((TextView) dVar.findViewById(i.f3960d)).setText(this.f3986a);
            if (this.f3991f == e.BLUE) {
                this.f3989d.h.setBackgroundResource(h.f3955e);
                this.f3989d.g.setImageResource(h.f3956f);
                this.f3989d.f3995f.setImageResource(h.g);
                this.f3989d.i.setImageResource(h.h);
            } else {
                this.f3989d.h.setBackgroundResource(h.f3951a);
                this.f3989d.g.setImageResource(h.f3952b);
                this.f3989d.f3995f.setImageResource(h.f3953c);
                this.f3989d.i.setImageResource(h.f3954d);
            }
            View decorView = ((Activity) this.f3988c).getWindow().getDecorView();
            int width = decorView.getWidth();
            int height = decorView.getHeight();
            e();
            this.f3989d.measure(View.MeasureSpec.makeMeasureSpec(width, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(height, Integer.MIN_VALUE));
            d dVar2 = this.f3989d;
            PopupWindow popupWindow = new PopupWindow(dVar2, dVar2.getMeasuredWidth(), this.f3989d.getMeasuredHeight());
            this.f3990e = popupWindow;
            popupWindow.showAsDropDown(this.f3987b.get());
            j();
            long j = this.g;
            if (j > 0) {
                this.f3989d.postDelayed(new b(), j);
            }
            this.f3990e.setTouchable(true);
            this.f3989d.setOnClickListener(new c());
        }
    }
}
