package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u3<T> {
    private static final Object g = new Object();
    private static volatile t3 h;
    private static final AtomicInteger i;
    public static final /* synthetic */ int j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final s3 f6467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f6468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T f6469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile int f6470d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile T f6471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f6472f;

    static {
        new AtomicReference();
        new w3(m3.f6383a);
        i = new AtomicInteger();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ u3(s3 s3Var, String str, Object obj, boolean z, o3 o3Var) {
        if (s3Var.f6437b == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.f6467a = s3Var;
        this.f6468b = str;
        this.f6469c = obj;
        this.f6472f = true;
    }

    @Deprecated
    public static void b(final Context context) {
        synchronized (g) {
            t3 t3Var = h;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            if (t3Var == null || t3Var.a() != context) {
                a3.e();
                v3.c();
                h3.d();
                h = new x2(context, g4.a(new c4(context) { // from class: com.google.android.gms.internal.measurement.l3

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    private final Context f6370f;

                    {
                        this.f6370f = context;
                    }

                    @Override // com.google.android.gms.internal.measurement.c4
                    public final Object zza() {
                        a4 a4VarC;
                        Context contextCreateDeviceProtectedStorageContext = this.f6370f;
                        int i2 = u3.j;
                        String str = Build.TYPE;
                        String str2 = Build.TAGS;
                        if ((!str.equals("eng") && !str.equals("userdebug")) || (!str2.contains("dev-keys") && !str2.contains("test-keys"))) {
                            return a4.c();
                        }
                        if (w2.a() && !contextCreateDeviceProtectedStorageContext.isDeviceProtectedStorage()) {
                            contextCreateDeviceProtectedStorageContext = contextCreateDeviceProtectedStorageContext.createDeviceProtectedStorageContext();
                        }
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            StrictMode.allowThreadDiskWrites();
                            try {
                                File file = new File(contextCreateDeviceProtectedStorageContext.getDir("phenotype_hermetic", 0), "overrides.txt");
                                a4VarC = file.exists() ? a4.d(file) : a4.c();
                            } catch (RuntimeException e2) {
                                Log.e("HermeticFileOverrides", "no data dir", e2);
                                a4VarC = a4.c();
                            }
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            if (!a4VarC.a()) {
                                return a4.c();
                            }
                            File file2 = (File) a4VarC.b();
                            try {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                                try {
                                    HashMap map = new HashMap();
                                    HashMap map2 = new HashMap();
                                    while (true) {
                                        String line = bufferedReader.readLine();
                                        if (line == null) {
                                            String strValueOf = String.valueOf(file2);
                                            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 7);
                                            sb.append("Parsed ");
                                            sb.append(strValueOf);
                                            Log.i("HermeticFileOverrides", sb.toString());
                                            i3 i3Var = new i3(map);
                                            bufferedReader.close();
                                            return a4.d(i3Var);
                                        }
                                        String[] strArrSplit = line.split(" ", 3);
                                        if (strArrSplit.length != 3) {
                                            Log.e("HermeticFileOverrides", line.length() != 0 ? "Invalid: ".concat(line) : new String("Invalid: "));
                                        } else {
                                            String str3 = new String(strArrSplit[0]);
                                            String strDecode = Uri.decode(new String(strArrSplit[1]));
                                            String strDecode2 = (String) map2.get(strArrSplit[2]);
                                            if (strDecode2 == null) {
                                                String str4 = new String(strArrSplit[2]);
                                                strDecode2 = Uri.decode(str4);
                                                if (strDecode2.length() < 1024 || strDecode2 == str4) {
                                                    map2.put(str4, strDecode2);
                                                }
                                            }
                                            if (!map.containsKey(str3)) {
                                                map.put(str3, new HashMap());
                                            }
                                            ((Map) map.get(str3)).put(strDecode, strDecode2);
                                        }
                                        throw new RuntimeException(e);
                                    }
                                } catch (Throwable th) {
                                    try {
                                        bufferedReader.close();
                                    } catch (Throwable th2) {
                                        n4.a(th, th2);
                                    }
                                    throw th;
                                }
                            } catch (IOException e3) {
                                throw new RuntimeException(e3);
                            }
                        } catch (Throwable th3) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th3;
                        }
                    }
                }));
                i.incrementAndGet();
            }
        }
    }

    static void c() {
        i.incrementAndGet();
    }

    abstract T a(Object obj);

    public final String d() {
        String str = this.f6467a.f6439d;
        return this.f6468b;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b8 A[Catch: all -> 0x0118, TryCatch #0 {, blocks: (B:8:0x0016, B:10:0x001a, B:12:0x0020, B:14:0x0037, B:16:0x0043, B:18:0x004c, B:20:0x005e, B:22:0x0069, B:21:0x0063, B:43:0x00de, B:45:0x00ee, B:47:0x0104, B:48:0x0107, B:49:0x010b, B:37:0x00b8, B:39:0x00d4, B:42:0x00dc, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:32:0x00a7, B:34:0x00b1, B:30:0x0099, B:50:0x0110, B:51:0x0115, B:52:0x0116), top: B:59:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d4 A[Catch: all -> 0x0118, TryCatch #0 {, blocks: (B:8:0x0016, B:10:0x001a, B:12:0x0020, B:14:0x0037, B:16:0x0043, B:18:0x004c, B:20:0x005e, B:22:0x0069, B:21:0x0063, B:43:0x00de, B:45:0x00ee, B:47:0x0104, B:48:0x0107, B:49:0x010b, B:37:0x00b8, B:39:0x00d4, B:42:0x00dc, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:32:0x00a7, B:34:0x00b1, B:30:0x0099, B:50:0x0110, B:51:0x0115, B:52:0x0116), top: B:59:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dc A[Catch: all -> 0x0118, TryCatch #0 {, blocks: (B:8:0x0016, B:10:0x001a, B:12:0x0020, B:14:0x0037, B:16:0x0043, B:18:0x004c, B:20:0x005e, B:22:0x0069, B:21:0x0063, B:43:0x00de, B:45:0x00ee, B:47:0x0104, B:48:0x0107, B:49:0x010b, B:37:0x00b8, B:39:0x00d4, B:42:0x00dc, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:32:0x00a7, B:34:0x00b1, B:30:0x0099, B:50:0x0110, B:51:0x0115, B:52:0x0116), top: B:59:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ee A[Catch: all -> 0x0118, TryCatch #0 {, blocks: (B:8:0x0016, B:10:0x001a, B:12:0x0020, B:14:0x0037, B:16:0x0043, B:18:0x004c, B:20:0x005e, B:22:0x0069, B:21:0x0063, B:43:0x00de, B:45:0x00ee, B:47:0x0104, B:48:0x0107, B:49:0x010b, B:37:0x00b8, B:39:0x00d4, B:42:0x00dc, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:32:0x00a7, B:34:0x00b1, B:30:0x0099, B:50:0x0110, B:51:0x0115, B:52:0x0116), top: B:59:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0104 A[Catch: all -> 0x0118, TryCatch #0 {, blocks: (B:8:0x0016, B:10:0x001a, B:12:0x0020, B:14:0x0037, B:16:0x0043, B:18:0x004c, B:20:0x005e, B:22:0x0069, B:21:0x0063, B:43:0x00de, B:45:0x00ee, B:47:0x0104, B:48:0x0107, B:49:0x010b, B:37:0x00b8, B:39:0x00d4, B:42:0x00dc, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:32:0x00a7, B:34:0x00b1, B:30:0x0099, B:50:0x0110, B:51:0x0115, B:52:0x0116), top: B:59:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0107 A[Catch: all -> 0x0118, TryCatch #0 {, blocks: (B:8:0x0016, B:10:0x001a, B:12:0x0020, B:14:0x0037, B:16:0x0043, B:18:0x004c, B:20:0x005e, B:22:0x0069, B:21:0x0063, B:43:0x00de, B:45:0x00ee, B:47:0x0104, B:48:0x0107, B:49:0x010b, B:37:0x00b8, B:39:0x00d4, B:42:0x00dc, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:32:0x00a7, B:34:0x00b1, B:30:0x0099, B:50:0x0110, B:51:0x0115, B:52:0x0116), top: B:59:0x0016 }] */
    public final T e() {
        e3 e3VarB;
        Object objA;
        T tA;
        String strC;
        a4<i3> a4VarZza;
        String strA;
        if (!this.f6472f) {
            Objects.requireNonNull(this.f6468b, "flagName must not be null");
        }
        int i2 = i.get();
        if (this.f6470d < i2) {
            synchronized (this) {
                if (this.f6470d < i2) {
                    t3 t3Var = h;
                    if (t3Var == null) {
                        throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                    }
                    s3 s3Var = this.f6467a;
                    boolean z = s3Var.f6441f;
                    boolean z2 = s3Var.g;
                    String strC2 = h3.b(t3Var.a()).a("gms:phenotype:phenotype_flag:debug_bypass_phenotype");
                    if (strC2 == null || !v2.f6477c.matcher(strC2).matches()) {
                        if (this.f6467a.f6437b == null) {
                            Context contextA = t3Var.a();
                            String str = this.f6467a.f6436a;
                            e3VarB = v3.b(contextA, null);
                        } else if (j3.a(t3Var.a(), this.f6467a.f6437b)) {
                            boolean z3 = this.f6467a.h;
                            e3VarB = a3.b(t3Var.a().getContentResolver(), this.f6467a.f6437b);
                        } else {
                            e3VarB = null;
                        }
                        if (e3VarB != null && (objA = e3VarB.a(d())) != null) {
                            tA = a(objA);
                        }
                        if (tA != null) {
                            s3 s3Var2 = this.f6467a;
                            boolean z4 = s3Var2.f6440e;
                            z3<Context, Boolean> z3Var = s3Var2.i;
                            h3 h3VarB = h3.b(t3Var.a());
                            s3 s3Var3 = this.f6467a;
                            boolean z5 = s3Var3.f6440e;
                            String str2 = s3Var3.f6438c;
                            strC = h3VarB.a(this.f6468b);
                            if (strC != null) {
                                tA = a(strC);
                            } else {
                                tA = null;
                            }
                            if (tA == null) {
                                tA = this.f6469c;
                            }
                        }
                        a4VarZza = t3Var.b().zza();
                        if (a4VarZza.a()) {
                            i3 i3VarB = a4VarZza.b();
                            s3 s3Var4 = this.f6467a;
                            Uri uri = s3Var4.f6437b;
                            String str3 = s3Var4.f6436a;
                            strA = i3VarB.a(uri, null, s3Var4.f6439d, this.f6468b);
                            if (strA == null) {
                                tA = this.f6469c;
                            } else {
                                tA = a(strA);
                            }
                        }
                        this.f6471e = tA;
                        this.f6470d = i2;
                    } else if (Log.isLoggable("PhenotypeFlag", 3)) {
                        String strValueOf = String.valueOf(d());
                        Log.d("PhenotypeFlag", strValueOf.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(strValueOf) : new String("Bypass reading Phenotype values for flag: "));
                    }
                    tA = null;
                    if (tA != null) {
                        s3 s3Var5 = this.f6467a;
                        boolean z6 = s3Var5.f6440e;
                        z3<Context, Boolean> z3Var2 = s3Var5.i;
                        h3 h3VarB2 = h3.b(t3Var.a());
                        s3 s3Var6 = this.f6467a;
                        boolean z7 = s3Var6.f6440e;
                        String str4 = s3Var6.f6438c;
                        strC = h3VarB2.a(this.f6468b);
                        if (strC != null) {
                            tA = a(strC);
                        } else {
                            tA = null;
                        }
                        if (tA == null) {
                            tA = this.f6469c;
                        }
                    }
                    a4VarZza = t3Var.b().zza();
                    if (a4VarZza.a()) {
                        i3 i3VarB2 = a4VarZza.b();
                        s3 s3Var7 = this.f6467a;
                        Uri uri2 = s3Var7.f6437b;
                        String str5 = s3Var7.f6436a;
                        strA = i3VarB2.a(uri2, null, s3Var7.f6439d, this.f6468b);
                        if (strA == null) {
                            tA = this.f6469c;
                        } else {
                            tA = a(strA);
                        }
                    }
                    this.f6471e = tA;
                    this.f6470d = i2;
                }
            }
        }
        return this.f6471e;
    }
}
