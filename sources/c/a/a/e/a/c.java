package c.a.a.e.a;

import c.a.a.c.d;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: ListCompositeDisposable.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements c.a.a.c.c, d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    List<c.a.a.c.c> f2871f;
    volatile boolean g;

    @Override // c.a.a.c.d
    public boolean a(c.a.a.c.c cVar) {
        if (!b(cVar)) {
            return false;
        }
        cVar.g();
        return true;
    }

    @Override // c.a.a.c.d
    public boolean b(c.a.a.c.c cVar) {
        Objects.requireNonNull(cVar, "Disposable item is null");
        if (this.g) {
            return false;
        }
        synchronized (this) {
            if (this.g) {
                return false;
            }
            List<c.a.a.c.c> list = this.f2871f;
            if (list != null && list.remove(cVar)) {
                return true;
            }
            return false;
        }
    }

    @Override // c.a.a.c.d
    public boolean c(c.a.a.c.c cVar) {
        Objects.requireNonNull(cVar, "d is null");
        if (!this.g) {
            synchronized (this) {
                if (!this.g) {
                    List linkedList = this.f2871f;
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        this.f2871f = linkedList;
                    }
                    linkedList.add(cVar);
                    return true;
                }
            }
        }
        cVar.g();
        return false;
    }

    void d(List<c.a.a.c.c> list) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = null;
        Iterator<c.a.a.c.c> it = list.iterator();
        while (it.hasNext()) {
            try {
                it.next().g();
            } catch (Throwable th) {
                io.reactivex.rxjava3.exceptions.a.b(th);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th);
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw c.a.a.e.h.a.d((Throwable) arrayList.get(0));
        }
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
            List<c.a.a.c.c> list = this.f2871f;
            this.f2871f = null;
            d(list);
        }
    }
}
