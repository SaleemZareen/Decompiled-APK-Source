package com.bumptech.glide.load.m;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: DataUrlLoader.java */
/* JADX INFO: loaded from: classes.dex */
public final class e<Model, Data> implements n<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<Data> f3383a;

    /* JADX INFO: compiled from: DataUrlLoader.java */
    public interface a<Data> {
        Class<Data> a();

        void b(Data data) throws IOException;

        Data c(String str) throws IllegalArgumentException;
    }

    /* JADX INFO: compiled from: DataUrlLoader.java */
    private static final class b<Data> implements com.bumptech.glide.load.l.d<Data> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f3384f;
        private final a<Data> g;
        private Data h;

        b(String str, a<Data> aVar) {
            this.f3384f = str;
            this.g = aVar;
        }

        @Override // com.bumptech.glide.load.l.d
        public Class<Data> a() {
            return this.g.a();
        }

        @Override // com.bumptech.glide.load.l.d
        public void b() {
            try {
                this.g.b(this.h);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.l.d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.l.d
        public com.bumptech.glide.load.a e() {
            return com.bumptech.glide.load.a.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.l.d
        public void f(com.bumptech.glide.g gVar, com.bumptech.glide.load.l.d.a<? super Data> aVar) {
            try {
                Data dataC = this.g.c(this.f3384f);
                this.h = dataC;
                aVar.d(dataC);
            } catch (IllegalArgumentException e2) {
                aVar.c(e2);
            }
        }
    }

    /* JADX INFO: compiled from: DataUrlLoader.java */
    public static final class c<Model> implements o<Model, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a<InputStream> f3385a = new a(this);

        /* JADX INFO: compiled from: DataUrlLoader.java */
        class a implements a<InputStream> {
            a(c cVar) {
            }

            @Override // com.bumptech.glide.load.m.e.a
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.m.e.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // com.bumptech.glide.load.m.e.a
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public InputStream c(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // com.bumptech.glide.load.m.o
        public n<Model, InputStream> b(r rVar) {
            return new e(this.f3385a);
        }
    }

    public e(a<Data> aVar) {
        this.f3383a = aVar;
    }

    @Override // com.bumptech.glide.load.m.n
    public n.a<Data> a(Model model, int i, int i2, com.bumptech.glide.load.h hVar) {
        return new n.a<>(new com.bumptech.glide.q.c(model), new b(model.toString(), this.f3383a));
    }

    @Override // com.bumptech.glide.load.m.n
    public boolean b(Model model) {
        return model.toString().startsWith("data:image");
    }
}
