package retrofit2;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Invocation.java */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f12847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<?> f12848b;

    k(Method method, List<?> list) {
        this.f12847a = method;
        this.f12848b = Collections.unmodifiableList(list);
    }

    public Method a() {
        return this.f12847a;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f12847a.getDeclaringClass().getName(), this.f12847a.getName(), this.f12848b);
    }
}
