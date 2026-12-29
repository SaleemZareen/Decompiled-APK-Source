package com.google.firebase.crashlytics.d.n;

/* JADX INFO: compiled from: TrimmedThrowableData.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StackTraceElement[] f8554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f8555d;

    public e(Throwable th, d dVar) {
        this.f8552a = th.getLocalizedMessage();
        this.f8553b = th.getClass().getName();
        this.f8554c = dVar.a(th.getStackTrace());
        Throwable cause = th.getCause();
        this.f8555d = cause != null ? new e(cause, dVar) : null;
    }
}
