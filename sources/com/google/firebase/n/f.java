package com.google.firebase.n;

/* JADX INFO: compiled from: HeartBeatInfo.java */
/* JADX INFO: loaded from: classes.dex */
public interface f {

    /* JADX INFO: compiled from: HeartBeatInfo.java */
    public enum a {
        NONE(0),
        SDK(1),
        GLOBAL(2),
        COMBINED(3);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f9330f;

        a(int i) {
            this.f9330f = i;
        }

        public int a() {
            return this.f9330f;
        }
    }

    a a(String str);
}
