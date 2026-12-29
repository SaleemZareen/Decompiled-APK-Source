package androidx.appcompat.app;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: AppCompatDialog.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends Dialog implements f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f914f;
    private final a.h.l.f.a g;

    /* JADX INFO: compiled from: AppCompatDialog.java */
    class a implements a.h.l.f.a {
        a() {
        }

        @Override // a.h.l.f.a
        public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
            return i.this.c(keyEvent);
        }
    }

    public i(Context context, int i) {
        super(context, b(context, i));
        this.g = new a();
        g gVarA = a();
        gVarA.F(b(context, i));
        gVarA.r(null);
    }

    private static int b(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(a.a.a.z, typedValue, true);
        return typedValue.resourceId;
    }

    public g a() {
        if (this.f914f == null) {
            this.f914f = g.h(this, this);
        }
        return this.f914f;
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a().d(view, layoutParams);
    }

    boolean c(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean d(int i) {
        return a().A(i);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        a().s();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return a.h.l.f.e(this.g, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i) {
        return (T) a().i(i);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        a().p();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        a().o();
        super.onCreate(bundle);
        a().r(bundle);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        a().x();
    }

    @Override // androidx.appcompat.app.f
    public void onSupportActionModeFinished(a.a.o.b bVar) {
    }

    @Override // androidx.appcompat.app.f
    public void onSupportActionModeStarted(a.a.o.b bVar) {
    }

    @Override // androidx.appcompat.app.f
    public a.a.o.b onWindowStartingSupportActionMode(a.a.o.b.a aVar) {
        return null;
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        a().B(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        a().G(charSequence);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        a().C(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a().D(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        a().G(getContext().getString(i));
    }
}
