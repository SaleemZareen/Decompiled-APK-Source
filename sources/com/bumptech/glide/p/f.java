package com.bumptech.glide.p;

import com.bumptech.glide.load.engine.j;

/* JADX INFO: compiled from: RequestOptions.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends a<f> {
    private static f F;
    private static f G;

    public static f w0(Class<?> cls) {
        return new f().g(cls);
    }

    public static f x0(j jVar) {
        return new f().h(jVar);
    }

    public static f y0(com.bumptech.glide.load.f fVar) {
        return new f().n0(fVar);
    }

    public static f z0(boolean z) {
        if (z) {
            if (F == null) {
                f fVarP0 = new f().p0(true);
                fVarP0.c();
                F = fVarP0;
            }
            return F;
        }
        if (G == null) {
            f fVarP1 = new f().p0(false);
            fVarP1.c();
            G = fVarP1;
        }
        return G;
    }
}
