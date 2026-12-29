package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: TextDrawableHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f7511c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b.d.a.d.y.d f7514f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextPaint f7509a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.d.a.d.y.f f7510b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7512d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WeakReference<b> f7513e = new WeakReference<>(null);

    /* JADX INFO: compiled from: TextDrawableHelper.java */
    class a extends b.d.a.d.y.f {
        a() {
        }

        @Override // b.d.a.d.y.f
        public void a(int i) {
            m.this.f7512d = true;
            b bVar = (b) m.this.f7513e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // b.d.a.d.y.f
        public void b(Typeface typeface, boolean z) {
            if (z) {
                return;
            }
            m.this.f7512d = true;
            b bVar = (b) m.this.f7513e.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    /* JADX INFO: compiled from: TextDrawableHelper.java */
    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public m(b bVar) {
        g(bVar);
    }

    private float c(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f7509a.measureText(charSequence, 0, charSequence.length());
    }

    public b.d.a.d.y.d d() {
        return this.f7514f;
    }

    public TextPaint e() {
        return this.f7509a;
    }

    public float f(String str) {
        if (!this.f7512d) {
            return this.f7511c;
        }
        float fC = c(str);
        this.f7511c = fC;
        this.f7512d = false;
        return fC;
    }

    public void g(b bVar) {
        this.f7513e = new WeakReference<>(bVar);
    }

    public void h(b.d.a.d.y.d dVar, Context context) {
        if (this.f7514f != dVar) {
            this.f7514f = dVar;
            if (dVar != null) {
                dVar.k(context, this.f7509a, this.f7510b);
                b bVar = this.f7513e.get();
                if (bVar != null) {
                    this.f7509a.drawableState = bVar.getState();
                }
                dVar.j(context, this.f7509a, this.f7510b);
                this.f7512d = true;
            }
            b bVar2 = this.f7513e.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void i(boolean z) {
        this.f7512d = z;
    }

    public void j(Context context) {
        this.f7514f.j(context, this.f7509a, this.f7510b);
    }
}
