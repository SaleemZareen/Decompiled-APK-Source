package com.google.firebase.crashlytics.d.n;

/* JADX INFO: compiled from: MiddleOutFallbackStrategy.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d[] f8548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f8549c;

    public a(int i, d... dVarArr) {
        this.f8547a = i;
        this.f8548b = dVarArr;
        this.f8549c = new b(i);
    }

    @Override // com.google.firebase.crashlytics.d.n.d
    public StackTraceElement[] a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.f8547a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArrA = stackTraceElementArr;
        for (d dVar : this.f8548b) {
            if (stackTraceElementArrA.length <= this.f8547a) {
                break;
            }
            stackTraceElementArrA = dVar.a(stackTraceElementArr);
        }
        return stackTraceElementArrA.length > this.f8547a ? this.f8549c.a(stackTraceElementArrA) : stackTraceElementArrA;
    }
}
