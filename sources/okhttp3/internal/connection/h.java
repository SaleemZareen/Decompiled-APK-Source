package okhttp3.internal.connection;

import e.k0;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: RouteDatabase.java */
/* JADX INFO: loaded from: classes2.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<k0> f12302a = new LinkedHashSet();

    h() {
    }

    public synchronized void a(k0 k0Var) {
        this.f12302a.remove(k0Var);
    }

    public synchronized void b(k0 k0Var) {
        this.f12302a.add(k0Var);
    }

    public synchronized boolean c(k0 k0Var) {
        return this.f12302a.contains(k0Var);
    }
}
