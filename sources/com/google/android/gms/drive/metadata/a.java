package com.google.android.gms.drive.metadata;

import android.os.Bundle;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes.dex */
public interface a<T> {
    T a(DataHolder dataHolder, int i, int i2);

    T b(Bundle bundle);

    void c(T t, Bundle bundle);

    String getName();
}
