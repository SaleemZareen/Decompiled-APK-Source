package b.d.a.a.i;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: ExecutionModule.java */
/* JADX INFO: loaded from: classes.dex */
abstract class i {
    static Executor a() {
        return new k(Executors.newSingleThreadExecutor());
    }
}
