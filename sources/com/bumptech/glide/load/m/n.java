package com.bumptech.glide.load.m;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ModelLoader.java */
/* JADX INFO: loaded from: classes.dex */
public interface n<Model, Data> {

    /* JADX INFO: compiled from: ModelLoader.java */
    public static class a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.bumptech.glide.load.f f3409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<com.bumptech.glide.load.f> f3410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.bumptech.glide.load.l.d<Data> f3411c;

        public a(com.bumptech.glide.load.f fVar, com.bumptech.glide.load.l.d<Data> dVar) {
            this(fVar, Collections.emptyList(), dVar);
        }

        public a(com.bumptech.glide.load.f fVar, List<com.bumptech.glide.load.f> list, com.bumptech.glide.load.l.d<Data> dVar) {
            com.bumptech.glide.r.j.d(fVar);
            this.f3409a = fVar;
            com.bumptech.glide.r.j.d(list);
            this.f3410b = list;
            com.bumptech.glide.r.j.d(dVar);
            this.f3411c = dVar;
        }
    }

    a<Data> a(Model model, int i, int i2, com.bumptech.glide.load.h hVar);

    boolean b(Model model);
}
