package com.google.android.gms.internal.vision;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f6569a = new f();

    g() {
    }

    @Override // com.google.android.gms.internal.vision.c
    public final void a(Throwable th) {
        th.printStackTrace();
        List<Throwable> listA = this.f6569a.a(th, false);
        if (listA == null) {
            return;
        }
        synchronized (listA) {
            for (Throwable th2 : listA) {
                System.err.print("Suppressed: ");
                th2.printStackTrace();
            }
        }
    }
}
