package com.facebook.internal;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: FragmentWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Fragment f3838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private android.app.Fragment f3839b;

    public n(Fragment fragment) {
        y.i(fragment, "fragment");
        this.f3838a = fragment;
    }

    public final Activity a() {
        Fragment fragment = this.f3838a;
        return fragment != null ? fragment.getActivity() : this.f3839b.getActivity();
    }

    public android.app.Fragment b() {
        return this.f3839b;
    }

    public Fragment c() {
        return this.f3838a;
    }

    public void d(Intent intent, int i) {
        Fragment fragment = this.f3838a;
        if (fragment != null) {
            fragment.startActivityForResult(intent, i);
        } else {
            this.f3839b.startActivityForResult(intent, i);
        }
    }

    public n(android.app.Fragment fragment) {
        y.i(fragment, "fragment");
        this.f3839b = fragment;
    }
}
