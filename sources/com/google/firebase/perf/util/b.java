package com.google.firebase.perf.util;

/* JADX INFO: compiled from: Constants.java */
/* JADX INFO: loaded from: classes.dex */
public enum b {
    TRACE_EVENT_RATE_LIMITED("_fstec"),
    NETWORK_TRACE_EVENT_RATE_LIMITED("_fsntc"),
    TRACE_STARTED_NOT_STOPPED("_tsns"),
    FRAMES_TOTAL("_fr_tot"),
    FRAMES_SLOW("_fr_slo"),
    FRAMES_FROZEN("_fr_fzn");


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f9490f;

    b(String str) {
        this.f9490f = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f9490f;
    }
}
