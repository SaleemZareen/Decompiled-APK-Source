package io.reactivex.rxjava3.exceptions;

/* JADX INFO: compiled from: Exceptions.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static RuntimeException a(Throwable th) {
        throw c.a.a.e.h.a.d(th);
    }

    public static void b(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }
}
