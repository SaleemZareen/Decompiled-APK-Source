package b.d.a.c.d.h;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class l extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f2476a = new k();

    l() {
    }

    @Override // b.d.a.c.d.h.i
    public final void a(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        this.f2476a.a(th, true).add(th2);
    }
}
