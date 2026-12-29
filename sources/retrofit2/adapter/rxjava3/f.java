package retrofit2.adapter.rxjava3;

import c.a.a.b.h;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: RxJava3CallAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
final class f<R> implements retrofit2.e<R, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Type f12813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f12814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f12815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f12816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f12817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f12818f;
    private final boolean g;
    private final boolean h;
    private final boolean i;

    f(Type type, h hVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f12813a = type;
        this.f12814b = hVar;
        this.f12815c = z;
        this.f12816d = z2;
        this.f12817e = z3;
        this.f12818f = z4;
        this.g = z5;
        this.h = z6;
        this.i = z7;
    }

    @Override // retrofit2.e
    public Type a() {
        return this.f12813a;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:22:0x003b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0040  */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0052  */
    @Override // retrofit2.e
    public Object b(retrofit2.d<R> dVar) {
        c.a.a.b.e aVar;
        h hVar;
        c.a.a.b.e bVar = this.f12815c ? new b(dVar) : new c(dVar);
        if (!this.f12816d) {
            if (this.f12817e) {
                aVar = new a(bVar);
            }
            hVar = this.f12814b;
            if (hVar != null) {
                bVar = bVar.j(hVar);
            }
            if (this.f12818f) {
                return bVar.k(c.a.a.b.a.LATEST);
            }
            if (this.g) {
                return bVar.h();
            }
            if (this.h) {
                return bVar.g();
            }
            return this.i ? bVar.d() : c.a.a.f.a.m(bVar);
        }
        aVar = new e(bVar);
        bVar = aVar;
        hVar = this.f12814b;
        if (hVar != null) {
            bVar = bVar.j(hVar);
        }
        if (this.f12818f) {
            return bVar.k(c.a.a.b.a.LATEST);
        }
        if (this.g) {
            return bVar.h();
        }
        if (this.h) {
            return bVar.g();
        }
        if (this.i) {
        }
    }
}
