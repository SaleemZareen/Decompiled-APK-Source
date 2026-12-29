package com.bumptech.glide.load.n.e;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.q;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.r.j;

/* JADX INFO: compiled from: DrawableResource.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<T extends Drawable> implements u<T>, q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final T f3519f;

    public b(T t) {
        j.d(t);
        this.f3519f = t;
    }

    @Override // com.bumptech.glide.load.engine.q
    public void a() {
        T t = this.f3519f;
        if (t instanceof BitmapDrawable) {
            ((BitmapDrawable) t).getBitmap().prepareToDraw();
        } else if (t instanceof com.bumptech.glide.load.n.g.c) {
            ((com.bumptech.glide.load.n.g.c) t).e().prepareToDraw();
        }
    }

    @Override // com.bumptech.glide.load.engine.u
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final T get() {
        Drawable.ConstantState constantState = this.f3519f.getConstantState();
        return constantState == null ? this.f3519f : (T) constantState.newDrawable();
    }
}
