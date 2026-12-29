package b.d.a.d.y;

import android.graphics.Typeface;

/* JADX INFO: compiled from: CancelableFontCallback.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Typeface f2664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0090a f2665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2666c;

    /* JADX INFO: renamed from: b.d.a.d.y.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CancelableFontCallback.java */
    public interface InterfaceC0090a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0090a interfaceC0090a, Typeface typeface) {
        this.f2664a = typeface;
        this.f2665b = interfaceC0090a;
    }

    private void d(Typeface typeface) {
        if (this.f2666c) {
            return;
        }
        this.f2665b.a(typeface);
    }

    @Override // b.d.a.d.y.f
    public void a(int i) {
        d(this.f2664a);
    }

    @Override // b.d.a.d.y.f
    public void b(Typeface typeface, boolean z) {
        d(typeface);
    }

    public void c() {
        this.f2666c = true;
    }
}
