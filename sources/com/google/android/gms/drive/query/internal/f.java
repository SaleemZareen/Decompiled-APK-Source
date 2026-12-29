package com.google.android.gms.drive.query.internal;

import com.google.android.gms.drive.metadata.internal.MetadataBundle;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class f {
    static com.google.android.gms.drive.metadata.a<?> a(MetadataBundle metadataBundle) {
        Set<com.google.android.gms.drive.metadata.a<?>> setC2 = metadataBundle.c2();
        if (setC2.size() == 1) {
            return setC2.iterator().next();
        }
        throw new IllegalArgumentException("bundle should have exactly 1 populated field");
    }
}
