package com.facebook.share.model;

import android.os.Bundle;
import android.os.Parcel;
import com.facebook.share.model.ShareOpenGraphValueContainer;
import com.facebook.share.model.ShareOpenGraphValueContainer.a;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class ShareOpenGraphValueContainer<P extends ShareOpenGraphValueContainer, E extends a> implements Object {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f4018f;

    /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<P, E>] */
    public static abstract class a<P extends ShareOpenGraphValueContainer, E extends a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Bundle f4019a = new Bundle();

        public E b(String str, String str2) {
            this.f4019a.putString(str, str2);
            return this;
        }

        public E c(P p) {
            if (p != null) {
                this.f4019a.putAll(p.b());
            }
            return this;
        }
    }

    protected ShareOpenGraphValueContainer(a<P, E> aVar) {
        this.f4018f = (Bundle) ((a) aVar).f4019a.clone();
    }

    public Object a(String str) {
        return this.f4018f.get(str);
    }

    public Bundle b() {
        return (Bundle) this.f4018f.clone();
    }

    public String c(String str) {
        return this.f4018f.getString(str);
    }

    public Set<String> d() {
        return this.f4018f.keySet();
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.f4018f);
    }

    ShareOpenGraphValueContainer(Parcel parcel) {
        this.f4018f = parcel.readBundle(a.class.getClassLoader());
    }
}
