package com.google.android.gms.cloudmessaging;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@16.0.0 */
/* JADX INFO: loaded from: classes.dex */
interface b extends IInterface {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@16.0.0 */
    public static class a implements b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final IBinder f4707f;

        a(IBinder iBinder) {
            this.f4707f = iBinder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f4707f;
        }

        @Override // com.google.android.gms.cloudmessaging.b
        public void o0(Message message) throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken("com.google.android.gms.iid.IMessengerCompat");
            parcelObtain.writeInt(1);
            message.writeToParcel(parcelObtain, 0);
            try {
                this.f4707f.transact(1, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        }
    }

    void o0(Message message) throws RemoteException;
}
