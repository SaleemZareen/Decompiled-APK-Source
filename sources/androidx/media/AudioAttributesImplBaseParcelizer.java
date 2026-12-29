package androidx.media;

import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static c read(VersionedParcel versionedParcel) {
        c cVar = new c();
        cVar.f1776a = versionedParcel.p(cVar.f1776a, 1);
        cVar.f1777b = versionedParcel.p(cVar.f1777b, 2);
        cVar.f1778c = versionedParcel.p(cVar.f1778c, 3);
        cVar.f1779d = versionedParcel.p(cVar.f1779d, 4);
        return cVar;
    }

    public static void write(c cVar, VersionedParcel versionedParcel) {
        versionedParcel.x(false, false);
        versionedParcel.F(cVar.f1776a, 1);
        versionedParcel.F(cVar.f1777b, 2);
        versionedParcel.F(cVar.f1778c, 3);
        versionedParcel.F(cVar.f1779d, 4);
    }
}
