package com.google.android.gms.internal.drive;

import com.google.android.gms.drive.Metadata;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Metadata {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MetadataBundle f5571a;

    public b(MetadataBundle metadataBundle) {
        this.f5571a = metadataBundle;
    }

    @Override // com.google.android.gms.drive.Metadata
    public final <T> T c(com.google.android.gms.drive.metadata.a<T> aVar) {
        return (T) this.f5571a.X1(aVar);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f5571a);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 17);
        sb.append("Metadata [mImpl=");
        sb.append(strValueOf);
        sb.append("]");
        return sb.toString();
    }
}
