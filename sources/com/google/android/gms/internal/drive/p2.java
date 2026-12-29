package com.google.android.gms.internal.drive;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.DriveId;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class p2 extends com.google.android.gms.drive.metadata.internal.l<DriveId> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p2 f5643c = new p2();

    private p2() {
        super("driveId", Arrays.asList("sqlId", "resourceId", "mimeType"), Arrays.asList("dbInstanceId"), 4100000);
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final boolean g(DataHolder dataHolder, int i, int i2) {
        Iterator<String> it = e().iterator();
        while (it.hasNext()) {
            if (!dataHolder.d2(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ Object h(DataHolder dataHolder, int i, int i2) {
        long j = dataHolder.Z1().getLong("dbInstanceId");
        boolean zEquals = "application/vnd.google-apps.folder".equals(dataHolder.b2(v1.x.getName(), i, i2));
        String strB2 = dataHolder.b2("resourceId", i, i2);
        return new DriveId("generated-android-null".equals(strB2) ? null : strB2, Long.valueOf(dataHolder.Y1("sqlId", i, i2)).longValue(), j, zEquals ? 1 : 0);
    }
}
