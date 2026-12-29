package com.google.android.gms.drive;

import com.google.android.gms.common.api.e;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public interface DriveFile extends DriveResource {

    @Deprecated
    public interface DownloadProgressListener {
        void a(long j, long j2);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface OpenMode {
    }

    @Deprecated
    e<DriveApi.DriveContentsResult> e(com.google.android.gms.common.api.d dVar, int i, DownloadProgressListener downloadProgressListener);
}
