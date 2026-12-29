package com.google.android.gms.drive.metadata.internal;

import android.os.Bundle;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes.dex */
public class r extends com.google.android.gms.drive.metadata.c<String> {
    public r(String str, int i) {
        super(str, i);
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ void d(Bundle bundle, String str) {
        bundle.putString(getName(), str);
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ String f(Bundle bundle) {
        return bundle.getString(getName());
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ String h(DataHolder dataHolder, int i, int i2) {
        return dataHolder.b2(getName(), i, i2);
    }
}
