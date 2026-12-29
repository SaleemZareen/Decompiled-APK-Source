package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f1429a = (IconCompat) versionedParcel.v(remoteActionCompat.f1429a, 1);
        remoteActionCompat.f1430b = versionedParcel.l(remoteActionCompat.f1430b, 2);
        remoteActionCompat.f1431c = versionedParcel.l(remoteActionCompat.f1431c, 3);
        remoteActionCompat.f1432d = (PendingIntent) versionedParcel.r(remoteActionCompat.f1432d, 4);
        remoteActionCompat.f1433e = versionedParcel.h(remoteActionCompat.f1433e, 5);
        remoteActionCompat.f1434f = versionedParcel.h(remoteActionCompat.f1434f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.x(false, false);
        versionedParcel.M(remoteActionCompat.f1429a, 1);
        versionedParcel.D(remoteActionCompat.f1430b, 2);
        versionedParcel.D(remoteActionCompat.f1431c, 3);
        versionedParcel.H(remoteActionCompat.f1432d, 4);
        versionedParcel.z(remoteActionCompat.f1433e, 5);
        versionedParcel.z(remoteActionCompat.f1434f, 6);
    }
}
