package kotlin;

import java.io.Serializable;

/* JADX INFO: compiled from: Lazy.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class a<T> implements c<T>, Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final T f12208f;

    public a(T t) {
        this.f12208f = t;
    }

    @Override // kotlin.c
    public T getValue() {
        return this.f12208f;
    }

    public String toString() {
        return String.valueOf(getValue());
    }
}
