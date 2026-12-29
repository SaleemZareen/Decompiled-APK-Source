package com.google.android.gms.drive.metadata.internal;

import android.os.Bundle;
import com.google.android.gms.common.data.DataHolder;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public class b extends com.google.android.gms.drive.metadata.c<Boolean> {
    public b(String str, int i) {
        super(str, i);
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ void d(Bundle bundle, Boolean bool) {
        bundle.putBoolean(getName(), bool.booleanValue());
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ Boolean f(Bundle bundle) {
        return Boolean.valueOf(bundle.getBoolean(getName()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.drive.metadata.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Boolean h(DataHolder dataHolder, int i, int i2) {
        return Boolean.valueOf(dataHolder.W1(getName(), i, i2));
    }

    public b(String str, Collection<String> collection, Collection<String> collection2, int i) {
        super(str, collection, collection2, 7000000);
    }
}
