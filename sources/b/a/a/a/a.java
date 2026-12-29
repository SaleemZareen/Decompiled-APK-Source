package b.a.a.a;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: compiled from: InstallReferrerClient.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: compiled from: InstallReferrerClient.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f2117a;

        public a a() {
            Context context = this.f2117a;
            if (context != null) {
                return new b.a.a.a.b(context);
            }
            throw new IllegalArgumentException("Please provide a valid Context.");
        }

        private b(Context context) {
            this.f2117a = context;
        }
    }

    public static b b(Context context) {
        return new b(context);
    }

    public abstract d a() throws RemoteException;

    public abstract void c(c cVar);
}
