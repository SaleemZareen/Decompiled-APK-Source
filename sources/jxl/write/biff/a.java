package jxl.write.biff;

/* JADX INFO: compiled from: BOFRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class a extends jxl.biff.l0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f11988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f11989e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f11990c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: BOFRecord.java */
    static class b {
        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: BOFRecord.java */
    static class c {
        private c() {
        }
    }

    static {
        f11988d = new c();
        f11989e = new b();
    }

    public a(c cVar) {
        super(jxl.biff.i0.f11855c);
        this.f11990c = new byte[]{0, 6, 5, 0, -14, 21, -52, 7, 0, 0, 0, 0, 6, 0, 0, 0};
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f11990c;
    }

    public a(b bVar) {
        super(jxl.biff.i0.f11855c);
        this.f11990c = new byte[]{0, 6, 16, 0, -14, 21, -52, 7, 0, 0, 0, 0, 6, 0, 0, 0};
    }
}
