package com.bumptech.glide;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.m.n;
import com.bumptech.glide.load.m.o;
import com.bumptech.glide.load.m.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Registry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f3099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.o.a f3100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.o.e f3101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.bumptech.glide.o.f f3102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.load.l.f f3103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.bumptech.glide.load.n.h.f f3104f;
    private final com.bumptech.glide.o.b g;
    private final com.bumptech.glide.o.d h = new com.bumptech.glide.o.d();
    private final com.bumptech.glide.o.c i = new com.bumptech.glide.o.c();
    private final a.h.k.e<List<Throwable>> j;

    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(String str) {
            super(str);
        }
    }

    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(Object obj) {
            super("Failed to find any ModelLoaders for model: " + obj);
        }

        public NoModelLoaderAvailableException(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public Registry() {
        a.h.k.e<List<Throwable>> eVarE = com.bumptech.glide.r.l.a.e();
        this.j = eVarE;
        this.f3099a = new p(eVarE);
        this.f3100b = new com.bumptech.glide.o.a();
        this.f3101c = new com.bumptech.glide.o.e();
        this.f3102d = new com.bumptech.glide.o.f();
        this.f3103e = new com.bumptech.glide.load.l.f();
        this.f3104f = new com.bumptech.glide.load.n.h.f();
        this.g = new com.bumptech.glide.o.b();
        r(Arrays.asList("Gif", "Bitmap", "BitmapDrawable"));
    }

    private <Data, TResource, Transcode> List<com.bumptech.glide.load.engine.i<Data, TResource, Transcode>> f(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f3101c.d(cls, cls2)) {
            for (Class cls5 : this.f3104f.b(cls4, cls3)) {
                arrayList.add(new com.bumptech.glide.load.engine.i(cls, cls4, cls5, this.f3101c.b(cls, cls4), this.f3104f.a(cls4, cls5), this.j));
            }
        }
        return arrayList;
    }

    public <Data> Registry a(Class<Data> cls, com.bumptech.glide.load.d<Data> dVar) {
        this.f3100b.a(cls, dVar);
        return this;
    }

    public <TResource> Registry b(Class<TResource> cls, com.bumptech.glide.load.j<TResource> jVar) {
        this.f3102d.a(cls, jVar);
        return this;
    }

    public <Data, TResource> Registry c(Class<Data> cls, Class<TResource> cls2, com.bumptech.glide.load.i<Data, TResource> iVar) {
        e("legacy_append", cls, cls2, iVar);
        return this;
    }

    public <Model, Data> Registry d(Class<Model> cls, Class<Data> cls2, o<Model, Data> oVar) {
        this.f3099a.a(cls, cls2, oVar);
        return this;
    }

    public <Data, TResource> Registry e(String str, Class<Data> cls, Class<TResource> cls2, com.bumptech.glide.load.i<Data, TResource> iVar) {
        this.f3101c.a(str, iVar, cls, cls2);
        return this;
    }

    public List<ImageHeaderParser> g() {
        List<ImageHeaderParser> listB = this.g.b();
        if (listB.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return listB;
    }

    public <Data, TResource, Transcode> s<Data, TResource, Transcode> h(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        s<Data, TResource, Transcode> sVarA = this.i.a(cls, cls2, cls3);
        if (this.i.c(sVarA)) {
            return null;
        }
        if (sVarA == null) {
            List<com.bumptech.glide.load.engine.i<Data, TResource, Transcode>> listF = f(cls, cls2, cls3);
            sVarA = listF.isEmpty() ? null : new s<>(cls, cls2, cls3, listF, this.j);
            this.i.d(cls, cls2, cls3, sVarA);
        }
        return sVarA;
    }

    public <Model> List<n<Model, ?>> i(Model model) {
        List<n<Model, ?>> listD = this.f3099a.d(model);
        if (listD.isEmpty()) {
            throw new NoModelLoaderAvailableException(model);
        }
        return listD;
    }

    public <Model, TResource, Transcode> List<Class<?>> j(Class<Model> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        List<Class<?>> listA = this.h.a(cls, cls2, cls3);
        if (listA == null) {
            listA = new ArrayList<>();
            Iterator<Class<?>> it = this.f3099a.c(cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.f3101c.d(it.next(), cls2)) {
                    if (!this.f3104f.b(cls4, cls3).isEmpty() && !listA.contains(cls4)) {
                        listA.add(cls4);
                    }
                }
            }
            this.h.b(cls, cls2, cls3, Collections.unmodifiableList(listA));
        }
        return listA;
    }

    public <X> com.bumptech.glide.load.j<X> k(u<X> uVar) throws NoResultEncoderAvailableException {
        com.bumptech.glide.load.j<X> jVarB = this.f3102d.b(uVar.f());
        if (jVarB != null) {
            return jVarB;
        }
        throw new NoResultEncoderAvailableException(uVar.f());
    }

    public <X> com.bumptech.glide.load.l.e<X> l(X x) {
        return this.f3103e.a(x);
    }

    public <X> com.bumptech.glide.load.d<X> m(X x) throws NoSourceEncoderAvailableException {
        com.bumptech.glide.load.d<X> dVarB = this.f3100b.b(x.getClass());
        if (dVarB != null) {
            return dVarB;
        }
        throw new NoSourceEncoderAvailableException(x.getClass());
    }

    public boolean n(u<?> uVar) {
        return this.f3102d.b(uVar.f()) != null;
    }

    public Registry o(ImageHeaderParser imageHeaderParser) {
        this.g.a(imageHeaderParser);
        return this;
    }

    public Registry p(com.bumptech.glide.load.l.e.a<?> aVar) {
        this.f3103e.b(aVar);
        return this;
    }

    public <TResource, Transcode> Registry q(Class<TResource> cls, Class<Transcode> cls2, com.bumptech.glide.load.n.h.e<TResource, Transcode> eVar) {
        this.f3104f.c(cls, cls2, eVar);
        return this;
    }

    public final Registry r(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        arrayList.add(0, "legacy_prepend_all");
        arrayList.add("legacy_append");
        this.f3101c.e(arrayList);
        return this;
    }
}
