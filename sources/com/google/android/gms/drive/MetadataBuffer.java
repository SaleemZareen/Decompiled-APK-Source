package com.google.android.gms.drive;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.metadata.internal.e;

/* JADX INFO: loaded from: classes.dex */
public final class MetadataBuffer extends com.google.android.gms.common.data.a<Metadata> {
    private a g;

    static class a extends Metadata {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DataHolder f5145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f5146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f5147c;

        public a(DataHolder dataHolder, int i) {
            this.f5145a = dataHolder;
            this.f5146b = i;
            this.f5147c = dataHolder.c2(i);
        }

        @Override // com.google.android.gms.drive.Metadata
        public final <T> T c(com.google.android.gms.drive.metadata.a<T> aVar) {
            return aVar.a(this.f5145a, this.f5146b, this.f5147c);
        }
    }

    public MetadataBuffer(DataHolder dataHolder) {
        super(dataHolder);
        dataHolder.Z1().setClassLoader(MetadataBuffer.class.getClassLoader());
    }

    @Override // com.google.android.gms.common.data.a, com.google.android.gms.common.api.g
    public final void b() {
        DataHolder dataHolder = this.f4974f;
        if (dataHolder != null) {
            e.a(dataHolder);
        }
        super.b();
    }

    @Override // com.google.android.gms.common.data.b
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Metadata get(int i) {
        a aVar = this.g;
        if (aVar != null && aVar.f5146b == i) {
            return aVar;
        }
        a aVar2 = new a(this.f4974f, i);
        this.g = aVar2;
        return aVar2;
    }
}
