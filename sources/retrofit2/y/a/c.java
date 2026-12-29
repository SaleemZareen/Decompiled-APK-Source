package retrofit2.y.a;

import com.google.gson.f;
import com.google.gson.s;
import e.j0;
import java.io.IOException;
import retrofit2.h;

/* JADX INFO: compiled from: GsonResponseBodyConverter.java */
/* JADX INFO: loaded from: classes2.dex */
final class c<T> implements h<j0, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f12958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s<T> f12959b;

    c(f fVar, s<T> sVar) {
        this.f12958a = fVar;
        this.f12959b = sVar;
    }

    @Override // retrofit2.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public T a(j0 j0Var) throws IOException {
        try {
            return this.f12959b.b(this.f12958a.o(j0Var.a()));
        } finally {
            j0Var.close();
        }
    }
}
