package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.android.gms.common.util.o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzxe extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzxe> CREATOR = new wk();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6254f;
    private List<String> g;

    public zzxe() {
        this(null);
    }

    public static zzxe X1(zzxe zzxeVar) {
        return new zzxe(zzxeVar.g);
    }

    public final List<String> W1() {
        return this.g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.n(parcel, 1, this.f6254f);
        a.v(parcel, 2, this.g, false);
        a.b(parcel, iA);
    }

    zzxe(int i, List<String> list) {
        this.f6254f = i;
        if (list == null || list.isEmpty()) {
            this.g = Collections.emptyList();
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            list.set(i2, o.a(list.get(i2)));
        }
        this.g = Collections.unmodifiableList(list);
    }

    public zzxe(List<String> list) {
        this.f6254f = 1;
        this.g = new ArrayList();
        if (list == null || list.isEmpty()) {
            return;
        }
        this.g.addAll(list);
    }
}
