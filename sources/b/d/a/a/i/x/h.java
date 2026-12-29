package b.d.a.a.i.x;

import android.content.Context;
import android.os.Build;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.s;

/* JADX INFO: compiled from: SchedulingModule.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    static s a(Context context, b.d.a.a.i.x.j.c cVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.g gVar, b.d.a.a.i.y.a aVar) {
        return Build.VERSION.SDK_INT >= 21 ? new com.google.android.datatransport.runtime.scheduling.jobscheduling.e(context, cVar, gVar) : new com.google.android.datatransport.runtime.scheduling.jobscheduling.a(context, cVar, aVar, gVar);
    }
}
