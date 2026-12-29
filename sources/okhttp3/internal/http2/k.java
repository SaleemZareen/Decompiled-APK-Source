package okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: PushObserver.java */
/* JADX INFO: loaded from: classes2.dex */
public interface k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f12376a = new a();

    /* JADX INFO: compiled from: PushObserver.java */
    class a implements k {
        a() {
        }

        @Override // okhttp3.internal.http2.k
        public boolean a(int i, List<b> list) {
            return true;
        }

        @Override // okhttp3.internal.http2.k
        public boolean b(int i, List<b> list, boolean z) {
            return true;
        }

        @Override // okhttp3.internal.http2.k
        public void c(int i, okhttp3.internal.http2.a aVar) {
        }

        @Override // okhttp3.internal.http2.k
        public boolean d(int i, f.e eVar, int i2, boolean z) throws IOException {
            eVar.skip(i2);
            return true;
        }
    }

    boolean a(int i, List<b> list);

    boolean b(int i, List<b> list, boolean z);

    void c(int i, okhttp3.internal.http2.a aVar);

    boolean d(int i, f.e eVar, int i2, boolean z) throws IOException;
}
