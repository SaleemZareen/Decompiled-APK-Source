package com.bumptech.glide.o;

import com.bumptech.glide.load.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ResourceDecoderRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f3593a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, List<a<?, ?>>> f3594b = new HashMap();

    /* JADX INFO: compiled from: ResourceDecoderRegistry.java */
    private static class a<T, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f3595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<R> f3596b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final i<T, R> f3597c;

        public a(Class<T> cls, Class<R> cls2, i<T, R> iVar) {
            this.f3595a = cls;
            this.f3596b = cls2;
            this.f3597c = iVar;
        }

        public boolean a(Class<?> cls, Class<?> cls2) {
            return this.f3595a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f3596b);
        }
    }

    private synchronized List<a<?, ?>> c(String str) {
        List<a<?, ?>> arrayList;
        if (!this.f3593a.contains(str)) {
            this.f3593a.add(str);
        }
        arrayList = this.f3594b.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f3594b.put(str, arrayList);
        }
        return arrayList;
    }

    public synchronized <T, R> void a(String str, i<T, R> iVar, Class<T> cls, Class<R> cls2) {
        c(str).add(new a<>(cls, cls2, iVar));
    }

    public synchronized <T, R> List<i<T, R>> b(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f3593a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f3594b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f3597c);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized <T, R> List<Class<R>> d(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f3593a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f3594b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f3596b)) {
                        arrayList.add(aVar.f3596b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void e(List<String> list) {
        ArrayList<String> arrayList = new ArrayList(this.f3593a);
        this.f3593a.clear();
        this.f3593a.addAll(list);
        for (String str : arrayList) {
            if (!list.contains(str)) {
                this.f3593a.add(str);
            }
        }
    }
}
