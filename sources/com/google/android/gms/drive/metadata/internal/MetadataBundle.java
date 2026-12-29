package com.google.android.gms.drive.metadata.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.BitmapTeleporter;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.drive.v1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class MetadataBundle extends AbstractSafeParcelable implements ReflectedParcelable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f5163f;
    private static final com.google.android.gms.common.internal.h g = new com.google.android.gms.common.internal.h("MetadataBundle", BuildConfig.FLAVOR);
    public static final Parcelable.Creator<MetadataBundle> CREATOR = new i();

    MetadataBundle(Bundle bundle) {
        int i;
        com.google.android.gms.common.internal.p.k(bundle);
        Bundle bundle2 = bundle;
        this.f5163f = bundle2;
        bundle2.setClassLoader(MetadataBundle.class.getClassLoader());
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = bundle2.keySet().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            if (e.d(next) == null) {
                arrayList.add(next);
                g.g("MetadataBundle", "Ignored unknown metadata field in bundle: %s", next);
            }
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            this.f5163f.remove((String) obj);
        }
    }

    public static <T> MetadataBundle W1(com.google.android.gms.drive.metadata.a<T> aVar, T t) {
        MetadataBundle metadataBundleA2 = a2();
        metadataBundleA2.Z1(aVar, t);
        return metadataBundleA2;
    }

    public static MetadataBundle a2() {
        return new MetadataBundle(new Bundle());
    }

    public final <T> T X1(com.google.android.gms.drive.metadata.a<T> aVar) {
        return aVar.b(this.f5163f);
    }

    public final void Y1(Context context) {
        BitmapTeleporter bitmapTeleporter = (BitmapTeleporter) X1(v1.F);
        if (bitmapTeleporter != null) {
            bitmapTeleporter.W1(context.getCacheDir());
        }
    }

    public final <T> void Z1(com.google.android.gms.drive.metadata.a<T> aVar, T t) {
        if (e.d(aVar.getName()) == null) {
            String strValueOf = String.valueOf(aVar.getName());
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unregistered field: ".concat(strValueOf) : new String("Unregistered field: "));
        }
        aVar.c(t, this.f5163f);
    }

    public final MetadataBundle b2() {
        return new MetadataBundle(new Bundle(this.f5163f));
    }

    public final Set<com.google.android.gms.drive.metadata.a<?>> c2() {
        HashSet hashSet = new HashSet();
        Iterator<String> it = this.f5163f.keySet().iterator();
        while (it.hasNext()) {
            hashSet.add(e.d(it.next()));
        }
        return hashSet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != MetadataBundle.class) {
            return false;
        }
        MetadataBundle metadataBundle = (MetadataBundle) obj;
        Set<String> setKeySet = this.f5163f.keySet();
        if (!setKeySet.equals(metadataBundle.f5163f.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            if (!com.google.android.gms.common.internal.n.b(this.f5163f.get(str), metadataBundle.f5163f.get(str))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        Iterator<String> it = this.f5163f.keySet().iterator();
        int iHashCode = 1;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + this.f5163f.get(it.next()).hashCode();
        }
        return iHashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.e(parcel, 2, this.f5163f, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
