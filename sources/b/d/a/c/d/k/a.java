package b.d.a.c.d.k;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final IBinder f2480f;

    protected a(IBinder iBinder, String str) {
        this.f2480f = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f2480f;
    }
}
