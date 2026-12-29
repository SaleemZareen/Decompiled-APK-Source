package com.google.android.gms.internal.vision;

import java.io.PrintStream;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f6553a;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
    static final class a extends c {
        a() {
        }

        @Override // com.google.android.gms.internal.vision.c
        public final void a(Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024 A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #0 {all -> 0x002a, blocks: (B:4:0x0006, B:6:0x000e, B:7:0x0014, B:9:0x001e, B:10:0x0024), top: B:23:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014 A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:4:0x0006, B:6:0x000e, B:7:0x0014, B:9:0x001e, B:10:0x0024), top: B:23:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x001e A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:4:0x0006, B:6:0x000e, B:7:0x0014, B:9:0x001e, B:10:0x0024), top: B:23:0x0006 }] */
    static {
        Integer numA;
        c aVar;
        try {
            numA = a();
            if (numA != null) {
                try {
                    if (numA.intValue() >= 19) {
                        aVar = new w();
                    } else if (!Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic")) {
                        aVar = new g();
                    } else {
                        aVar = new a();
                    }
                } catch (Throwable th) {
                    th = th;
                    PrintStream printStream = System.err;
                    String name = a.class.getName();
                    StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 133);
                    sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
                    sb.append(name);
                    sb.append("will be used. The error is: ");
                    printStream.println(sb.toString());
                    th.printStackTrace(System.err);
                    aVar = new a();
                }
            } else if (!Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic")) {
                aVar = new g();
            } else {
                aVar = new a();
            }
        } catch (Throwable th2) {
            th = th2;
            numA = null;
        }
        f6553a = aVar;
        if (numA == null) {
            return;
        }
        numA.intValue();
    }

    private static Integer a() {
        try {
            return (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
        } catch (Exception e2) {
            System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
            e2.printStackTrace(System.err);
            return null;
        }
    }

    public static void b(Throwable th) {
        f6553a.a(th);
    }
}
