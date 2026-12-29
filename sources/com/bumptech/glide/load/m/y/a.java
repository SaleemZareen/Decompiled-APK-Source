package com.bumptech.glide.load.m.y;

import com.bumptech.glide.load.h;
import com.bumptech.glide.load.l.j;
import com.bumptech.glide.load.m.g;
import com.bumptech.glide.load.m.m;
import com.bumptech.glide.load.m.n;
import com.bumptech.glide.load.m.o;
import com.bumptech.glide.load.m.r;
import java.io.InputStream;

/* JADX INFO: compiled from: HttpGlideUrlLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements n<g, InputStream> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.bumptech.glide.load.g<Integer> f3446b = com.bumptech.glide.load.g.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m<g, g> f3447a;

    /* JADX INFO: renamed from: com.bumptech.glide.load.m.y.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HttpGlideUrlLoader.java */
    public static class C0127a implements o<g, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m<g, g> f3448a = new m<>(500);

        @Override // com.bumptech.glide.load.m.o
        public n<g, InputStream> b(r rVar) {
            return new a(this.f3448a);
        }
    }

    public a(m<g, g> mVar) {
        this.f3447a = mVar;
    }

    @Override // com.bumptech.glide.load.m.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> a(g gVar, int i, int i2, h hVar) {
        m<g, g> mVar = this.f3447a;
        if (mVar != null) {
            g gVarA = mVar.a(gVar, 0, 0);
            if (gVarA == null) {
                this.f3447a.b(gVar, 0, 0, gVar);
            } else {
                gVar = gVarA;
            }
        }
        return new n.a<>(gVar, new j(gVar, ((Integer) hVar.c(f3446b)).intValue()));
    }

    @Override // com.bumptech.glide.load.m.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(g gVar) {
        return true;
    }
}
