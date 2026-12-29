package com.bumptech.glide.load.engine.a0;

import android.annotation.SuppressLint;
import com.bumptech.glide.load.engine.u;

/* JADX INFO: compiled from: LruResourceCache.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends com.bumptech.glide.r.g<com.bumptech.glide.load.f, u<?>> implements h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h.a f3201d;

    public g(long j) {
        super(j);
    }

    @Override // com.bumptech.glide.load.engine.a0.h
    @SuppressLint({"InlinedApi"})
    public void a(int i) {
        if (i >= 40) {
            b();
        } else if (i >= 20 || i == 15) {
            m(h() / 2);
        }
    }

    @Override // com.bumptech.glide.load.engine.a0.h
    public void c(h.a aVar) {
        this.f3201d = aVar;
    }

    @Override // com.bumptech.glide.load.engine.a0.h
    public /* bridge */ /* synthetic */ u d(com.bumptech.glide.load.f fVar, u uVar) {
        return (u) super.k(fVar, uVar);
    }

    @Override // com.bumptech.glide.load.engine.a0.h
    public /* bridge */ /* synthetic */ u e(com.bumptech.glide.load.f fVar) {
        return (u) super.l(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.r.g
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int i(u<?> uVar) {
        return uVar == null ? super.i(null) : uVar.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.r.g
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void j(com.bumptech.glide.load.f fVar, u<?> uVar) {
        h.a aVar = this.f3201d;
        if (aVar == null || uVar == null) {
            return;
        }
        aVar.a(uVar);
    }
}
