package com.google.android.gms.internal.drive;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.DriveSpace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class c2 extends com.google.android.gms.drive.metadata.internal.k<DriveSpace> {
    public c2(int i) {
        super("spaces", Arrays.asList("inDriveSpace", "isAppData", "inGooglePhotosSpace"), Collections.emptySet(), 7000000);
    }

    @Override // com.google.android.gms.drive.metadata.d, com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ Object h(DataHolder dataHolder, int i, int i2) {
        return h(dataHolder, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.drive.metadata.d
    /* JADX INFO: renamed from: i */
    public final Collection<DriveSpace> h(DataHolder dataHolder, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        if (dataHolder.W1("inDriveSpace", i, i2)) {
            arrayList.add(DriveSpace.g);
        }
        if (dataHolder.W1("isAppData", i, i2)) {
            arrayList.add(DriveSpace.h);
        }
        if (dataHolder.W1("inGooglePhotosSpace", i, i2)) {
            arrayList.add(DriveSpace.i);
        }
        return arrayList;
    }
}
