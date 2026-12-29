package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int[] f1581f;
    final ArrayList<String> g;
    final int[] h;
    final int[] i;
    final int j;
    final String k;
    final int l;
    final int m;
    final CharSequence n;
    final int o;
    final CharSequence p;
    final ArrayList<String> q;
    final ArrayList<String> r;
    final boolean s;

    static class a implements Parcelable.Creator<BackStackState> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackState createFromParcel(Parcel parcel) {
            return new BackStackState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public BackStackState[] newArray(int i) {
            return new BackStackState[i];
        }
    }

    public BackStackState(androidx.fragment.app.a aVar) {
        int size = aVar.f1660a.size();
        this.f1581f = new int[size * 5];
        if (!aVar.g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.g = new ArrayList<>(size);
        this.h = new int[size];
        this.i = new int[size];
        int i = 0;
        int i2 = 0;
        while (i < size) {
            s.a aVar2 = aVar.f1660a.get(i);
            int i3 = i2 + 1;
            this.f1581f[i2] = aVar2.f1666a;
            ArrayList<String> arrayList = this.g;
            Fragment fragment = aVar2.f1667b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f1581f;
            int i4 = i3 + 1;
            iArr[i3] = aVar2.f1668c;
            int i5 = i4 + 1;
            iArr[i4] = aVar2.f1669d;
            int i6 = i5 + 1;
            iArr[i5] = aVar2.f1670e;
            iArr[i6] = aVar2.f1671f;
            this.h[i] = aVar2.g.ordinal();
            this.i[i] = aVar2.h.ordinal();
            i++;
            i2 = i6 + 1;
        }
        this.j = aVar.f1665f;
        this.k = aVar.i;
        this.l = aVar.t;
        this.m = aVar.j;
        this.n = aVar.k;
        this.o = aVar.l;
        this.p = aVar.m;
        this.q = aVar.n;
        this.r = aVar.o;
        this.s = aVar.p;
    }

    public androidx.fragment.app.a a(l lVar) {
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(lVar);
        int i = 0;
        int i2 = 0;
        while (true) {
            int[] iArr = this.f1581f;
            if (i >= iArr.length) {
                aVar.f1665f = this.j;
                aVar.i = this.k;
                aVar.t = this.l;
                aVar.g = true;
                aVar.j = this.m;
                aVar.k = this.n;
                aVar.l = this.o;
                aVar.m = this.p;
                aVar.n = this.q;
                aVar.o = this.r;
                aVar.p = this.s;
                aVar.w(1);
                return aVar;
            }
            s.a aVar2 = new s.a();
            int i3 = i + 1;
            aVar2.f1666a = iArr[i];
            if (l.t0(2)) {
                Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i2 + " base fragment #" + this.f1581f[i3]);
            }
            String str = this.g.get(i2);
            if (str != null) {
                aVar2.f1667b = lVar.X(str);
            } else {
                aVar2.f1667b = null;
            }
            aVar2.g = androidx.lifecycle.g.b.values()[this.h[i2]];
            aVar2.h = androidx.lifecycle.g.b.values()[this.i[i2]];
            int[] iArr2 = this.f1581f;
            int i4 = i3 + 1;
            int i5 = iArr2[i3];
            aVar2.f1668c = i5;
            int i6 = i4 + 1;
            int i7 = iArr2[i4];
            aVar2.f1669d = i7;
            int i8 = i6 + 1;
            int i9 = iArr2[i6];
            aVar2.f1670e = i9;
            int i10 = iArr2[i8];
            aVar2.f1671f = i10;
            aVar.f1661b = i5;
            aVar.f1662c = i7;
            aVar.f1663d = i9;
            aVar.f1664e = i10;
            aVar.g(aVar2);
            i2++;
            i = i8 + 1;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f1581f);
        parcel.writeStringList(this.g);
        parcel.writeIntArray(this.h);
        parcel.writeIntArray(this.i);
        parcel.writeInt(this.j);
        parcel.writeString(this.k);
        parcel.writeInt(this.l);
        parcel.writeInt(this.m);
        TextUtils.writeToParcel(this.n, parcel, 0);
        parcel.writeInt(this.o);
        TextUtils.writeToParcel(this.p, parcel, 0);
        parcel.writeStringList(this.q);
        parcel.writeStringList(this.r);
        parcel.writeInt(this.s ? 1 : 0);
    }

    public BackStackState(Parcel parcel) {
        this.f1581f = parcel.createIntArray();
        this.g = parcel.createStringArrayList();
        this.h = parcel.createIntArray();
        this.i = parcel.createIntArray();
        this.j = parcel.readInt();
        this.k = parcel.readString();
        this.l = parcel.readInt();
        this.m = parcel.readInt();
        this.n = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.o = parcel.readInt();
        this.p = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.q = parcel.createStringArrayList();
        this.r = parcel.createStringArrayList();
        this.s = parcel.readInt() != 0;
    }
}
