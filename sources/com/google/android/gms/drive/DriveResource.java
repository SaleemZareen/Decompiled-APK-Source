package com.google.android.gms.drive;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;

/* JADX INFO: loaded from: classes.dex */
public interface DriveResource {

    @Deprecated
    public interface MetadataResult extends h {
    }

    @Deprecated
    e<Status> a(com.google.android.gms.common.api.d dVar);

    DriveId d();
}
