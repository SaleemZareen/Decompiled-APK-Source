package com.google.firebase.remoteconfig.internal;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: FirebaseRemoteConfigValueImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class q implements com.google.firebase.remoteconfig.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9592b;

    q(String str, int i) {
        this.f9591a = str;
        this.f9592b = i;
    }

    private String f() {
        return b().trim();
    }

    private void g() {
        if (this.f9591a == null) {
            throw new IllegalArgumentException("Value is null, and cannot be converted to the desired type.");
        }
    }

    @Override // com.google.firebase.remoteconfig.h
    public double a() {
        if (this.f9592b == 0) {
            return 0.0d;
        }
        String strF = f();
        try {
            return Double.valueOf(strF).doubleValue();
        } catch (NumberFormatException e2) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strF, "double"), e2);
        }
    }

    @Override // com.google.firebase.remoteconfig.h
    public String b() {
        if (this.f9592b == 0) {
            return BuildConfig.FLAVOR;
        }
        g();
        return this.f9591a;
    }

    @Override // com.google.firebase.remoteconfig.h
    public long c() {
        if (this.f9592b == 0) {
            return 0L;
        }
        String strF = f();
        try {
            return Long.valueOf(strF).longValue();
        } catch (NumberFormatException e2) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strF, "long"), e2);
        }
    }

    @Override // com.google.firebase.remoteconfig.h
    public boolean d() throws IllegalArgumentException {
        if (this.f9592b == 0) {
            return false;
        }
        String strF = f();
        if (m.f9571e.matcher(strF).matches()) {
            return true;
        }
        if (m.f9572f.matcher(strF).matches()) {
            return false;
        }
        throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strF, "boolean"));
    }

    @Override // com.google.firebase.remoteconfig.h
    public int e() {
        return this.f9592b;
    }
}
