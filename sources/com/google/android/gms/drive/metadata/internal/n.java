package com.google.android.gms.drive.metadata.internal;

import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.DriveId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class n extends k<DriveId> implements Object<DriveId> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f5168c = new o();

    public n(int i) {
        super("parents", Collections.emptySet(), Arrays.asList("parentsExtra", "dbInstanceId", "parentsExtraHolder"), 4100000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void k(DataHolder dataHolder) {
        Bundle bundleZ1 = dataHolder.Z1();
        if (bundleZ1 == null) {
            return;
        }
        synchronized (dataHolder) {
            DataHolder dataHolder2 = (DataHolder) bundleZ1.getParcelable("parentsExtraHolder");
            if (dataHolder2 != null) {
                dataHolder2.close();
                bundleZ1.remove("parentsExtraHolder");
            }
        }
    }

    @Override // com.google.android.gms.drive.metadata.internal.k, com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ Object f(Bundle bundle) {
        return f(bundle);
    }

    @Override // com.google.android.gms.drive.metadata.d, com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ Object h(DataHolder dataHolder, int i, int i2) {
        return h(dataHolder, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.drive.metadata.d
    /* JADX INFO: renamed from: i */
    public final Collection<DriveId> h(DataHolder dataHolder, int i, int i2) {
        Bundle bundleZ1 = dataHolder.Z1();
        ArrayList parcelableArrayList = bundleZ1.getParcelableArrayList("parentsExtra");
        if (parcelableArrayList == null) {
            if (bundleZ1.getParcelable("parentsExtraHolder") != null) {
                synchronized (dataHolder) {
                    DataHolder dataHolder2 = (DataHolder) dataHolder.Z1().getParcelable("parentsExtraHolder");
                    if (dataHolder2 != null) {
                        try {
                            int count = dataHolder.getCount();
                            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(count);
                            HashMap map = new HashMap(count);
                            for (int i3 = 0; i3 < count; i3++) {
                                int iC2 = dataHolder.c2(i3);
                                ParentDriveIdSet parentDriveIdSet = new ParentDriveIdSet();
                                arrayList.add(parentDriveIdSet);
                                map.put(Long.valueOf(dataHolder.Y1("sqlId", i3, iC2)), parentDriveIdSet);
                            }
                            Bundle bundleZ2 = dataHolder2.Z1();
                            String string = bundleZ2.getString("childSqlIdColumn");
                            String string2 = bundleZ2.getString("parentSqlIdColumn");
                            String string3 = bundleZ2.getString("parentResIdColumn");
                            int count2 = dataHolder2.getCount();
                            for (int i4 = 0; i4 < count2; i4++) {
                                int iC3 = dataHolder2.c2(i4);
                                ParentDriveIdSet parentDriveIdSet2 = (ParentDriveIdSet) map.get(Long.valueOf(dataHolder2.Y1(string, i4, iC3)));
                                parentDriveIdSet2.f5164f.add(new zzq(dataHolder2.b2(string3, i4, iC3), dataHolder2.Y1(string2, i4, iC3), 1));
                            }
                            dataHolder.Z1().putParcelableArrayList("parentsExtra", arrayList);
                            dataHolder2.close();
                            dataHolder.Z1().remove("parentsExtraHolder");
                        } catch (Throwable th) {
                            dataHolder2.close();
                            dataHolder.Z1().remove("parentsExtraHolder");
                            throw th;
                        }
                    }
                }
                parcelableArrayList = bundleZ1.getParcelableArrayList("parentsExtra");
            }
            if (parcelableArrayList == null) {
                return null;
            }
        }
        long j = bundleZ1.getLong("dbInstanceId");
        ParentDriveIdSet parentDriveIdSet3 = (ParentDriveIdSet) parcelableArrayList.get(i);
        HashSet hashSet = new HashSet();
        for (zzq zzqVar : parentDriveIdSet3.f5164f) {
            hashSet.add(new DriveId(zzqVar.f5170f, zzqVar.g, j, zzqVar.h));
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.drive.metadata.internal.k
    /* JADX INFO: renamed from: j */
    public final Collection<DriveId> f(Bundle bundle) {
        Collection collectionF = super.f(bundle);
        if (collectionF == null) {
            return null;
        }
        return new HashSet(collectionF);
    }
}
