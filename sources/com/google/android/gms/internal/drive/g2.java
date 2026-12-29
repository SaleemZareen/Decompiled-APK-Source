package com.google.android.gms.internal.drive;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.metadata.CustomPropertyKey;
import com.google.android.gms.drive.metadata.internal.AppVisibleCustomProperties;
import com.google.android.gms.drive.metadata.internal.zzc;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class g2 extends com.google.android.gms.drive.metadata.internal.l<AppVisibleCustomProperties> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.drive.metadata.internal.f f5585c = new h2();

    public g2(int i) {
        super("customProperties", Arrays.asList("hasCustomProperties", "sqlId"), Arrays.asList("customPropertiesExtra", "customPropertiesExtraHolder"), 5000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i(DataHolder dataHolder) {
        Bundle bundleZ1 = dataHolder.Z1();
        if (bundleZ1 == null) {
            return;
        }
        synchronized (dataHolder) {
            DataHolder dataHolder2 = (DataHolder) bundleZ1.getParcelable("customPropertiesExtraHolder");
            if (dataHolder2 != null) {
                dataHolder2.close();
                bundleZ1.remove("customPropertiesExtraHolder");
            }
        }
    }

    private static AppVisibleCustomProperties k(DataHolder dataHolder, int i, int i2) {
        Bundle bundleZ1 = dataHolder.Z1();
        SparseArray sparseParcelableArray = bundleZ1.getSparseParcelableArray("customPropertiesExtra");
        if (sparseParcelableArray == null) {
            if (bundleZ1.getParcelable("customPropertiesExtraHolder") != null) {
                synchronized (dataHolder) {
                    DataHolder dataHolder2 = (DataHolder) dataHolder.Z1().getParcelable("customPropertiesExtraHolder");
                    if (dataHolder2 != null) {
                        try {
                            Bundle bundleZ2 = dataHolder2.Z1();
                            String string = bundleZ2.getString("entryIdColumn");
                            String string2 = bundleZ2.getString("keyColumn");
                            String string3 = bundleZ2.getString("visibilityColumn");
                            String string4 = bundleZ2.getString("valueColumn");
                            a.e.d dVar = new a.e.d();
                            for (int i3 = 0; i3 < dataHolder2.getCount(); i3++) {
                                int iC2 = dataHolder2.c2(i3);
                                long jY1 = dataHolder2.Y1(string, i3, iC2);
                                String strB2 = dataHolder2.b2(string2, i3, iC2);
                                int iX1 = dataHolder2.X1(string3, i3, iC2);
                                zzc zzcVar = new zzc(new CustomPropertyKey(strB2, iX1), dataHolder2.b2(string4, i3, iC2));
                                AppVisibleCustomProperties.a aVar = (AppVisibleCustomProperties.a) dVar.g(jY1);
                                if (aVar == null) {
                                    aVar = new AppVisibleCustomProperties.a();
                                    dVar.l(jY1, aVar);
                                }
                                aVar.a(zzcVar);
                            }
                            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
                            for (int i4 = 0; i4 < dataHolder.getCount(); i4++) {
                                AppVisibleCustomProperties.a aVar2 = (AppVisibleCustomProperties.a) dVar.g(dataHolder.Y1("sqlId", i4, dataHolder.c2(i4)));
                                if (aVar2 != null) {
                                    sparseArray.append(i4, aVar2.b());
                                }
                            }
                            dataHolder.Z1().putSparseParcelableArray("customPropertiesExtra", sparseArray);
                            dataHolder2.close();
                            dataHolder.Z1().remove("customPropertiesExtraHolder");
                        } catch (Throwable th) {
                            dataHolder2.close();
                            dataHolder.Z1().remove("customPropertiesExtraHolder");
                            throw th;
                        }
                    }
                }
                sparseParcelableArray = bundleZ1.getSparseParcelableArray("customPropertiesExtra");
            }
            if (sparseParcelableArray == null) {
                return AppVisibleCustomProperties.g;
            }
        }
        return (AppVisibleCustomProperties) sparseParcelableArray.get(i, AppVisibleCustomProperties.g);
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ Object h(DataHolder dataHolder, int i, int i2) {
        return k(dataHolder, i, i2);
    }
}
