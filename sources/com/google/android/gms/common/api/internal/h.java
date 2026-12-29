package com.google.android.gms.common.api.internal;

import android.app.Activity;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f4840a;

    public h(Activity activity) {
        com.google.android.gms.common.internal.p.l(activity, "Activity must not be null");
        this.f4840a = activity;
    }

    public final Activity a() {
        return (Activity) this.f4840a;
    }

    public final androidx.fragment.app.c b() {
        return (androidx.fragment.app.c) this.f4840a;
    }

    public final boolean c() {
        return this.f4840a instanceof Activity;
    }

    public final boolean d() {
        return this.f4840a instanceof androidx.fragment.app.c;
    }
}
