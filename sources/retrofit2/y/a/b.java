package retrofit2.y.a;

import com.google.gson.f;
import com.google.gson.s;
import e.b0;
import e.h0;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import retrofit2.h;

/* JADX INFO: compiled from: GsonRequestBodyConverter.java */
/* JADX INFO: loaded from: classes2.dex */
final class b<T> implements h<T, h0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b0 f12954c = b0.c("application/json; charset=UTF-8");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Charset f12955d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f12956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s<T> f12957b;

    b(f fVar, s<T> sVar) {
        this.f12956a = fVar;
        this.f12957b = sVar;
    }

    @Override // retrofit2.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h0 a(T t) throws IOException {
        f.c cVar = new f.c();
        com.google.gson.stream.c cVarP = this.f12956a.p(new OutputStreamWriter(cVar.p(), f12955d));
        this.f12957b.d(cVarP, t);
        cVarP.close();
        return h0.c(f12954c, cVar.u());
    }
}
