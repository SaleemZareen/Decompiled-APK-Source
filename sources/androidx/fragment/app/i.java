package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: FragmentHostCallback.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class i<E> extends e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Activity f1614f;
    private final Context g;
    private final Handler h;
    final l i;

    i(c cVar) {
        this(cVar, cVar, new Handler(), 0);
    }

    @Override // androidx.fragment.app.e
    public View b(int i) {
        return null;
    }

    @Override // androidx.fragment.app.e
    public boolean c() {
        return true;
    }

    Activity d() {
        return this.f1614f;
    }

    Context e() {
        return this.g;
    }

    Handler f() {
        return this.h;
    }

    void g(Fragment fragment) {
    }

    public void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public abstract E i();

    public LayoutInflater j() {
        return LayoutInflater.from(this.g);
    }

    public void k(Fragment fragment, String[] strArr, int i) {
    }

    public boolean l(Fragment fragment) {
        return true;
    }

    public boolean m(String str) {
        return false;
    }

    public void n(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (i != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        this.g.startActivity(intent);
    }

    public void o(Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (i != -1) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        androidx.core.app.a.y(this.f1614f, intentSender, i, intent, i2, i3, i4, bundle);
    }

    public void p() {
    }

    i(Activity activity, Context context, Handler handler, int i) {
        this.i = new m();
        this.f1614f = activity;
        a.h.k.h.d(context, "context == null");
        this.g = context;
        a.h.k.h.d(handler, "handler == null");
        this.h = handler;
    }
}
