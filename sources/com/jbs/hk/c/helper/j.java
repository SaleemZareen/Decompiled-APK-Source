package com.jbs.hk.c.helper;

import android.app.Activity;
import android.widget.Toast;

/* JADX INFO: compiled from: ToastHelper.java */
/* JADX INFO: loaded from: classes2.dex */
class j {

    /* JADX INFO: compiled from: ToastHelper.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f11054f;

        a(String str) {
            this.f11054f = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(com.jbs.hk.c.a.a.o(), this.f11054f, 0).show();
        }
    }

    public static void a(String str) {
        ((Activity) com.jbs.hk.c.a.a.o()).runOnUiThread(new a(str));
    }
}
