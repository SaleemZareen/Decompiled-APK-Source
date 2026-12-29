package com.bumptech.glide.load.n.d;

import com.bumptech.glide.load.l.e;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ByteBufferRewinder.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements e<ByteBuffer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f3516a;

    /* JADX INFO: renamed from: com.bumptech.glide.load.n.d.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteBufferRewinder.java */
    public static class C0128a implements e.a<ByteBuffer> {
        @Override // com.bumptech.glide.load.l.e.a
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.l.e.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public e<ByteBuffer> b(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }
    }

    public a(ByteBuffer byteBuffer) {
        this.f3516a = byteBuffer;
    }

    @Override // com.bumptech.glide.load.l.e
    public void b() {
    }

    @Override // com.bumptech.glide.load.l.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ByteBuffer a() {
        this.f3516a.position(0);
        return this.f3516a;
    }
}
