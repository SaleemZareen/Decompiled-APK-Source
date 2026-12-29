package b.d.a.c.d.i;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final IBinder f2478f;

    protected a(IBinder iBinder, String str) {
        this.f2478f = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f2478f;
    }
}
