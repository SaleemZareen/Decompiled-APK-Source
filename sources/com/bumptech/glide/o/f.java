package com.bumptech.glide.o;

import com.bumptech.glide.load.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ResourceEncoderRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<?>> f3598a = new ArrayList();

    /* JADX INFO: compiled from: ResourceEncoderRegistry.java */
    private static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f3599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final j<T> f3600b;

        a(Class<T> cls, j<T> jVar) {
            this.f3599a = cls;
            this.f3600b = jVar;
        }

        boolean a(Class<?> cls) {
            return this.f3599a.isAssignableFrom(cls);
        }
    }

    public synchronized <Z> void a(Class<Z> cls, j<Z> jVar) {
        this.f3598a.add(new a<>(cls, jVar));
    }

    public synchronized <Z> j<Z> b(Class<Z> cls) {
        int i = 0;
        int size = this.f3598a.size();
        while (true) {
            if (i >= size) {
                return null;
            }
            a<?> aVar = this.f3598a.get(i);
            if (aVar.a(cls)) {
                return (j<Z>) aVar.f3600b;
            }
            i++;
        }
    }
}
