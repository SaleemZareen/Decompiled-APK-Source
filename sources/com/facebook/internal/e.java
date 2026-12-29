package com.facebook.internal;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: CustomTab.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Uri f3797a;

    public e(String str, Bundle bundle) {
        bundle = bundle == null ? new Bundle() : bundle;
        this.f3797a = x.e(v.b(), com.facebook.h.o() + "/dialog/" + str, bundle);
    }

    public void a(Activity activity, String str) {
        a.c.b.a aVarA = new a.c.b.a.C0004a().a();
        aVarA.f142a.setPackage(str);
        aVarA.f142a.addFlags(1073741824);
        aVarA.a(activity, this.f3797a);
    }
}
