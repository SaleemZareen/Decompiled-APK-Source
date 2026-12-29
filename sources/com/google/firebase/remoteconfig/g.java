package com.google.firebase.remoteconfig;

/* JADX INFO: compiled from: FirebaseRemoteConfigSettings.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: compiled from: FirebaseRemoteConfigSettings.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f9521a = 60;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f9522b = com.google.firebase.remoteconfig.internal.k.j;

        public g c() {
            return new g(this);
        }

        public b d(long j) throws IllegalArgumentException {
            if (j < 0) {
                throw new IllegalArgumentException(String.format("Fetch connection timeout has to be a non-negative number. %d is an invalid argument", Long.valueOf(j)));
            }
            this.f9521a = j;
            return this;
        }

        public b e(long j) {
            if (j >= 0) {
                this.f9522b = j;
                return this;
            }
            throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j + " is an invalid argument");
        }
    }

    private g(b bVar) {
        long unused = bVar.f9521a;
        long unused2 = bVar.f9522b;
    }
}
