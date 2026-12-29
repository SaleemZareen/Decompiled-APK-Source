package com.bumptech.glide.load.l;

import com.bumptech.glide.load.n.c.r;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: InputStreamRewinder.java */
/* JADX INFO: loaded from: classes.dex */
public final class k implements e<InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f3361a;

    /* JADX INFO: compiled from: InputStreamRewinder.java */
    public static final class a implements e.a<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.load.engine.z.b f3362a;

        public a(com.bumptech.glide.load.engine.z.b bVar) {
            this.f3362a = bVar;
        }

        @Override // com.bumptech.glide.load.l.e.a
        public Class<InputStream> a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.l.e.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public e<InputStream> b(InputStream inputStream) {
            return new k(inputStream, this.f3362a);
        }
    }

    k(InputStream inputStream, com.bumptech.glide.load.engine.z.b bVar) {
        r rVar = new r(inputStream, bVar);
        this.f3361a = rVar;
        rVar.mark(5242880);
    }

    @Override // com.bumptech.glide.load.l.e
    public void b() {
        this.f3361a.d();
    }

    @Override // com.bumptech.glide.load.l.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InputStream a() throws IOException {
        this.f3361a.reset();
        return this.f3361a;
    }
}
