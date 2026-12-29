package com.google.android.gms.drive.metadata.internal;

import android.os.Bundle;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes.dex */
public class h extends com.google.android.gms.drive.metadata.c<Long> {
    public h(String str, int i) {
        super(str, 4300000);
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ void d(Bundle bundle, Long l) {
        bundle.putLong(getName(), l.longValue());
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ Long f(Bundle bundle) {
        return Long.valueOf(bundle.getLong(getName()));
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ Long h(DataHolder dataHolder, int i, int i2) {
        return Long.valueOf(dataHolder.Y1(getName(), i, i2));
    }
}
