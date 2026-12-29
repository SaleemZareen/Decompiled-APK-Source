package com.bumptech.glide.q;

import com.bumptech.glide.load.f;
import com.bumptech.glide.r.j;
import java.security.MessageDigest;

/* JADX INFO: compiled from: ObjectKey.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f3627b;

    public c(Object obj) {
        j.d(obj);
        this.f3627b = obj;
    }

    @Override // com.bumptech.glide.load.f
    public void b(MessageDigest messageDigest) {
        messageDigest.update(this.f3627b.toString().getBytes(f.f3347a));
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f3627b.equals(((c) obj).f3627b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        return this.f3627b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f3627b + '}';
    }
}
