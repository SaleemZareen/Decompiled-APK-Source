package android.support.v4.media.session;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: compiled from: MediaControllerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    android.support.v4.media.session.a f816c;

    /* JADX INFO: compiled from: MediaControllerCompat.java */
    private class a extends Handler {
    }

    /* JADX INFO: compiled from: MediaControllerCompat.java */
    private static class b implements e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<c> f817a;

        b(c cVar) {
            this.f817a = new WeakReference<>(cVar);
        }

        @Override // android.support.v4.media.session.e.a
        public void a(Object obj) {
            c cVar = this.f817a.get();
            if (cVar != null) {
                cVar.c(MediaMetadataCompat.a(obj));
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void b(int i, int i2, int i3, int i4, int i5) {
            c cVar = this.f817a.get();
            if (cVar != null) {
                cVar.a(new d(i, i2, i3, i4, i5));
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void c(Object obj) {
            c cVar = this.f817a.get();
            if (cVar == null || cVar.f816c != null) {
                return;
            }
            cVar.d(PlaybackStateCompat.a(obj));
        }

        @Override // android.support.v4.media.session.e.a
        public void d(String str, Bundle bundle) {
            c cVar = this.f817a.get();
            if (cVar != null) {
                if (cVar.f816c == null || Build.VERSION.SDK_INT >= 23) {
                    cVar.h(str, bundle);
                }
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void n(CharSequence charSequence) {
            c cVar = this.f817a.get();
            if (cVar != null) {
                cVar.f(charSequence);
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void o() {
            c cVar = this.f817a.get();
            if (cVar != null) {
                cVar.g();
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void r(Bundle bundle) {
            c cVar = this.f817a.get();
            if (cVar != null) {
                cVar.b(bundle);
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void s(List<?> list) {
            c cVar = this.f817a.get();
            if (cVar != null) {
                cVar.e(MediaSessionCompat.QueueItem.b(list));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: android.support.v4.media.session.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MediaControllerCompat.java */
    static class BinderC0041c extends android.support.v4.media.session.a.AbstractBinderC0039a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final WeakReference<c> f818f;

        BinderC0041c(c cVar) {
            this.f818f = new WeakReference<>(cVar);
        }

        @Override // android.support.v4.media.session.a
        public void B0() throws RemoteException {
            c cVar = this.f818f.get();
            if (cVar != null) {
                cVar.i(13, null, null);
            }
        }

        public void K(MediaMetadataCompat mediaMetadataCompat) throws RemoteException {
            c cVar = this.f818f.get();
            if (cVar != null) {
                cVar.i(3, mediaMetadataCompat, null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void L1(boolean z) throws RemoteException {
            c cVar = this.f818f.get();
            if (cVar != null) {
                cVar.i(11, Boolean.valueOf(z), null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void Z(int i) throws RemoteException {
            c cVar = this.f818f.get();
            if (cVar != null) {
                cVar.i(9, Integer.valueOf(i), null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void f2(PlaybackStateCompat playbackStateCompat) throws RemoteException {
            c cVar = this.f818f.get();
            if (cVar != null) {
                cVar.i(2, playbackStateCompat, null);
            }
        }

        public void n(CharSequence charSequence) throws RemoteException {
            c cVar = this.f818f.get();
            if (cVar != null) {
                cVar.i(6, charSequence, null);
            }
        }

        public void o() throws RemoteException {
            c cVar = this.f818f.get();
            if (cVar != null) {
                cVar.i(8, null, null);
            }
        }

        public void r(Bundle bundle) throws RemoteException {
            c cVar = this.f818f.get();
            if (cVar != null) {
                cVar.i(7, bundle, null);
            }
        }

        public void s(List<MediaSessionCompat.QueueItem> list) throws RemoteException {
            c cVar = this.f818f.get();
            if (cVar != null) {
                cVar.i(5, list, null);
            }
        }

        public void x2(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException {
            c cVar = this.f818f.get();
            if (cVar != null) {
                cVar.i(4, parcelableVolumeInfo != null ? new d(parcelableVolumeInfo.f810f, parcelableVolumeInfo.g, parcelableVolumeInfo.h, parcelableVolumeInfo.i, parcelableVolumeInfo.j) : null, null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void y(String str, Bundle bundle) throws RemoteException {
            c cVar = this.f818f.get();
            if (cVar != null) {
                cVar.i(1, str, bundle);
            }
        }

        @Override // android.support.v4.media.session.a
        public void z(boolean z) throws RemoteException {
        }

        @Override // android.support.v4.media.session.a
        public void z0(int i) throws RemoteException {
            c cVar = this.f818f.get();
            if (cVar != null) {
                cVar.i(12, Integer.valueOf(i), null);
            }
        }
    }

    public c() {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f814a = e.a(new b(this));
        } else {
            this.f816c = new BinderC0041c(this);
        }
    }

    public void a(d dVar) {
    }

    public void b(Bundle bundle) {
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        i(8, null, null);
    }

    public void c(MediaMetadataCompat mediaMetadataCompat) {
    }

    public void d(PlaybackStateCompat playbackStateCompat) {
    }

    public void e(List<MediaSessionCompat.QueueItem> list) {
    }

    public void f(CharSequence charSequence) {
    }

    public void g() {
    }

    public void h(String str, Bundle bundle) {
    }

    void i(int i, Object obj, Bundle bundle) {
        a aVar = this.f815b;
        if (aVar != null) {
            Message messageObtainMessage = aVar.obtainMessage(i, obj);
            messageObtainMessage.setData(bundle);
            messageObtainMessage.sendToTarget();
        }
    }
}
