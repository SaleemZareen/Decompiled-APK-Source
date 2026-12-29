package com.bumptech.glide.load.n.g;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: GifBitmapProvider.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements com.bumptech.glide.l.a.InterfaceC0114a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.z.e f3528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.z.b f3529b;

    public b(com.bumptech.glide.load.engine.z.e eVar, com.bumptech.glide.load.engine.z.b bVar) {
        this.f3528a = eVar;
        this.f3529b = bVar;
    }

    @Override // com.bumptech.glide.l.a.InterfaceC0114a
    public Bitmap a(int i, int i2, Bitmap.Config config) {
        return this.f3528a.e(i, i2, config);
    }

    @Override // com.bumptech.glide.l.a.InterfaceC0114a
    public void b(byte[] bArr) {
        com.bumptech.glide.load.engine.z.b bVar = this.f3529b;
        if (bVar == null) {
            return;
        }
        bVar.d(bArr);
    }

    @Override // com.bumptech.glide.l.a.InterfaceC0114a
    public byte[] c(int i) {
        com.bumptech.glide.load.engine.z.b bVar = this.f3529b;
        return bVar == null ? new byte[i] : (byte[]) bVar.e(i, byte[].class);
    }

    @Override // com.bumptech.glide.l.a.InterfaceC0114a
    public void d(int[] iArr) {
        com.bumptech.glide.load.engine.z.b bVar = this.f3529b;
        if (bVar == null) {
            return;
        }
        bVar.d(iArr);
    }

    @Override // com.bumptech.glide.l.a.InterfaceC0114a
    public int[] e(int i) {
        com.bumptech.glide.load.engine.z.b bVar = this.f3529b;
        return bVar == null ? new int[i] : (int[]) bVar.e(i, int[].class);
    }

    @Override // com.bumptech.glide.l.a.InterfaceC0114a
    public void f(Bitmap bitmap) {
        this.f3528a.d(bitmap);
    }
}
