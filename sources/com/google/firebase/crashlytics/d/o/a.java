package com.google.firebase.crashlytics.d.o;

import android.content.Context;
import com.google.firebase.crashlytics.d.g.g;

/* JADX INFO: compiled from: ResourceUnityVersionProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f8557b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f8558c;

    public a(Context context) {
        this.f8556a = context;
    }

    @Override // com.google.firebase.crashlytics.d.o.b
    public String a() {
        if (!this.f8557b) {
            this.f8558c = g.A(this.f8556a);
            this.f8557b = true;
        }
        String str = this.f8558c;
        if (str != null) {
            return str;
        }
        return null;
    }
}
