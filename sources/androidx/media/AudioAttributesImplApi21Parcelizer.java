package androidx.media;

import android.media.AudioAttributes;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static b read(VersionedParcel versionedParcel) {
        b bVar = new b();
        bVar.f1774a = (AudioAttributes) versionedParcel.r(bVar.f1774a, 1);
        bVar.f1775b = versionedParcel.p(bVar.f1775b, 2);
        return bVar;
    }

    public static void write(b bVar, VersionedParcel versionedParcel) {
        versionedParcel.x(false, false);
        versionedParcel.H(bVar.f1774a, 1);
        versionedParcel.F(bVar.f1775b, 2);
    }
}
