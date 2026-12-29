package com.google.firebase.remoteconfig.internal;

/* JADX INFO: compiled from: FirebaseRemoteConfigInfoImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class p implements com.google.firebase.remoteconfig.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9587a;

    /* JADX INFO: compiled from: FirebaseRemoteConfigInfoImpl.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f9588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f9589b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.firebase.remoteconfig.g f9590c;

        public p a() {
            return new p(this.f9588a, this.f9589b, this.f9590c);
        }

        b b(com.google.firebase.remoteconfig.g gVar) {
            this.f9590c = gVar;
            return this;
        }

        b c(int i) {
            this.f9589b = i;
            return this;
        }

        public b d(long j) {
            this.f9588a = j;
            return this;
        }

        private b() {
        }
    }

    static b b() {
        return new b();
    }

    @Override // com.google.firebase.remoteconfig.f
    public int a() {
        return this.f9587a;
    }

    private p(long j, int i, com.google.firebase.remoteconfig.g gVar) {
        this.f9587a = i;
    }
}
