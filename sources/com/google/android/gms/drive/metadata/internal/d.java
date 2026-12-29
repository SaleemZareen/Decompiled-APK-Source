package com.google.android.gms.drive.metadata.internal;

import android.os.Bundle;
import com.google.android.gms.common.data.DataHolder;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class d extends com.google.android.gms.drive.metadata.f<Date> {
    public d(String str, int i) {
        super(str, i);
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ void d(Bundle bundle, Object obj) {
        bundle.putLong(getName(), ((Date) obj).getTime());
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ Object f(Bundle bundle) {
        return new Date(bundle.getLong(getName()));
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ Object h(DataHolder dataHolder, int i, int i2) {
        return new Date(dataHolder.Y1(getName(), i, i2));
    }
}
