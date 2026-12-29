package f;

/* JADX INFO: compiled from: SegmentPool.java */
/* JADX INFO: loaded from: classes2.dex */
final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static p f11611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static long f11612b;

    private q() {
    }

    static void a(p pVar) {
        if (pVar.f11610f != null || pVar.g != null) {
            throw new IllegalArgumentException();
        }
        if (pVar.f11608d) {
            return;
        }
        synchronized (q.class) {
            long j = f11612b;
            if (j + 8192 > 65536) {
                return;
            }
            f11612b = j + 8192;
            pVar.f11610f = f11611a;
            pVar.f11607c = 0;
            pVar.f11606b = 0;
            f11611a = pVar;
        }
    }

    static p b() {
        synchronized (q.class) {
            p pVar = f11611a;
            if (pVar == null) {
                return new p();
            }
            f11611a = pVar.f11610f;
            pVar.f11610f = null;
            f11612b -= 8192;
            return pVar;
        }
    }
}
