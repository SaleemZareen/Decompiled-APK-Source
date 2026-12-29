package com.facebook.v.q;

import android.app.Activity;
import com.facebook.h;
import com.facebook.internal.l;
import com.facebook.internal.m;
import com.facebook.internal.x;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MetadataIndexer.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4088a = "com.facebook.v.q.a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f4089b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.facebook.v.q.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MetadataIndexer.java */
    static class RunnableC0150a implements Runnable {
        RunnableC0150a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.facebook.internal.a.l(h.e())) {
                return;
            }
            a.f4089b.set(true);
            a.e();
        }
    }

    public static void c() {
        try {
            h.m().execute(new RunnableC0150a());
        } catch (Exception e2) {
            x.S(f4088a, e2);
        }
    }

    public static void d(Activity activity) {
        try {
            if (f4089b.get() && !c.d().isEmpty()) {
                d.g(activity);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e() {
        String strH;
        l lVarO = m.o(h.f(), false);
        if (lVarO == null || (strH = lVarO.h()) == null) {
            return;
        }
        c.g(strH);
    }
}
