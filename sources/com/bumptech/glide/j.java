package com.bumptech.glide;

import com.bumptech.glide.j;

/* JADX INFO: compiled from: TransitionOptions.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class j<CHILD extends j<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.bumptech.glide.p.k.c<? super TranscodeType> f3131f = com.bumptech.glide.p.k.a.b();

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    final com.bumptech.glide.p.k.c<? super TranscodeType> c() {
        return this.f3131f;
    }
}
