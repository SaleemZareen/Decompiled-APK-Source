package com.google.android.gms.internal.drive;

import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes.dex */
public final class f2 extends com.google.android.gms.drive.metadata.internal.b implements com.google.android.gms.drive.metadata.b<Boolean> {
    public f2(String str, int i) {
        super(str, 4100000);
    }

    @Override // com.google.android.gms.drive.metadata.internal.b, com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ Boolean h(DataHolder dataHolder, int i, int i2) {
        return h(dataHolder, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.drive.metadata.internal.b
    /* JADX INFO: renamed from: i */
    public final Boolean h(DataHolder dataHolder, int i, int i2) {
        return Boolean.valueOf(dataHolder.X1(getName(), i, i2) != 0);
    }
}
