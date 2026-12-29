package android.support.v4.media.session;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.MediaMetadataCompat;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class MediaControllerCompat$MediaControllerImplApi21 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<c, a> f804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final MediaSessionCompat.Token f805d;

    private static class ExtraBinderRequestResultReceiver extends ResultReceiver {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private WeakReference<MediaControllerCompat$MediaControllerImplApi21> f806f;

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(int i, Bundle bundle) {
            MediaControllerCompat$MediaControllerImplApi21 mediaControllerCompat$MediaControllerImplApi21 = this.f806f.get();
            if (mediaControllerCompat$MediaControllerImplApi21 == null || bundle == null) {
                return;
            }
            synchronized (mediaControllerCompat$MediaControllerImplApi21.f802a) {
                mediaControllerCompat$MediaControllerImplApi21.f805d.b(b.a.d2(androidx.core.app.d.a(bundle, "android.support.v4.media.session.EXTRA_BINDER")));
                mediaControllerCompat$MediaControllerImplApi21.f805d.c(bundle.getBundle("android.support.v4.media.session.SESSION_TOKEN2_BUNDLE"));
                mediaControllerCompat$MediaControllerImplApi21.a();
            }
        }
    }

    private static class a extends c.BinderC0041c {
        a(c cVar) {
            super(cVar);
        }

        @Override // android.support.v4.media.session.c.BinderC0041c, android.support.v4.media.session.a
        public void K(MediaMetadataCompat mediaMetadataCompat) throws RemoteException {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.c.BinderC0041c, android.support.v4.media.session.a
        public void n(CharSequence charSequence) throws RemoteException {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.c.BinderC0041c, android.support.v4.media.session.a
        public void o() throws RemoteException {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.c.BinderC0041c, android.support.v4.media.session.a
        public void r(Bundle bundle) throws RemoteException {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.c.BinderC0041c, android.support.v4.media.session.a
        public void s(List<MediaSessionCompat.QueueItem> list) throws RemoteException {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.c.BinderC0041c, android.support.v4.media.session.a
        public void x2(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException {
            throw new AssertionError();
        }
    }

    void a() {
        if (this.f805d.a() == null) {
            return;
        }
        for (c cVar : this.f803b) {
            a aVar = new a(cVar);
            this.f804c.put(cVar, aVar);
            cVar.f816c = aVar;
            try {
                this.f805d.a().G(aVar);
                cVar.i(13, null, null);
            } catch (RemoteException e2) {
                Log.e("MediaControllerCompat", "Dead object in registerCallback.", e2);
            }
        }
        this.f803b.clear();
    }
}
