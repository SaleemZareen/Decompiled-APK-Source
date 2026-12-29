package com.google.common.collect;

/* JADX INFO: compiled from: Hashing.java */
/* JADX INFO: loaded from: classes.dex */
final class g {
    static int a(int i) {
        return Integer.rotateLeft(i * (-862048943), 15) * 461845907;
    }

    static int b(Object obj) {
        return a(obj == null ? 0 : obj.hashCode());
    }
}
