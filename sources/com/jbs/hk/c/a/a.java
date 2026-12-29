package com.jbs.hk.c.a;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.e;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.l;
import androidx.fragment.app.s;
import com.jbs.hk.c.R;

/* JADX INFO: compiled from: BaseActivity.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static l f10035f;
    private static Context g;

    public static void i(Fragment fragment) {
        s sVarJ = f10035f.j();
        sVarJ.r(R.id.content_frame, fragment);
        sVarJ.h(null);
        sVarJ.k();
    }

    public static void j(Fragment fragment) {
        s sVarJ = f10035f.j();
        sVarJ.h(null);
        sVarJ.r(R.id.content_frame, fragment);
        sVarJ.j();
    }

    public static void k(Fragment fragment) {
        s sVarJ = f10035f.j();
        sVarJ.r(R.id.content_frame, fragment);
        sVarJ.k();
    }

    public static void l(Fragment fragment) {
        s sVarJ = f10035f.j();
        sVarJ.s(R.id.content_frame, fragment, "setting");
        sVarJ.h(null);
        sVarJ.k();
    }

    public static void m(Fragment fragment, String str) {
        s sVarJ = f10035f.j();
        sVarJ.s(R.id.content_frame, fragment, str);
        sVarJ.h(null);
        sVarJ.k();
    }

    public static l n() {
        return f10035f;
    }

    public static Context o() {
        return g;
    }

    public static void p(l lVar, Context context) {
        f10035f = lVar;
        g = context;
    }

    public static void q() {
        f10035f.I0();
    }

    @Override // androidx.appcompat.app.e, androidx.fragment.app.c, androidx.activity.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            f10035f = getSupportFragmentManager();
            g = this;
        } catch (Exception e2) {
            Log.d("ERROR", e2.getMessage().toString());
        }
    }
}
