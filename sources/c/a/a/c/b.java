package c.a.a.c;

import java.util.Objects;

/* JADX INFO: compiled from: Disposable.java */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b {
    public static c a() {
        return c.a.a.e.a.b.INSTANCE;
    }

    public static c b(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        return new f(runnable);
    }
}
