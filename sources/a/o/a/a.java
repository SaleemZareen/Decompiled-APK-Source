package a.o.a;

import android.os.Bundle;
import androidx.lifecycle.a0;
import androidx.lifecycle.k;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: LoaderManager.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a.o.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LoaderManager.java */
    public interface InterfaceC0025a<D> {
        void m(a.o.b.b<D> bVar, D d2);

        a.o.b.b<D> n(int i, Bundle bundle);

        void x(a.o.b.b<D> bVar);
    }

    public static <T extends k & a0> a b(T t) {
        return new b(t, t.getViewModelStore());
    }

    @Deprecated
    public abstract void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract <D> a.o.b.b<D> c(int i, Bundle bundle, InterfaceC0025a<D> interfaceC0025a);

    public abstract void d();
}
