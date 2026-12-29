package retrofit2.adapter.rxjava3;

import java.util.Objects;
import retrofit2.s;

/* JADX INFO: compiled from: Result.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d<T> {
    private d(s<T> sVar, Throwable th) {
    }

    public static <T> d<T> a(Throwable th) {
        Objects.requireNonNull(th, "error == null");
        return new d<>(null, th);
    }

    public static <T> d<T> b(s<T> sVar) {
        Objects.requireNonNull(sVar, "response == null");
        return new d<>(sVar, null);
    }
}
