package b.d.a.c.f;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.l.c;
import com.google.android.gms.common.util.o;
import com.google.android.gms.common.util.q;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static ScheduledExecutorService l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f2487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PowerManager.WakeLock f2488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WorkSource f2489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f2490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f2491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f2492f;
    private final Context g;
    private boolean h;
    private final Map<String, Integer[]> i;
    private int j;
    private AtomicInteger k;

    public a(Context context, int i, String str) {
        this(context, i, str, null, context == null ? null : context.getPackageName());
    }

    private final String d(String str) {
        return (!this.h || TextUtils.isEmpty(str)) ? this.f2492f : str;
    }

    private final List<String> e() {
        return q.d(this.f2489c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(int i) {
        if (this.f2488b.isHeld()) {
            try {
                this.f2488b.release();
            } catch (RuntimeException e2) {
                if (!e2.getClass().equals(RuntimeException.class)) {
                    throw e2;
                }
                Log.e("WakeLock", String.valueOf(this.f2491e).concat(" was already released!"), e2);
            }
            this.f2488b.isHeld();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056 A[Catch: all -> 0x0096, TryCatch #0 {, blocks: (B:4:0x000d, B:6:0x0016, B:11:0x0029, B:13:0x002e, B:15:0x0038, B:22:0x005e, B:23:0x007d, B:16:0x0047, B:18:0x0056, B:20:0x005a, B:8:0x001a, B:10:0x0022), top: B:31:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:22:0x005e A[Catch: all -> 0x0096, TryCatch #0 {, blocks: (B:4:0x000d, B:6:0x0016, B:11:0x0029, B:13:0x002e, B:15:0x0038, B:22:0x005e, B:23:0x007d, B:16:0x0047, B:18:0x0056, B:20:0x005a, B:8:0x001a, B:10:0x0022), top: B:31:0x000d }] */
    public void a(long j) {
        this.k.incrementAndGet();
        String strD = d(null);
        synchronized (this.f2487a) {
            boolean z = false;
            if ((!this.i.isEmpty() || this.j > 0) && !this.f2488b.isHeld()) {
                this.i.clear();
                this.j = 0;
            }
            if (this.h) {
                Integer[] numArr = this.i.get(strD);
                if (numArr == null) {
                    this.i.put(strD, new Integer[]{1});
                    z = true;
                } else {
                    numArr[0] = Integer.valueOf(numArr[0].intValue() + 1);
                }
                if (z) {
                    c.a().c(this.g, com.google.android.gms.common.l.b.a(this.f2488b, strD), 7, this.f2491e, strD, null, this.f2490d, e(), j);
                    this.j++;
                } else if (!this.h) {
                    c.a().c(this.g, com.google.android.gms.common.l.b.a(this.f2488b, strD), 7, this.f2491e, strD, null, this.f2490d, e(), j);
                    this.j++;
                }
            } else if (!this.h && this.j == 0) {
                c.a().c(this.g, com.google.android.gms.common.l.b.a(this.f2488b, strD), 7, this.f2491e, strD, null, this.f2490d, e(), j);
                this.j++;
            }
        }
        this.f2488b.acquire();
        if (j > 0) {
            l.schedule(new b(this), j, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052 A[Catch: all -> 0x007e, TryCatch #0 {, blocks: (B:7:0x0021, B:9:0x0027, B:21:0x005a, B:22:0x0079, B:12:0x0033, B:14:0x003b, B:15:0x0042, B:17:0x0052, B:19:0x0056), top: B:30:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x005a A[Catch: all -> 0x007e, TryCatch #0 {, blocks: (B:7:0x0021, B:9:0x0027, B:21:0x005a, B:22:0x0079, B:12:0x0033, B:14:0x003b, B:15:0x0042, B:17:0x0052, B:19:0x0056), top: B:30:0x0021 }] */
    public void b() {
        boolean z;
        if (this.k.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f2491e).concat(" release without a matched acquire!"));
        }
        String strD = d(null);
        synchronized (this.f2487a) {
            if (this.h) {
                Integer[] numArr = this.i.get(strD);
                if (numArr == null) {
                    z = false;
                } else if (numArr[0].intValue() == 1) {
                    this.i.remove(strD);
                    z = true;
                } else {
                    numArr[0] = Integer.valueOf(numArr[0].intValue() - 1);
                    z = false;
                }
                if (z) {
                    c.a().b(this.g, com.google.android.gms.common.l.b.a(this.f2488b, strD), 8, this.f2491e, strD, null, this.f2490d, e());
                    this.j--;
                } else if (!this.h) {
                    c.a().b(this.g, com.google.android.gms.common.l.b.a(this.f2488b, strD), 8, this.f2491e, strD, null, this.f2490d, e());
                    this.j--;
                }
            } else if (!this.h && this.j == 1) {
                c.a().b(this.g, com.google.android.gms.common.l.b.a(this.f2488b, strD), 8, this.f2491e, strD, null, this.f2490d, e());
                this.j--;
            }
        }
        f(0);
    }

    public void c(boolean z) {
        this.f2488b.setReferenceCounted(z);
        this.h = z;
    }

    private a(Context context, int i, String str, String str2, String str3) {
        this(context, i, str, null, str3, null);
    }

    @SuppressLint({"UnwrappedWakeLock"})
    private a(Context context, int i, String str, String str2, String str3, String str4) {
        this.f2487a = this;
        this.h = true;
        this.i = new HashMap();
        Collections.synchronizedSet(new HashSet());
        this.k = new AtomicInteger(0);
        p.l(context, "WakeLock: context must not be null");
        p.h(str, "WakeLock: wakeLockName must not be empty");
        this.f2490d = i;
        this.f2492f = null;
        Context applicationContext = context.getApplicationContext();
        this.g = applicationContext;
        if (!"com.google.android.gms".equals(context.getPackageName())) {
            String strValueOf = String.valueOf(str);
            this.f2491e = strValueOf.length() != 0 ? "*gcore*:".concat(strValueOf) : new String("*gcore*:");
        } else {
            this.f2491e = str;
        }
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(i, str);
        this.f2488b = wakeLockNewWakeLock;
        if (q.e(context)) {
            WorkSource workSourceB = q.b(context, o.b(str3) ? context.getPackageName() : str3);
            this.f2489c = workSourceB;
            if (workSourceB != null && q.e(applicationContext)) {
                WorkSource workSource = this.f2489c;
                if (workSource != null) {
                    workSource.add(workSourceB);
                } else {
                    this.f2489c = workSourceB;
                }
                try {
                    wakeLockNewWakeLock.setWorkSource(this.f2489c);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e2) {
                    Log.wtf("WakeLock", e2.toString());
                }
            }
        }
        if (l == null) {
            l = com.google.android.gms.common.k.a.a().a();
        }
    }
}
