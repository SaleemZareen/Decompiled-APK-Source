package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.k;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GlideContext.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends ContextWrapper {
    static final j<?, ?> j = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.z.b f3112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Registry f3113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.p.j.f f3114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.bumptech.glide.p.f f3115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<com.bumptech.glide.p.e<Object>> f3116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Class<?>, j<?, ?>> f3117f;
    private final k g;
    private final boolean h;
    private final int i;

    public e(Context context, com.bumptech.glide.load.engine.z.b bVar, Registry registry, com.bumptech.glide.p.j.f fVar, com.bumptech.glide.p.f fVar2, Map<Class<?>, j<?, ?>> map, List<com.bumptech.glide.p.e<Object>> list, k kVar, boolean z, int i) {
        super(context.getApplicationContext());
        this.f3112a = bVar;
        this.f3113b = registry;
        this.f3114c = fVar;
        this.f3115d = fVar2;
        this.f3116e = list;
        this.f3117f = map;
        this.g = kVar;
        this.h = z;
        this.i = i;
    }

    public <X> com.bumptech.glide.p.j.j<ImageView, X> a(ImageView imageView, Class<X> cls) {
        return this.f3114c.a(imageView, cls);
    }

    public com.bumptech.glide.load.engine.z.b b() {
        return this.f3112a;
    }

    public List<com.bumptech.glide.p.e<Object>> c() {
        return this.f3116e;
    }

    public com.bumptech.glide.p.f d() {
        return this.f3115d;
    }

    public <T> j<?, T> e(Class<T> cls) {
        j<?, T> jVar = (j) this.f3117f.get(cls);
        if (jVar == null) {
            for (Map.Entry<Class<?>, j<?, ?>> entry : this.f3117f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    jVar = (j) entry.getValue();
                }
            }
        }
        return jVar == null ? (j<?, T>) j : jVar;
    }

    public k f() {
        return this.g;
    }

    public int g() {
        return this.i;
    }

    public Registry h() {
        return this.f3113b;
    }

    public boolean i() {
        return this.h;
    }
}
