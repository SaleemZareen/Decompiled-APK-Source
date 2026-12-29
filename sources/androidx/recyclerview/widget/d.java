package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AsyncListDiffer.java */
/* JADX INFO: loaded from: classes.dex */
public class d<T> {
    private static final Executor h = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f1924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final androidx.recyclerview.widget.c<T> f1925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Executor f1926c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<T> f1928e;
    int g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<b<T>> f1927d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<T> f1929f = Collections.emptyList();

    /* JADX INFO: compiled from: AsyncListDiffer.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ List f1930f;
        final /* synthetic */ List g;
        final /* synthetic */ int h;
        final /* synthetic */ Runnable i;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AsyncListDiffer.java */
        class C0070a extends h.b {
            C0070a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.h.b
            public boolean a(int i, int i2) {
                Object obj = a.this.f1930f.get(i);
                Object obj2 = a.this.g.get(i2);
                if (obj != null && obj2 != null) {
                    return d.this.f1925b.b().areContentsTheSame(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.h.b
            public boolean b(int i, int i2) {
                Object obj = a.this.f1930f.get(i);
                Object obj2 = a.this.g.get(i2);
                if (obj == null || obj2 == null) {
                    return obj == null && obj2 == null;
                }
                return d.this.f1925b.b().areItemsTheSame(obj, obj2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.h.b
            public Object c(int i, int i2) {
                Object obj = a.this.f1930f.get(i);
                Object obj2 = a.this.g.get(i2);
                if (obj == null || obj2 == null) {
                    throw new AssertionError();
                }
                return d.this.f1925b.b().getChangePayload(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.h.b
            public int d() {
                return a.this.g.size();
            }

            @Override // androidx.recyclerview.widget.h.b
            public int e() {
                return a.this.f1930f.size();
            }
        }

        /* JADX INFO: compiled from: AsyncListDiffer.java */
        class b implements Runnable {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ h.c f1932f;

            b(h.c cVar) {
                this.f1932f = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                d dVar = d.this;
                if (dVar.g == aVar.h) {
                    dVar.c(aVar.g, this.f1932f, aVar.i);
                }
            }
        }

        a(List list, List list2, int i, Runnable runnable) {
            this.f1930f = list;
            this.g = list2;
            this.h = i;
            this.i = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f1926c.execute(new b(h.a(new C0070a())));
        }
    }

    /* JADX INFO: compiled from: AsyncListDiffer.java */
    public interface b<T> {
        void a(List<T> list, List<T> list2);
    }

    /* JADX INFO: compiled from: AsyncListDiffer.java */
    private static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Handler f1933a = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f1933a.post(runnable);
        }
    }

    public d(n nVar, androidx.recyclerview.widget.c<T> cVar) {
        this.f1924a = nVar;
        this.f1925b = cVar;
        if (cVar.c() != null) {
            this.f1926c = cVar.c();
        } else {
            this.f1926c = h;
        }
    }

    private void d(List<T> list, Runnable runnable) {
        Iterator<b<T>> it = this.f1927d.iterator();
        while (it.hasNext()) {
            it.next().a(list, this.f1929f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public void a(b<T> bVar) {
        this.f1927d.add(bVar);
    }

    public List<T> b() {
        return this.f1929f;
    }

    void c(List<T> list, h.c cVar, Runnable runnable) {
        List<T> list2 = this.f1929f;
        this.f1928e = list;
        this.f1929f = Collections.unmodifiableList(list);
        cVar.d(this.f1924a);
        d(list2, runnable);
    }

    public void e(List<T> list) {
        f(list, null);
    }

    public void f(List<T> list, Runnable runnable) {
        int i = this.g + 1;
        this.g = i;
        List<T> list2 = this.f1928e;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List<T> list3 = this.f1929f;
        if (list == null) {
            int size = list2.size();
            this.f1928e = null;
            this.f1929f = Collections.emptyList();
            this.f1924a.a(0, size);
            d(list3, runnable);
            return;
        }
        if (list2 != null) {
            this.f1925b.a().execute(new a(list2, list, i, runnable));
            return;
        }
        this.f1928e = list;
        this.f1929f = Collections.unmodifiableList(list);
        this.f1924a.c(0, list.size());
        d(list3, runnable);
    }
}
