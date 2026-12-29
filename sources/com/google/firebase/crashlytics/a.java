package com.google.firebase.crashlytics;

import android.os.Bundle;

/* JADX INFO: compiled from: CrashlyticsAnalyticsListener.java */
/* JADX INFO: loaded from: classes.dex */
class a implements com.google.firebase.analytics.a.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.firebase.crashlytics.d.e.b f8108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.firebase.crashlytics.d.e.b f8109b;

    a() {
    }

    private static void b(com.google.firebase.crashlytics.d.e.b bVar, String str, Bundle bundle) {
        if (bVar == null) {
            return;
        }
        bVar.y(str, bundle);
    }

    private void c(String str, Bundle bundle) {
        b("clx".equals(bundle.getString("_o")) ? this.f8108a : this.f8109b, str, bundle);
    }

    @Override // com.google.firebase.analytics.a.a.b
    public void a(int i, Bundle bundle) {
        String string;
        com.google.firebase.crashlytics.d.b.f().b("Received Analytics message: " + i + " " + bundle);
        if (bundle == null || (string = bundle.getString("name")) == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("params");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        c(string, bundle2);
    }

    public void d(com.google.firebase.crashlytics.d.e.b bVar) {
        this.f8109b = bVar;
    }

    public void e(com.google.firebase.crashlytics.d.e.b bVar) {
        this.f8108a = bVar;
    }
}
