package com.bumptech.glide.load.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: LoadPath.java */
/* JADX INFO: loaded from: classes.dex */
public class s<Data, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.h.k.e<List<Throwable>> f3296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<? extends i<Data, ResourceType, Transcode>> f3297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3298c;

    public s(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<i<Data, ResourceType, Transcode>> list, a.h.k.e<List<Throwable>> eVar) {
        this.f3296a = eVar;
        com.bumptech.glide.r.j.c(list);
        this.f3297b = list;
        this.f3298c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private u<Transcode> b(com.bumptech.glide.load.l.e<Data> eVar, com.bumptech.glide.load.h hVar, int i, int i2, i.a<ResourceType> aVar, List<Throwable> list) throws GlideException {
        int size = this.f3297b.size();
        u<Transcode> uVarA = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                uVarA = this.f3297b.get(i3).a(eVar, i, i2, hVar, aVar);
            } catch (GlideException e2) {
                list.add(e2);
            }
            if (uVarA != null) {
                break;
            }
        }
        if (uVarA != null) {
            return uVarA;
        }
        throw new GlideException(this.f3298c, new ArrayList(list));
    }

    public u<Transcode> a(com.bumptech.glide.load.l.e<Data> eVar, com.bumptech.glide.load.h hVar, int i, int i2, i.a<ResourceType> aVar) throws GlideException {
        List<Throwable> listB = this.f3296a.b();
        com.bumptech.glide.r.j.d(listB);
        List<Throwable> list = listB;
        try {
            return b(eVar, hVar, i, i2, aVar, list);
        } finally {
            this.f3296a.a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f3297b.toArray()) + '}';
    }
}
