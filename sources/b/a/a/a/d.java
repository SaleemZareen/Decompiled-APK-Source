package b.a.a.a;

import android.os.Bundle;

/* JADX INFO: compiled from: ReferrerDetails.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f2124a;

    public d(Bundle bundle) {
        this.f2124a = bundle;
    }

    public String a() {
        return this.f2124a.getString("install_referrer");
    }
}
