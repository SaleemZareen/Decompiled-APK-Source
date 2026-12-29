package com.google.android.gms.drive;

import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;

/* JADX INFO: loaded from: classes.dex */
public interface DriveFolder extends DriveResource {

    @Deprecated
    public interface DriveFileResult extends h {
    }

    @Deprecated
    public interface DriveFolderResult extends h {
        DriveFolder g0();
    }

    @Deprecated
    e<DriveFileResult> b(com.google.android.gms.common.api.d dVar, MetadataChangeSet metadataChangeSet, DriveContents driveContents);

    @Deprecated
    e<DriveFolderResult> c(com.google.android.gms.common.api.d dVar, MetadataChangeSet metadataChangeSet);
}
