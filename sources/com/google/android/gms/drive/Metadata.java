package com.google.android.gms.drive;

import com.google.android.gms.internal.drive.v1;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<com.google.android.gms.drive.Metadata>] */
/* JADX INFO: loaded from: classes.dex */
public abstract class Metadata {
    public DriveId a() {
        return (DriveId) c(v1.f5677a);
    }

    public String b() {
        return (String) c(v1.G);
    }

    public abstract <T> T c(com.google.android.gms.drive.metadata.a<T> aVar);
}
