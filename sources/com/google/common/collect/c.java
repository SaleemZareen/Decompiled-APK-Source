package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: compiled from: CollectPreconditions.java */
/* JADX INFO: loaded from: classes.dex */
final class c {
    @CanIgnoreReturnValue
    static int a(int i, String str) {
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i);
    }

    static void b(boolean z) {
        com.google.common.base.k.p(z, "no calls to next() since the last call to remove()");
    }
}
