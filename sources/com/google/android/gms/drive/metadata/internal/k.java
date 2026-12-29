package com.google.android.gms.drive.metadata.internal;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public class k<T extends Parcelable> extends com.google.android.gms.drive.metadata.d<T> {
    public k(String str, Collection<String> collection, Collection<String> collection2, int i) {
        super(str, collection, collection2, i);
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ void d(Bundle bundle, Object obj) {
        Collection collection = (Collection) obj;
        bundle.putParcelableArrayList(getName(), collection instanceof ArrayList ? (ArrayList) collection : new ArrayList<>(collection));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.drive.metadata.c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Collection<T> f(Bundle bundle) {
        return bundle.getParcelableArrayList(getName());
    }
}
