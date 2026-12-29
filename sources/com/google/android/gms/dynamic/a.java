package com.google.android.gms.dynamic;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.internal.b0;
import com.google.android.gms.dynamic.c;
import java.util.LinkedList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T extends c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private T f5196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bundle f5197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinkedList<m> f5198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e<T> f5199d = new f(this);

    public static void o(FrameLayout frameLayout) {
        com.google.android.gms.common.c cVarQ = com.google.android.gms.common.c.q();
        Context context = frameLayout.getContext();
        int i = cVarQ.i(context);
        String strD = b0.d(context, i);
        String strC = b0.c(context, i);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(strD);
        linearLayout.addView(textView);
        Intent intentD = cVarQ.d(context, i, null);
        if (intentD != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(strC);
            linearLayout.addView(button);
            button.setOnClickListener(new j(context, intentD));
        }
    }

    private final void t(int i) {
        while (!this.f5198c.isEmpty() && this.f5198c.getLast().b() >= i) {
            this.f5198c.removeLast();
        }
    }

    private final void u(Bundle bundle, m mVar) {
        T t = this.f5196a;
        if (t != null) {
            mVar.c(t);
            return;
        }
        if (this.f5198c == null) {
            this.f5198c = new LinkedList<>();
        }
        this.f5198c.add(mVar);
        if (bundle != null) {
            Bundle bundle2 = this.f5197b;
            if (bundle2 == null) {
                this.f5197b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        a(this.f5199d);
    }

    protected abstract void a(e<T> eVar);

    public T b() {
        return this.f5196a;
    }

    protected void c(FrameLayout frameLayout) {
        o(frameLayout);
    }

    public void d(Bundle bundle) {
        u(bundle, new h(this, bundle));
    }

    public View e(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        u(bundle, new i(this, frameLayout, layoutInflater, viewGroup, bundle));
        if (this.f5196a == null) {
            c(frameLayout);
        }
        return frameLayout;
    }

    public void f() {
        T t = this.f5196a;
        if (t != null) {
            t.i();
        } else {
            t(1);
        }
    }

    public void g() {
        T t = this.f5196a;
        if (t != null) {
            t.w();
        } else {
            t(2);
        }
    }

    public void h(Activity activity, Bundle bundle, Bundle bundle2) {
        u(bundle2, new g(this, activity, bundle, bundle2));
    }

    public void i() {
        T t = this.f5196a;
        if (t != null) {
            t.onLowMemory();
        }
    }

    public void j() {
        T t = this.f5196a;
        if (t != null) {
            t.k();
        } else {
            t(5);
        }
    }

    public void k() {
        u(null, new l(this));
    }

    public void l(Bundle bundle) {
        T t = this.f5196a;
        if (t != null) {
            t.l(bundle);
            return;
        }
        Bundle bundle2 = this.f5197b;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }

    public void m() {
        u(null, new k(this));
    }

    public void n() {
        T t = this.f5196a;
        if (t != null) {
            t.f();
        } else {
            t(4);
        }
    }
}
