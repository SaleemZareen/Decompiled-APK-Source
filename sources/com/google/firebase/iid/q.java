package com.google.firebase.iid;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class q implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9142b;

    q(String str, String str2) {
        this.f9141a = str;
        this.f9142b = str2;
    }

    @Override // com.google.firebase.iid.p
    public String a() {
        return this.f9142b;
    }

    @Override // com.google.firebase.iid.p
    public String c() {
        return this.f9141a;
    }
}
