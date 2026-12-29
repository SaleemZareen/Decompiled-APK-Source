package com.bumptech.glide.load.engine.a0;

import com.bumptech.glide.r.k;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: SafeKeyGenerator.java */
/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.r.g<com.bumptech.glide.load.f, String> f3213a = new com.bumptech.glide.r.g<>(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a.h.k.e<b> f3214b = com.bumptech.glide.r.l.a.d(10, new a(this));

    /* JADX INFO: compiled from: SafeKeyGenerator.java */
    class a implements com.bumptech.glide.r.l.a.d<b> {
        a(j jVar) {
        }

        @Override // com.bumptech.glide.r.l.a.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    /* JADX INFO: compiled from: SafeKeyGenerator.java */
    private static final class b implements com.bumptech.glide.r.l.a.f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final MessageDigest f3215f;
        private final com.bumptech.glide.r.l.c g = com.bumptech.glide.r.l.c.a();

        b(MessageDigest messageDigest) {
            this.f3215f = messageDigest;
        }

        @Override // com.bumptech.glide.r.l.a.f
        public com.bumptech.glide.r.l.c i() {
            return this.g;
        }
    }

    private String a(com.bumptech.glide.load.f fVar) {
        b bVarB = this.f3214b.b();
        com.bumptech.glide.r.j.d(bVarB);
        b bVar = bVarB;
        try {
            fVar.b(bVar.f3215f);
            return k.s(bVar.f3215f.digest());
        } finally {
            this.f3214b.a(bVar);
        }
    }

    public String b(com.bumptech.glide.load.f fVar) {
        String strG;
        synchronized (this.f3213a) {
            strG = this.f3213a.g(fVar);
        }
        if (strG == null) {
            strG = a(fVar);
        }
        synchronized (this.f3213a) {
            this.f3213a.k(fVar, strG);
        }
        return strG;
    }
}
