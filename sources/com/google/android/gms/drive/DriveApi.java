package com.google.android.gms.drive;

import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.h;
import com.google.android.gms.drive.query.Query;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface DriveApi {

    @Deprecated
    public interface DriveContentsResult extends h {
        DriveContents d1();
    }

    @Deprecated
    public interface DriveIdResult extends h {
        DriveId d();
    }

    @Deprecated
    public interface MetadataBufferResult extends g, h {
        MetadataBuffer g1();
    }

    @Deprecated
    e<MetadataBufferResult> a(com.google.android.gms.common.api.d dVar, Query query);

    @Deprecated
    e<DriveContentsResult> b(com.google.android.gms.common.api.d dVar);

    @Deprecated
    e<DriveIdResult> c(com.google.android.gms.common.api.d dVar, String str);

    @Deprecated
    DriveFolder d(com.google.android.gms.common.api.d dVar);

    @Deprecated
    OpenFileActivityBuilder e();
}
