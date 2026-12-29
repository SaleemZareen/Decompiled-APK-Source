package com.google.firebase.perf.d;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes.dex */
public final class i extends t<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static i f9359a;

    protected i() {
    }

    protected static synchronized i e() {
        if (f9359a == null) {
            f9359a = new i();
        }
        return f9359a;
    }

    @Override // com.google.firebase.perf.d.t
    protected String a() {
        return "com.google.firebase.perf.SdkDisabledVersions";
    }

    @Override // com.google.firebase.perf.d.t
    protected String c() {
        return "fpr_disabled_android_versions";
    }

    protected String d() {
        return BuildConfig.FLAVOR;
    }
}
