package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: ActionBar.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: compiled from: ActionBar.java */
    public interface b {
        void a(boolean z);
    }

    /* JADX INFO: compiled from: ActionBar.java */
    @Deprecated
    public static abstract class c {
        public abstract CharSequence a();

        public abstract View b();

        public abstract Drawable c();

        public abstract CharSequence d();

        public abstract void e();
    }

    public boolean g() {
        return false;
    }

    public abstract boolean h();

    public abstract void i(boolean z);

    public abstract int j();

    public abstract Context k();

    public boolean l() {
        return false;
    }

    public void m(Configuration configuration) {
    }

    void n() {
    }

    public abstract boolean o(int i, KeyEvent keyEvent);

    public boolean p(KeyEvent keyEvent) {
        return false;
    }

    public boolean q() {
        return false;
    }

    public abstract void r(boolean z);

    public abstract void s(int i);

    public abstract void t(Drawable drawable);

    public abstract void u(boolean z);

    public abstract void v(CharSequence charSequence);

    public a.a.o.b w(a.a.o.b.a aVar) {
        return null;
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActionBar.java */
    public static class C0044a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f867a;

        public C0044a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f867a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.a.j.t);
            this.f867a = typedArrayObtainStyledAttributes.getInt(a.a.j.u, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C0044a(int i, int i2) {
            super(i, i2);
            this.f867a = 0;
            this.f867a = 8388627;
        }

        public C0044a(C0044a c0044a) {
            super((ViewGroup.MarginLayoutParams) c0044a);
            this.f867a = 0;
            this.f867a = c0044a.f867a;
        }

        public C0044a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f867a = 0;
        }
    }
}
