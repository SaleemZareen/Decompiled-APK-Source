package com.google.android.gms.common.data;

import java.io.Closeable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public interface b<T> extends Iterable<T>, com.google.android.gms.common.api.g, Closeable {
    T get(int i);

    int getCount();
}
