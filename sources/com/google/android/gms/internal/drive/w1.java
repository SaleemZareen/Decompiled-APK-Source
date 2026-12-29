package com.google.android.gms.internal.drive;

import com.google.android.gms.common.data.DataHolder;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
final class w1 extends com.google.android.gms.drive.metadata.internal.b {
    w1(String str, Collection collection, Collection collection2, int i) {
        super(str, collection, collection2, 7000000);
    }

    @Override // com.google.android.gms.drive.metadata.internal.b, com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ Boolean h(DataHolder dataHolder, int i, int i2) {
        return h(dataHolder, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.drive.metadata.internal.b
    /* JADX INFO: renamed from: i */
    public final Boolean h(DataHolder dataHolder, int i, int i2) {
        return Boolean.valueOf(dataHolder.X1("trashed", i, i2) == 2);
    }
}
