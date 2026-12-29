package com.bumptech.glide.load.engine;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DecodePath.java */
/* JADX INFO: loaded from: classes.dex */
public class i<DataType, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<DataType> f3251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<? extends com.bumptech.glide.load.i<DataType, ResourceType>> f3252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.n.h.e<ResourceType, Transcode> f3253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a.h.k.e<List<Throwable>> f3254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f3255e;

    /* JADX INFO: compiled from: DecodePath.java */
    interface a<ResourceType> {
        u<ResourceType> a(u<ResourceType> uVar);
    }

    public i(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends com.bumptech.glide.load.i<DataType, ResourceType>> list, com.bumptech.glide.load.n.h.e<ResourceType, Transcode> eVar, a.h.k.e<List<Throwable>> eVar2) {
        this.f3251a = cls;
        this.f3252b = list;
        this.f3253c = eVar;
        this.f3254d = eVar2;
        this.f3255e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private u<ResourceType> b(com.bumptech.glide.load.l.e<DataType> eVar, int i, int i2, com.bumptech.glide.load.h hVar) throws GlideException {
        List<Throwable> listB = this.f3254d.b();
        com.bumptech.glide.r.j.d(listB);
        List<Throwable> list = listB;
        try {
            return c(eVar, i, i2, hVar, list);
        } finally {
            this.f3254d.a(list);
        }
    }

    private u<ResourceType> c(com.bumptech.glide.load.l.e<DataType> eVar, int i, int i2, com.bumptech.glide.load.h hVar, List<Throwable> list) throws GlideException {
        int size = this.f3252b.size();
        u<ResourceType> uVarA = null;
        for (int i3 = 0; i3 < size; i3++) {
            com.bumptech.glide.load.i<DataType, ResourceType> iVar = this.f3252b.get(i3);
            try {
                if (iVar.b(eVar.a(), hVar)) {
                    uVarA = iVar.a(eVar.a(), i, i2, hVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e2) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + iVar, e2);
                }
                list.add(e2);
            }
            if (uVarA != null) {
                break;
            }
        }
        if (uVarA != null) {
            return uVarA;
        }
        throw new GlideException(this.f3255e, new ArrayList(list));
    }

    public u<Transcode> a(com.bumptech.glide.load.l.e<DataType> eVar, int i, int i2, com.bumptech.glide.load.h hVar, a<ResourceType> aVar) throws GlideException {
        return this.f3253c.a(aVar.a(b(eVar, i, i2, hVar)), hVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f3251a + ", decoders=" + this.f3252b + ", transcoder=" + this.f3253c + '}';
    }
}
