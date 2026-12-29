package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class ShareHashtag implements Parcelable {
    public static final Parcelable.Creator<ShareHashtag> CREATOR = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f4015f;

    static class a implements Parcelable.Creator<ShareHashtag> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareHashtag createFromParcel(Parcel parcel) {
            return new ShareHashtag(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ShareHashtag[] newArray(int i) {
            return new ShareHashtag[i];
        }
    }

    /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<com.facebook.share.model.ShareHashtag, com.facebook.share.model.ShareHashtag$b>] */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4016a;

        public ShareHashtag b() {
            return new ShareHashtag(this, null);
        }

        b c(Parcel parcel) {
            d((ShareHashtag) parcel.readParcelable(ShareHashtag.class.getClassLoader()));
            return this;
        }

        public b d(ShareHashtag shareHashtag) {
            if (shareHashtag == null) {
                return this;
            }
            e(shareHashtag.a());
            return this;
        }

        public b e(String str) {
            this.f4016a = str;
            return this;
        }
    }

    /* synthetic */ ShareHashtag(b bVar, a aVar) {
        this(bVar);
    }

    public String a() {
        return this.f4015f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f4015f);
    }

    private ShareHashtag(b bVar) {
        this.f4015f = bVar.f4016a;
    }

    ShareHashtag(Parcel parcel) {
        this.f4015f = parcel.readString();
    }
}
