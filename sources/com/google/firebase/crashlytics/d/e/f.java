package com.google.firebase.crashlytics.d.e;

import android.os.Bundle;

/* JADX INFO: compiled from: UnavailableAnalyticsEventLogger.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements a {
    @Override // com.google.firebase.crashlytics.d.e.a
    public void a(String str, Bundle bundle) {
        com.google.firebase.crashlytics.d.b.f().b("Skipping logging Crashlytics event to Firebase, no Firebase Analytics");
    }
}
