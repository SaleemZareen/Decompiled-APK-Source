package com.google.android.gms.drive.metadata.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.metadata.CustomPropertyKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class AppVisibleCustomProperties extends AbstractSafeParcelable implements ReflectedParcelable, Iterable<zzc> {
    public static final Parcelable.Creator<AppVisibleCustomProperties> CREATOR = new com.google.android.gms.drive.metadata.internal.a();
    public static final AppVisibleCustomProperties g = new a().b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<zzc> f5161f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<CustomPropertyKey, zzc> f5162a = new HashMap();

        public final a a(zzc zzcVar) {
            com.google.android.gms.common.internal.p.l(zzcVar, "property");
            this.f5162a.put(zzcVar.f5169f, zzcVar);
            return this;
        }

        public final AppVisibleCustomProperties b() {
            return new AppVisibleCustomProperties(this.f5162a.values());
        }
    }

    AppVisibleCustomProperties(Collection<zzc> collection) {
        com.google.android.gms.common.internal.p.k(collection);
        this.f5161f = new ArrayList(collection);
    }

    public final Map<CustomPropertyKey, String> W1() {
        HashMap map = new HashMap(this.f5161f.size());
        for (zzc zzcVar : this.f5161f) {
            map.put(zzcVar.f5169f, zzcVar.g);
        }
        return Collections.unmodifiableMap(map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != AppVisibleCustomProperties.class) {
            return false;
        }
        return W1().equals(((AppVisibleCustomProperties) obj).W1());
    }

    public final int hashCode() {
        return com.google.android.gms.common.internal.n.c(this.f5161f);
    }

    @Override // java.lang.Iterable
    public final Iterator<zzc> iterator() {
        return this.f5161f.iterator();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.x(parcel, 2, this.f5161f, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
