package com.facebook.v.r;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.h;
import com.facebook.v.g;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: RCTCodelessLoggingEventListener.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: compiled from: RCTCodelessLoggingEventListener.java */
    public static class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private com.facebook.v.r.g.a f4118f;
        private WeakReference<View> g;
        private WeakReference<View> h;
        private View.OnTouchListener i;
        private boolean j;

        /* JADX INFO: renamed from: com.facebook.v.r.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RCTCodelessLoggingEventListener.java */
        class RunnableC0154a implements Runnable {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f4119f;
            final /* synthetic */ Bundle g;

            RunnableC0154a(a aVar, String str, Bundle bundle) {
                this.f4119f = str;
                this.g = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                g.h(h.e()).g(this.f4119f, this.g);
            }
        }

        public a(com.facebook.v.r.g.a aVar, View view, View view2) {
            this.j = false;
            if (aVar == null || view == null || view2 == null) {
                return;
            }
            this.i = com.facebook.v.r.g.f.g(view2);
            this.f4118f = aVar;
            this.g = new WeakReference<>(view2);
            this.h = new WeakReference<>(view);
            this.j = true;
        }

        private void b() {
            com.facebook.v.r.g.a aVar = this.f4118f;
            if (aVar == null) {
                return;
            }
            String strB = aVar.b();
            Bundle bundleF = c.f(this.f4118f, this.h.get(), this.g.get());
            if (bundleF.containsKey("_valueToSum")) {
                bundleF.putDouble("_valueToSum", com.facebook.v.t.b.f(bundleF.getString("_valueToSum")));
            }
            bundleF.putString("_is_fb_codeless", "1");
            h.m().execute(new RunnableC0154a(this, strB, bundleF));
        }

        public boolean a() {
            return this.j;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                b();
            }
            View.OnTouchListener onTouchListener = this.i;
            return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
        }
    }

    public static a a(com.facebook.v.r.g.a aVar, View view, View view2) {
        return new a(aVar, view, view2);
    }
}
