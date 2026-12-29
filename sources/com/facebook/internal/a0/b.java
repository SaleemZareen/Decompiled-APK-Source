package com.facebook.internal.a0;

import com.facebook.h;
import com.facebook.internal.j;

/* JADX INFO: compiled from: InstrumentManager.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: compiled from: InstrumentManager.java */
    static class a implements j.c {
        a() {
        }

        @Override // com.facebook.internal.j.c
        public void a(boolean z) {
            if (z) {
                com.facebook.internal.a0.d.a.a();
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.internal.a0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InstrumentManager.java */
    static class C0139b implements j.c {
        C0139b() {
        }

        @Override // com.facebook.internal.j.c
        public void a(boolean z) {
            if (z) {
                com.facebook.internal.a0.e.b.a();
            }
        }
    }

    public static void a() {
        if (h.i()) {
            j.a(j.d.CrashReport, new a());
            j.a(j.d.ErrorReport, new C0139b());
        }
    }
}
