package com.google.android.gms.drive.metadata;

import android.os.Bundle;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.p;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> implements a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<String> f5160b;

    protected c(String str, int i) {
        p.l(str, "fieldName");
        this.f5159a = str;
        this.f5160b = Collections.singleton(str);
        Collections.emptySet();
    }

    @Override // com.google.android.gms.drive.metadata.a
    public final T a(DataHolder dataHolder, int i, int i2) {
        if (g(dataHolder, i, i2)) {
            return h(dataHolder, i, i2);
        }
        return null;
    }

    @Override // com.google.android.gms.drive.metadata.a
    public final T b(Bundle bundle) {
        p.l(bundle, "bundle");
        if (bundle.get(this.f5159a) != null) {
            return f(bundle);
        }
        return null;
    }

    @Override // com.google.android.gms.drive.metadata.a
    public final void c(T t, Bundle bundle) {
        p.l(bundle, "bundle");
        if (t == null) {
            bundle.putString(this.f5159a, null);
        } else {
            d(bundle, t);
        }
    }

    protected abstract void d(Bundle bundle, T t);

    public final Collection<String> e() {
        return this.f5160b;
    }

    protected abstract T f(Bundle bundle);

    protected boolean g(DataHolder dataHolder, int i, int i2) {
        for (String str : this.f5160b) {
            if (dataHolder.isClosed() || !dataHolder.d2(str) || dataHolder.e2(str, i, i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.drive.metadata.a
    public final String getName() {
        return this.f5159a;
    }

    protected abstract T h(DataHolder dataHolder, int i, int i2);

    public String toString() {
        return this.f5159a;
    }

    protected c(String str, Collection<String> collection, Collection<String> collection2, int i) {
        p.l(str, "fieldName");
        this.f5159a = str;
        this.f5160b = Collections.unmodifiableSet(new HashSet(collection));
        Collections.unmodifiableSet(new HashSet(collection2));
    }
}
