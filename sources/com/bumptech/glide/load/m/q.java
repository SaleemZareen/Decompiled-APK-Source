package com.bumptech.glide.load.m;

import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MultiModelLoader.java */
/* JADX INFO: loaded from: classes.dex */
class q<Model, Data> implements n<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<n<Model, Data>> f3416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a.h.k.e<List<Throwable>> f3417b;

    /* JADX INFO: compiled from: MultiModelLoader.java */
    static class a<Data> implements com.bumptech.glide.load.l.d<Data>, com.bumptech.glide.load.l.d.a<Data> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List<com.bumptech.glide.load.l.d<Data>> f3418f;
        private final a.h.k.e<List<Throwable>> g;
        private int h;
        private com.bumptech.glide.g i;
        private com.bumptech.glide.load.l.d.a<? super Data> j;
        private List<Throwable> k;
        private boolean l;

        a(List<com.bumptech.glide.load.l.d<Data>> list, a.h.k.e<List<Throwable>> eVar) {
            this.g = eVar;
            com.bumptech.glide.r.j.c(list);
            this.f3418f = list;
            this.h = 0;
        }

        private void g() {
            if (this.l) {
                return;
            }
            if (this.h < this.f3418f.size() - 1) {
                this.h++;
                f(this.i, this.j);
            } else {
                com.bumptech.glide.r.j.d(this.k);
                this.j.c(new GlideException("Fetch failed", new ArrayList(this.k)));
            }
        }

        @Override // com.bumptech.glide.load.l.d
        public Class<Data> a() {
            return this.f3418f.get(0).a();
        }

        @Override // com.bumptech.glide.load.l.d
        public void b() {
            List<Throwable> list = this.k;
            if (list != null) {
                this.g.a(list);
            }
            this.k = null;
            Iterator<com.bumptech.glide.load.l.d<Data>> it = this.f3418f.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        @Override // com.bumptech.glide.load.l.d.a
        public void c(Exception exc) {
            List<Throwable> list = this.k;
            com.bumptech.glide.r.j.d(list);
            list.add(exc);
            g();
        }

        @Override // com.bumptech.glide.load.l.d
        public void cancel() {
            this.l = true;
            Iterator<com.bumptech.glide.load.l.d<Data>> it = this.f3418f.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // com.bumptech.glide.load.l.d.a
        public void d(Data data) {
            if (data != null) {
                this.j.d(data);
            } else {
                g();
            }
        }

        @Override // com.bumptech.glide.load.l.d
        public com.bumptech.glide.load.a e() {
            return this.f3418f.get(0).e();
        }

        @Override // com.bumptech.glide.load.l.d
        public void f(com.bumptech.glide.g gVar, com.bumptech.glide.load.l.d.a<? super Data> aVar) {
            this.i = gVar;
            this.j = aVar;
            this.k = this.g.b();
            this.f3418f.get(this.h).f(gVar, this);
            if (this.l) {
                cancel();
            }
        }
    }

    q(List<n<Model, Data>> list, a.h.k.e<List<Throwable>> eVar) {
        this.f3416a = list;
        this.f3417b = eVar;
    }

    @Override // com.bumptech.glide.load.m.n
    public n.a<Data> a(Model model, int i, int i2, com.bumptech.glide.load.h hVar) {
        n.a<Data> aVarA;
        int size = this.f3416a.size();
        ArrayList arrayList = new ArrayList(size);
        com.bumptech.glide.load.f fVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            n<Model, Data> nVar = this.f3416a.get(i3);
            if (nVar.b(model) && (aVarA = nVar.a(model, i, i2, hVar)) != null) {
                fVar = aVarA.f3409a;
                arrayList.add(aVarA.f3411c);
            }
        }
        if (arrayList.isEmpty() || fVar == null) {
            return null;
        }
        return new n.a<>(fVar, new a(arrayList, this.f3417b));
    }

    @Override // com.bumptech.glide.load.m.n
    public boolean b(Model model) {
        Iterator<n<Model, Data>> it = this.f3416a.iterator();
        while (it.hasNext()) {
            if (it.next().b(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f3416a.toArray()) + '}';
    }
}
