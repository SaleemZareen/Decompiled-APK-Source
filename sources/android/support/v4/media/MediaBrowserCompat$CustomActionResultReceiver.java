package android.support.v4.media;

import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
class MediaBrowserCompat$CustomActionResultReceiver extends ResultReceiver {
    private final String h;
    private final Bundle i;
    private final a j;

    @Override // android.support.v4.os.ResultReceiver
    protected void a(int i, Bundle bundle) {
        if (this.j == null) {
            return;
        }
        MediaSessionCompat.a(bundle);
        if (i == -1) {
            this.j.a(this.h, this.i, bundle);
            return;
        }
        if (i == 0) {
            this.j.c(this.h, this.i, bundle);
            return;
        }
        if (i == 1) {
            this.j.b(this.h, this.i, bundle);
            return;
        }
        Log.w("MediaBrowserCompat", "Unknown result code: " + i + " (extras=" + this.i + ", resultData=" + bundle + ")");
    }
}
