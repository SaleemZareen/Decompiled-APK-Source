package com.google.firebase.perf.i;

import com.google.protobuf.z;

/* JADX INFO: compiled from: SessionVerbosity.java */
/* JADX INFO: loaded from: classes.dex */
public enum l implements z.c {
    SESSION_VERBOSITY_NONE(0),
    GAUGES_AND_SYSTEM_EVENTS(1);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f9436f;

    /* JADX INFO: compiled from: SessionVerbosity.java */
    private static final class a implements z.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final z.e f9437a = new a();

        private a() {
        }

        @Override // com.google.protobuf.z.e
        public boolean a(int i) {
            return l.a(i) != null;
        }
    }

    l(int i2) {
        this.f9436f = i2;
    }

    public static l a(int i2) {
        if (i2 == 0) {
            return SESSION_VERBOSITY_NONE;
        }
        if (i2 != 1) {
            return null;
        }
        return GAUGES_AND_SYSTEM_EVENTS;
    }

    public static z.e g() {
        return a.f9437a;
    }

    @Override // com.google.protobuf.z.c
    public final int c() {
        return this.f9436f;
    }
}
