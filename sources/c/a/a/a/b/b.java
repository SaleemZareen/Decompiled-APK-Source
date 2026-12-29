package c.a.a.a.b;

import android.os.Handler;
import android.os.Looper;
import c.a.a.b.h;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: AndroidSchedulers.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h f2858a = c.a.a.a.a.a.d(new Callable() { // from class: c.a.a.a.b.a
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return b.a.f2859a;
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AndroidSchedulers.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final h f2859a = new c(new Handler(Looper.getMainLooper()), true);
    }

    public static h b() {
        return c.a.a.a.a.a.e(f2858a);
    }
}
