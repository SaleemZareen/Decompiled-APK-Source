package com.google.android.gms.drive;

import com.google.android.gms.common.internal.p;
import com.google.android.gms.drive.metadata.internal.AppVisibleCustomProperties;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;
import com.google.android.gms.internal.drive.v1;

/* JADX INFO: loaded from: classes.dex */
public final class MetadataChangeSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MetadataBundle f5148a;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MetadataBundle f5149a = MetadataBundle.a2();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AppVisibleCustomProperties.a f5150b;

        public MetadataChangeSet a() {
            AppVisibleCustomProperties.a aVar = this.f5150b;
            if (aVar != null) {
                this.f5149a.Z1(v1.f5679c, aVar.b());
            }
            return new MetadataChangeSet(this.f5149a);
        }

        public Builder b(boolean z) {
            this.f5149a.Z1(v1.E, Boolean.valueOf(z));
            return this;
        }

        public Builder c(String str) {
            p.l(str, "Title cannot be null.");
            this.f5149a.Z1(v1.G, str);
            return this;
        }
    }

    static {
        new MetadataChangeSet(MetadataBundle.a2());
    }

    public MetadataChangeSet(MetadataBundle metadataBundle) {
        this.f5148a = metadataBundle.b2();
    }

    public final String a() {
        return (String) this.f5148a.X1(v1.x);
    }

    public final MetadataBundle b() {
        return this.f5148a;
    }
}
