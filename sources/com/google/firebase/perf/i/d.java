package com.google.firebase.perf.i;

import com.google.protobuf.z;

/* JADX INFO: compiled from: ApplicationProcessState.java */
/* JADX INFO: loaded from: classes.dex */
public enum d implements z.c {
    APPLICATION_PROCESS_STATE_UNKNOWN(0),
    FOREGROUND(1),
    BACKGROUND(2),
    FOREGROUND_BACKGROUND(3);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f9423f;

    /* JADX INFO: compiled from: ApplicationProcessState.java */
    private static final class a implements z.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final z.e f9424a = new a();

        private a() {
        }

        @Override // com.google.protobuf.z.e
        public boolean a(int i) {
            return d.a(i) != null;
        }
    }

    d(int i) {
        this.f9423f = i;
    }

    public static d a(int i) {
        if (i == 0) {
            return APPLICATION_PROCESS_STATE_UNKNOWN;
        }
        if (i == 1) {
            return FOREGROUND;
        }
        if (i == 2) {
            return BACKGROUND;
        }
        if (i != 3) {
            return null;
        }
        return FOREGROUND_BACKGROUND;
    }

    public static z.e g() {
        return a.f9424a;
    }

    @Override // com.google.protobuf.z.c
    public final int c() {
        return this.f9423f;
    }
}
