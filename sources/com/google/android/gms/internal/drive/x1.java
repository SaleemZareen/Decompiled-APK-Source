package com.google.android.gms.internal.drive;

import com.google.android.gms.common.data.BitmapTeleporter;
import com.google.android.gms.common.data.DataHolder;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
final class x1 extends com.google.android.gms.drive.metadata.internal.l<BitmapTeleporter> {
    x1(String str, Collection collection, Collection collection2, int i) {
        super(str, collection, collection2, 4400000);
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ Object h(DataHolder dataHolder, int i, int i2) {
        throw new IllegalStateException("Thumbnail field is write only");
    }
}
