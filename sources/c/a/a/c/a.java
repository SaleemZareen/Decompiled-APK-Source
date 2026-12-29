package c.a.a.c;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: CompositeDisposable.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements c, d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    c.a.a.e.h.b<c> f2868f;
    volatile boolean g;

    @Override // c.a.a.c.d
    public boolean a(c cVar) {
        if (!b(cVar)) {
            return false;
        }
        cVar.g();
        return true;
    }

    @Override // c.a.a.c.d
    public boolean b(c cVar) {
        Objects.requireNonNull(cVar, "disposable is null");
        if (this.g) {
            return false;
        }
        synchronized (this) {
            if (this.g) {
                return false;
            }
            c.a.a.e.h.b<c> bVar = this.f2868f;
            if (bVar != null && bVar.e(cVar)) {
                return true;
            }
            return false;
        }
    }

    @Override // c.a.a.c.d
    public boolean c(c cVar) {
        Objects.requireNonNull(cVar, "disposable is null");
        if (!this.g) {
            synchronized (this) {
                if (!this.g) {
                    c.a.a.e.h.b<c> bVar = this.f2868f;
                    if (bVar == null) {
                        bVar = new c.a.a.e.h.b<>();
                        this.f2868f = bVar;
                    }
                    bVar.a(cVar);
                    return true;
                }
            }
        }
        cVar.g();
        return false;
    }

    void d(c.a.a.e.h.b<c> bVar) {
        if (bVar == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : bVar.b()) {
            if (obj instanceof c) {
                try {
                    ((c) obj).g();
                } catch (Throwable th) {
                    io.reactivex.rxjava3.exceptions.a.b(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw c.a.a.e.h.a.d((Throwable) arrayList.get(0));
        }
    }

    public boolean e() {
        return this.g;
    }

    @Override // c.a.a.c.c
    public void g() {
        if (this.g) {
            return;
        }
        synchronized (this) {
            if (this.g) {
                return;
            }
            this.g = true;
            c.a.a.e.h.b<c> bVar = this.f2868f;
            this.f2868f = null;
            d(bVar);
        }
    }
}
