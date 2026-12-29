package com.google.android.gms.drive.metadata.internal;

import android.os.Bundle;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes.dex */
public final class g extends com.google.android.gms.drive.metadata.c<Integer> {
    public g(String str, int i) {
        super(str, 4300000);
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ void d(Bundle bundle, Integer num) {
        bundle.putInt(getName(), num.intValue());
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ Integer f(Bundle bundle) {
        return Integer.valueOf(bundle.getInt(getName()));
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ Integer h(DataHolder dataHolder, int i, int i2) {
        return Integer.valueOf(dataHolder.X1(getName(), i, i2));
    }
}
