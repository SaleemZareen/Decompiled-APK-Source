package com.google.android.gms.dynamite;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class DynamiteModule {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Boolean f5220f = null;
    private static String g = null;
    private static boolean h = false;
    private static int i = -1;
    private static Boolean j;
    private static n n;
    private static o o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5221a;
    private static final ThreadLocal k = new ThreadLocal();
    private static final ThreadLocal l = new d();
    private static final a.InterfaceC0180a m = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f5216b = new f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f5217c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f5218d = new h();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f5219e = new i();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
    @DynamiteApi
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
    public static class LoadingException extends Exception {
        /* synthetic */ LoadingException(String str, m mVar) {
            super(str);
        }

        /* synthetic */ LoadingException(String str, Throwable th, m mVar) {
            super(str, th);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
    public interface a {

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
        public interface InterfaceC0180a {
            int a(Context context, String str);

            int b(Context context, String str, boolean z) throws LoadingException;
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
        public static class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f5222a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f5223b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f5224c = 0;
        }

        b a(Context context, String str, InterfaceC0180a interfaceC0180a) throws LoadingException;
    }

    private DynamiteModule(Context context) {
        p.k(context);
        this.f5221a = context;
    }

    public static int a(Context context, String str) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (com.google.android.gms.common.internal.n.b(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e2) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage())));
            return 0;
        }
    }

    public static int c(Context context, String str) {
        return f(context, str, false);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0200 A[Catch: all -> 0x022f, LoadingException -> 0x0231, RemoteException -> 0x0233, TRY_ENTER, TryCatch #12 {RemoteException -> 0x0233, LoadingException -> 0x0231, all -> 0x022f, blocks: (B:55:0x0104, B:57:0x010a, B:59:0x0131, B:61:0x0139, B:62:0x0140, B:63:0x0148, B:58:0x011e, B:66:0x014b, B:67:0x014c, B:68:0x0156, B:69:0x0157, B:70:0x0161, B:74:0x0166, B:77:0x0169, B:79:0x018f, B:81:0x0196, B:83:0x019e, B:89:0x01d7, B:91:0x01dd, B:101:0x0200, B:102:0x0208, B:84:0x01ad, B:85:0x01b5, B:87:0x01b8, B:88:0x01c8, B:103:0x0209, B:104:0x0211, B:105:0x0212, B:106:0x021c, B:115:0x022e), top: B:175:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0209 A[Catch: all -> 0x022f, LoadingException -> 0x0231, RemoteException -> 0x0233, TryCatch #12 {RemoteException -> 0x0233, LoadingException -> 0x0231, all -> 0x022f, blocks: (B:55:0x0104, B:57:0x010a, B:59:0x0131, B:61:0x0139, B:62:0x0140, B:63:0x0148, B:58:0x011e, B:66:0x014b, B:67:0x014c, B:68:0x0156, B:69:0x0157, B:70:0x0161, B:74:0x0166, B:77:0x0169, B:79:0x018f, B:81:0x0196, B:83:0x019e, B:89:0x01d7, B:91:0x01dd, B:101:0x0200, B:102:0x0208, B:84:0x01ad, B:85:0x01b5, B:87:0x01b8, B:88:0x01c8, B:103:0x0209, B:104:0x0211, B:105:0x0212, B:106:0x021c, B:115:0x022e), top: B:175:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0212 A[Catch: all -> 0x022f, LoadingException -> 0x0231, RemoteException -> 0x0233, TryCatch #12 {RemoteException -> 0x0233, LoadingException -> 0x0231, all -> 0x022f, blocks: (B:55:0x0104, B:57:0x010a, B:59:0x0131, B:61:0x0139, B:62:0x0140, B:63:0x0148, B:58:0x011e, B:66:0x014b, B:67:0x014c, B:68:0x0156, B:69:0x0157, B:70:0x0161, B:74:0x0166, B:77:0x0169, B:79:0x018f, B:81:0x0196, B:83:0x019e, B:89:0x01d7, B:91:0x01dd, B:101:0x0200, B:102:0x0208, B:84:0x01ad, B:85:0x01b5, B:87:0x01b8, B:88:0x01c8, B:103:0x0209, B:104:0x0211, B:105:0x0212, B:106:0x021c, B:115:0x022e), top: B:175:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x021d  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b9 A[Catch: all -> 0x0302, TryCatch #1 {all -> 0x0302, blocks: (B:5:0x002b, B:9:0x0075, B:14:0x007d, B:17:0x0083, B:28:0x00a5, B:124:0x0238, B:125:0x0243, B:137:0x0259, B:139:0x0277, B:141:0x0288, B:151:0x02b0, B:152:0x02b8, B:128:0x0247, B:131:0x024b, B:132:0x0253, B:153:0x02b9, B:154:0x02d0, B:155:0x02d1, B:156:0x0301), top: B:172:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:170:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0083 A[Catch: all -> 0x0302, TRY_LEAVE, TryCatch #1 {all -> 0x0302, blocks: (B:5:0x002b, B:9:0x0075, B:14:0x007d, B:17:0x0083, B:28:0x00a5, B:124:0x0238, B:125:0x0243, B:137:0x0259, B:139:0x0277, B:141:0x0288, B:151:0x02b0, B:152:0x02b8, B:128:0x0247, B:131:0x024b, B:132:0x0253, B:153:0x02b9, B:154:0x02d0, B:155:0x02d1, B:156:0x0301), top: B:172:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:180:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x008d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0091  */
    /* JADX WARN: Code duplicated, block: B:24:0x009c  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae A[Catch: all -> 0x022a, TryCatch #7 {all -> 0x022a, blocks: (B:30:0x00a8, B:32:0x00ae, B:33:0x00b0), top: B:180:0x00a8 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3 A[Catch: all -> 0x0235, LoadingException -> 0x0244, RemoteException -> 0x0248, TRY_ENTER, TryCatch #11 {RemoteException -> 0x0248, LoadingException -> 0x0244, all -> 0x0235, blocks: (B:29:0x00a7, B:35:0x00b3, B:37:0x00ba, B:38:0x00d8, B:42:0x00de, B:44:0x00e6, B:46:0x00ea, B:47:0x00f5), top: B:175:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba A[Catch: all -> 0x0235, LoadingException -> 0x0244, RemoteException -> 0x0248, TryCatch #11 {RemoteException -> 0x0248, LoadingException -> 0x0244, all -> 0x0235, blocks: (B:29:0x00a7, B:35:0x00b3, B:37:0x00ba, B:38:0x00d8, B:42:0x00de, B:44:0x00e6, B:46:0x00ea, B:47:0x00f5), top: B:175:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00de A[Catch: all -> 0x0235, LoadingException -> 0x0244, RemoteException -> 0x0248, TRY_ENTER, TryCatch #11 {RemoteException -> 0x0248, LoadingException -> 0x0244, all -> 0x0235, blocks: (B:29:0x00a7, B:35:0x00b3, B:37:0x00ba, B:38:0x00d8, B:42:0x00de, B:44:0x00e6, B:46:0x00ea, B:47:0x00f5), top: B:175:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0157 A[Catch: all -> 0x022f, LoadingException -> 0x0231, RemoteException -> 0x0233, TryCatch #12 {RemoteException -> 0x0233, LoadingException -> 0x0231, all -> 0x022f, blocks: (B:55:0x0104, B:57:0x010a, B:59:0x0131, B:61:0x0139, B:62:0x0140, B:63:0x0148, B:58:0x011e, B:66:0x014b, B:67:0x014c, B:68:0x0156, B:69:0x0157, B:70:0x0161, B:74:0x0166, B:77:0x0169, B:79:0x018f, B:81:0x0196, B:83:0x019e, B:89:0x01d7, B:91:0x01dd, B:101:0x0200, B:102:0x0208, B:84:0x01ad, B:85:0x01b5, B:87:0x01b8, B:88:0x01c8, B:103:0x0209, B:104:0x0211, B:105:0x0212, B:106:0x021c, B:115:0x022e), top: B:175:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0169 A[Catch: all -> 0x022f, LoadingException -> 0x0231, RemoteException -> 0x0233, TryCatch #12 {RemoteException -> 0x0233, LoadingException -> 0x0231, all -> 0x022f, blocks: (B:55:0x0104, B:57:0x010a, B:59:0x0131, B:61:0x0139, B:62:0x0140, B:63:0x0148, B:58:0x011e, B:66:0x014b, B:67:0x014c, B:68:0x0156, B:69:0x0157, B:70:0x0161, B:74:0x0166, B:77:0x0169, B:79:0x018f, B:81:0x0196, B:83:0x019e, B:89:0x01d7, B:91:0x01dd, B:101:0x0200, B:102:0x0208, B:84:0x01ad, B:85:0x01b5, B:87:0x01b8, B:88:0x01c8, B:103:0x0209, B:104:0x0211, B:105:0x0212, B:106:0x021c, B:115:0x022e), top: B:175:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x018f A[Catch: all -> 0x022f, LoadingException -> 0x0231, RemoteException -> 0x0233, TryCatch #12 {RemoteException -> 0x0233, LoadingException -> 0x0231, all -> 0x022f, blocks: (B:55:0x0104, B:57:0x010a, B:59:0x0131, B:61:0x0139, B:62:0x0140, B:63:0x0148, B:58:0x011e, B:66:0x014b, B:67:0x014c, B:68:0x0156, B:69:0x0157, B:70:0x0161, B:74:0x0166, B:77:0x0169, B:79:0x018f, B:81:0x0196, B:83:0x019e, B:89:0x01d7, B:91:0x01dd, B:101:0x0200, B:102:0x0208, B:84:0x01ad, B:85:0x01b5, B:87:0x01b8, B:88:0x01c8, B:103:0x0209, B:104:0x0211, B:105:0x0212, B:106:0x021c, B:115:0x022e), top: B:175:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0196 A[Catch: all -> 0x022f, LoadingException -> 0x0231, RemoteException -> 0x0233, TryCatch #12 {RemoteException -> 0x0233, LoadingException -> 0x0231, all -> 0x022f, blocks: (B:55:0x0104, B:57:0x010a, B:59:0x0131, B:61:0x0139, B:62:0x0140, B:63:0x0148, B:58:0x011e, B:66:0x014b, B:67:0x014c, B:68:0x0156, B:69:0x0157, B:70:0x0161, B:74:0x0166, B:77:0x0169, B:79:0x018f, B:81:0x0196, B:83:0x019e, B:89:0x01d7, B:91:0x01dd, B:101:0x0200, B:102:0x0208, B:84:0x01ad, B:85:0x01b5, B:87:0x01b8, B:88:0x01c8, B:103:0x0209, B:104:0x0211, B:105:0x0212, B:106:0x021c, B:115:0x022e), top: B:175:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x019e A[Catch: all -> 0x022f, LoadingException -> 0x0231, RemoteException -> 0x0233, TryCatch #12 {RemoteException -> 0x0233, LoadingException -> 0x0231, all -> 0x022f, blocks: (B:55:0x0104, B:57:0x010a, B:59:0x0131, B:61:0x0139, B:62:0x0140, B:63:0x0148, B:58:0x011e, B:66:0x014b, B:67:0x014c, B:68:0x0156, B:69:0x0157, B:70:0x0161, B:74:0x0166, B:77:0x0169, B:79:0x018f, B:81:0x0196, B:83:0x019e, B:89:0x01d7, B:91:0x01dd, B:101:0x0200, B:102:0x0208, B:84:0x01ad, B:85:0x01b5, B:87:0x01b8, B:88:0x01c8, B:103:0x0209, B:104:0x0211, B:105:0x0212, B:106:0x021c, B:115:0x022e), top: B:175:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01ad A[Catch: all -> 0x022f, LoadingException -> 0x0231, RemoteException -> 0x0233, TryCatch #12 {RemoteException -> 0x0233, LoadingException -> 0x0231, all -> 0x022f, blocks: (B:55:0x0104, B:57:0x010a, B:59:0x0131, B:61:0x0139, B:62:0x0140, B:63:0x0148, B:58:0x011e, B:66:0x014b, B:67:0x014c, B:68:0x0156, B:69:0x0157, B:70:0x0161, B:74:0x0166, B:77:0x0169, B:79:0x018f, B:81:0x0196, B:83:0x019e, B:89:0x01d7, B:91:0x01dd, B:101:0x0200, B:102:0x0208, B:84:0x01ad, B:85:0x01b5, B:87:0x01b8, B:88:0x01c8, B:103:0x0209, B:104:0x0211, B:105:0x0212, B:106:0x021c, B:115:0x022e), top: B:175:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x01b8 A[Catch: all -> 0x022f, LoadingException -> 0x0231, RemoteException -> 0x0233, TryCatch #12 {RemoteException -> 0x0233, LoadingException -> 0x0231, all -> 0x022f, blocks: (B:55:0x0104, B:57:0x010a, B:59:0x0131, B:61:0x0139, B:62:0x0140, B:63:0x0148, B:58:0x011e, B:66:0x014b, B:67:0x014c, B:68:0x0156, B:69:0x0157, B:70:0x0161, B:74:0x0166, B:77:0x0169, B:79:0x018f, B:81:0x0196, B:83:0x019e, B:89:0x01d7, B:91:0x01dd, B:101:0x0200, B:102:0x0208, B:84:0x01ad, B:85:0x01b5, B:87:0x01b8, B:88:0x01c8, B:103:0x0209, B:104:0x0211, B:105:0x0212, B:106:0x021c, B:115:0x022e), top: B:175:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01c8 A[Catch: all -> 0x022f, LoadingException -> 0x0231, RemoteException -> 0x0233, TryCatch #12 {RemoteException -> 0x0233, LoadingException -> 0x0231, all -> 0x022f, blocks: (B:55:0x0104, B:57:0x010a, B:59:0x0131, B:61:0x0139, B:62:0x0140, B:63:0x0148, B:58:0x011e, B:66:0x014b, B:67:0x014c, B:68:0x0156, B:69:0x0157, B:70:0x0161, B:74:0x0166, B:77:0x0169, B:79:0x018f, B:81:0x0196, B:83:0x019e, B:89:0x01d7, B:91:0x01dd, B:101:0x0200, B:102:0x0208, B:84:0x01ad, B:85:0x01b5, B:87:0x01b8, B:88:0x01c8, B:103:0x0209, B:104:0x0211, B:105:0x0212, B:106:0x021c, B:115:0x022e), top: B:175:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01dd A[Catch: all -> 0x022f, LoadingException -> 0x0231, RemoteException -> 0x0233, TRY_LEAVE, TryCatch #12 {RemoteException -> 0x0233, LoadingException -> 0x0231, all -> 0x022f, blocks: (B:55:0x0104, B:57:0x010a, B:59:0x0131, B:61:0x0139, B:62:0x0140, B:63:0x0148, B:58:0x011e, B:66:0x014b, B:67:0x014c, B:68:0x0156, B:69:0x0157, B:70:0x0161, B:74:0x0166, B:77:0x0169, B:79:0x018f, B:81:0x0196, B:83:0x019e, B:89:0x01d7, B:91:0x01dd, B:101:0x0200, B:102:0x0208, B:84:0x01ad, B:85:0x01b5, B:87:0x01b8, B:88:0x01c8, B:103:0x0209, B:104:0x0211, B:105:0x0212, B:106:0x021c, B:115:0x022e), top: B:175:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f9  */
    /* JADX WARN: Instruction removed from duplicated block: B:153:0x02b9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x00ba, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:77:0x0169, please report this as an issue */
    @ResultIgnorabilityUnspecified
    public static DynamiteModule e(Context context, a aVar, String str) throws LoadingException {
        int i2;
        int i3;
        Boolean bool;
        n nVarL;
        int iZze;
        com.google.android.gms.dynamic.b bVarD2;
        Object objZ2;
        DynamiteModule dynamiteModule;
        k kVar;
        Cursor cursor;
        o oVar;
        k kVar2;
        Boolean boolValueOf;
        com.google.android.gms.dynamic.b bVarB2;
        Cursor cursor2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new LoadingException("null application Context", null);
        }
        ThreadLocal threadLocal = k;
        k kVar3 = (k) threadLocal.get();
        k kVar4 = new k(null);
        threadLocal.set(kVar4);
        ThreadLocal threadLocal2 = l;
        long jLongValue = ((Long) threadLocal2.get()).longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.elapsedRealtime()));
            a.b bVarA = aVar.a(context, str, m);
            Log.i("DynamiteModule", "Considering local module " + str + ":" + bVarA.f5222a + " and remote module " + str + ":" + bVarA.f5223b);
            int i4 = bVarA.f5224c;
            if (i4 != 0) {
                if (i4 != -1) {
                    if (i4 == 1 || bVarA.f5223b != 0) {
                        if (i4 == -1) {
                            DynamiteModule dynamiteModuleH = h(applicationContext, str);
                            if (jLongValue == 0) {
                                threadLocal2.remove();
                            } else {
                                threadLocal2.set(Long.valueOf(jLongValue));
                            }
                            cursor2 = kVar4.f5227a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(kVar3);
                            return dynamiteModuleH;
                        }
                        if (i4 == 1) {
                            throw new LoadingException("VersionPolicy returned invalid code:" + i4, null);
                        }
                        try {
                            try {
                                i3 = bVarA.f5223b;
                                try {
                                    try {
                                        try {
                                            synchronized (DynamiteModule.class) {
                                                try {
                                                    if (k(context)) {
                                                        throw new LoadingException("Remote loading disabled", null);
                                                    }
                                                    bool = f5220f;
                                                    if (bool != null) {
                                                        throw new LoadingException("Failed to determine which loading route to use.", null);
                                                    }
                                                    if (bool.booleanValue()) {
                                                        Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i3);
                                                        synchronized (DynamiteModule.class) {
                                                            try {
                                                                oVar = o;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                while (true) {
                                                                    try {
                                                                        throw th;
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        if (oVar != null) {
                                                            throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                                        }
                                                        kVar2 = (k) threadLocal.get();
                                                        if (kVar2 != null || kVar2.f5227a == null) {
                                                            throw new LoadingException("No result cursor", null);
                                                        }
                                                        Context applicationContext2 = context.getApplicationContext();
                                                        Cursor cursor3 = kVar2.f5227a;
                                                        com.google.android.gms.dynamic.d.A2(null);
                                                        synchronized (DynamiteModule.class) {
                                                            boolValueOf = Boolean.valueOf(i >= 2);
                                                        }
                                                        if (boolValueOf.booleanValue()) {
                                                            Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                            bVarB2 = oVar.C2(com.google.android.gms.dynamic.d.A2(applicationContext2), str, i3, com.google.android.gms.dynamic.d.A2(cursor3));
                                                        } else {
                                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                            bVarB2 = oVar.B2(com.google.android.gms.dynamic.d.A2(applicationContext2), str, i3, com.google.android.gms.dynamic.d.A2(cursor3));
                                                        }
                                                        Context context2 = (Context) com.google.android.gms.dynamic.d.z2(bVarB2);
                                                        if (context2 == null) {
                                                            throw new LoadingException("Failed to get module context", null);
                                                        }
                                                        dynamiteModule = new DynamiteModule(context2);
                                                    } else {
                                                        Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i3);
                                                        nVarL = l(context);
                                                        if (nVarL != null) {
                                                            throw new LoadingException("Failed to create IDynamiteLoader.", null);
                                                        }
                                                        iZze = nVarL.zze();
                                                        if (iZze >= 3) {
                                                            kVar = (k) threadLocal.get();
                                                            if (kVar != null) {
                                                                throw new LoadingException("No cached result cursor holder", null);
                                                            }
                                                            bVarD2 = nVarL.E2(com.google.android.gms.dynamic.d.A2(context), str, i3, com.google.android.gms.dynamic.d.A2(kVar.f5227a));
                                                        } else if (iZze == 2) {
                                                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                            bVarD2 = nVarL.F2(com.google.android.gms.dynamic.d.A2(context), str, i3);
                                                        } else {
                                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                            bVarD2 = nVarL.D2(com.google.android.gms.dynamic.d.A2(context), str, i3);
                                                        }
                                                        objZ2 = com.google.android.gms.dynamic.d.z2(bVarD2);
                                                        if (objZ2 != null) {
                                                            throw new LoadingException("Failed to load remote module.", null);
                                                        }
                                                        dynamiteModule = new DynamiteModule((Context) objZ2);
                                                    }
                                                    if (jLongValue == 0) {
                                                        threadLocal2.remove();
                                                    } else {
                                                        threadLocal2.set(Long.valueOf(jLongValue));
                                                    }
                                                    cursor = kVar4.f5227a;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    threadLocal.set(kVar3);
                                                    return dynamiteModule;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    } catch (RemoteException e2) {
                                        e = e2;
                                        throw new LoadingException("Failed to load remote module.", e, null);
                                    } catch (LoadingException e3) {
                                        throw e3;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        com.google.android.gms.common.util.h.a(context, th);
                                        throw new LoadingException("Failed to load remote module.", th, null);
                                    }
                                } catch (RemoteException e4) {
                                    e = e4;
                                    throw new LoadingException("Failed to load remote module.", e, null);
                                } catch (LoadingException e5) {
                                    throw e5;
                                } catch (Throwable th6) {
                                    th = th6;
                                    com.google.android.gms.common.util.h.a(context, th);
                                    throw new LoadingException("Failed to load remote module.", th, null);
                                }
                            } catch (LoadingException e6) {
                                e = e6;
                                Log.w("DynamiteModule", "Failed to load remote module: " + e.getMessage());
                                i2 = bVarA.f5222a;
                                if (i2 != 0 || aVar.a(context, str, new l(i2, 0)).f5224c != -1) {
                                    throw new LoadingException("Remote load failed. No local fallback found.", e, null);
                                }
                                DynamiteModule dynamiteModuleH2 = h(applicationContext, str);
                                if (jLongValue == 0) {
                                    l.remove();
                                } else {
                                    l.set(Long.valueOf(jLongValue));
                                }
                                Cursor cursor4 = kVar4.f5227a;
                                if (cursor4 != null) {
                                    cursor4.close();
                                }
                                k.set(kVar3);
                                return dynamiteModuleH2;
                            }
                        } catch (LoadingException e7) {
                            e = e7;
                            Log.w("DynamiteModule", "Failed to load remote module: " + e.getMessage());
                            i2 = bVarA.f5222a;
                            if (i2 != 0) {
                            }
                            throw new LoadingException("Remote load failed. No local fallback found.", e, null);
                        }
                    }
                } else if (bVarA.f5222a != 0) {
                    i4 = -1;
                    if (i4 == 1) {
                    }
                    if (i4 == -1) {
                        DynamiteModule dynamiteModuleH3 = h(applicationContext, str);
                        if (jLongValue == 0) {
                            threadLocal2.remove();
                        } else {
                            threadLocal2.set(Long.valueOf(jLongValue));
                        }
                        cursor2 = kVar4.f5227a;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(kVar3);
                        return dynamiteModuleH3;
                    }
                    if (i4 == 1) {
                        throw new LoadingException("VersionPolicy returned invalid code:" + i4, null);
                    }
                    i3 = bVarA.f5223b;
                    synchronized (DynamiteModule.class) {
                        if (k(context)) {
                            throw new LoadingException("Remote loading disabled", null);
                        }
                        bool = f5220f;
                        if (bool != null) {
                            throw new LoadingException("Failed to determine which loading route to use.", null);
                        }
                        if (bool.booleanValue()) {
                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i3);
                            synchronized (DynamiteModule.class) {
                                oVar = o;
                                if (oVar != null) {
                                    throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                }
                                kVar2 = (k) threadLocal.get();
                                if (kVar2 != null) {
                                }
                                throw new LoadingException("No result cursor", null);
                            }
                        }
                        Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i3);
                        nVarL = l(context);
                        if (nVarL != null) {
                            throw new LoadingException("Failed to create IDynamiteLoader.", null);
                        }
                        iZze = nVarL.zze();
                        if (iZze >= 3) {
                            kVar = (k) threadLocal.get();
                            if (kVar != null) {
                                throw new LoadingException("No cached result cursor holder", null);
                            }
                            bVarD2 = nVarL.E2(com.google.android.gms.dynamic.d.A2(context), str, i3, com.google.android.gms.dynamic.d.A2(kVar.f5227a));
                        } else if (iZze == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                            bVarD2 = nVarL.F2(com.google.android.gms.dynamic.d.A2(context), str, i3);
                        } else {
                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                            bVarD2 = nVarL.D2(com.google.android.gms.dynamic.d.A2(context), str, i3);
                        }
                        objZ2 = com.google.android.gms.dynamic.d.z2(bVarD2);
                        if (objZ2 != null) {
                            throw new LoadingException("Failed to load remote module.", null);
                        }
                        dynamiteModule = new DynamiteModule((Context) objZ2);
                        if (jLongValue == 0) {
                            threadLocal2.remove();
                        } else {
                            threadLocal2.set(Long.valueOf(jLongValue));
                        }
                        cursor = kVar4.f5227a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        threadLocal.set(kVar3);
                        return dynamiteModule;
                    }
                }
            }
            throw new LoadingException("No acceptable module " + str + " found. Local version is " + bVarA.f5222a + " and remote version is " + bVarA.f5223b + ".", null);
        } catch (Throwable th7) {
            if (jLongValue == 0) {
                l.remove();
            } else {
                l.set(Long.valueOf(jLongValue));
            }
            Cursor cursor5 = kVar4.f5227a;
            if (cursor5 != null) {
                cursor5.close();
            }
            k.set(kVar3);
            throw th7;
        }
    }

    /* JADX INFO: Removed unreachable split cross block B:136:0x01b6 */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7 A[Catch: all -> 0x00b2, TryCatch #5 {, blocks: (B:9:0x0026, B:11:0x0032, B:48:0x00b0, B:14:0x0038, B:16:0x003f, B:18:0x0045, B:21:0x0048, B:23:0x004c, B:27:0x0056, B:29:0x005e, B:32:0x0065, B:39:0x008f, B:40:0x0097, B:35:0x006c, B:37:0x0072, B:38:0x0081, B:43:0x009a, B:46:0x009d, B:47:0x00a7, B:15:0x003b), top: B:130:0x0026, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0166 A[Catch: all -> 0x01c2, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x01c2, blocks: (B:3:0x0002, B:61:0x00d9, B:63:0x00df, B:68:0x0100, B:90:0x0158, B:94:0x0166, B:115:0x01bb, B:116:0x01be, B:110:0x01b3, B:66:0x00e5, B:119:0x01c1, B:4:0x0003, B:7:0x0009, B:8:0x0025, B:59:0x00d6, B:19:0x0046, B:41:0x0098, B:44:0x009b, B:52:0x00b4, B:60:0x00d8, B:58:0x00ba), top: B:129:0x0002, inners: #9, #12 }] */
    public static int f(Context context, String str, boolean z) {
        Throwable th;
        RemoteException e2;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = f5220f;
                Cursor cursor2 = null;
                int iB2 = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                            if (classLoader == ClassLoader.getSystemClassLoader()) {
                                bool = Boolean.FALSE;
                            } else if (classLoader != null) {
                                try {
                                    i(classLoader);
                                } catch (LoadingException unused) {
                                }
                                bool = Boolean.TRUE;
                            } else {
                                if (!k(context)) {
                                    return 0;
                                }
                                if (h) {
                                    declaredField.set(null, ClassLoader.getSystemClassLoader());
                                    bool = Boolean.FALSE;
                                } else {
                                    Boolean bool2 = Boolean.TRUE;
                                    if (bool2.equals(null)) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        try {
                                            int iG = g(context, str, z, true);
                                            String str2 = g;
                                            if (str2 != null && !str2.isEmpty()) {
                                                ClassLoader classLoaderA = b.a();
                                                if (classLoaderA == null) {
                                                    if (Build.VERSION.SDK_INT >= 29) {
                                                        String str3 = g;
                                                        p.k(str3);
                                                        classLoaderA = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                    } else {
                                                        String str4 = g;
                                                        p.k(str4);
                                                        classLoaderA = new c(str4, ClassLoader.getSystemClassLoader());
                                                    }
                                                }
                                                i(classLoaderA);
                                                declaredField.set(null, classLoaderA);
                                                f5220f = bool2;
                                                return iG;
                                            }
                                            return iG;
                                        } catch (LoadingException unused2) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        }
                                    }
                                }
                            }
                            f5220f = bool;
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e3) {
                        Log.w("DynamiteModule", "Failed to load module via V2: " + e3.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return g(context, str, z, false);
                    } catch (LoadingException e4) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e4.getMessage());
                        return 0;
                    }
                }
                n nVarL = l(context);
                try {
                    if (nVarL != null) {
                        try {
                            int iZze = nVarL.zze();
                            if (iZze >= 3) {
                                k kVar = (k) k.get();
                                if (kVar == null || (cursor = kVar.f5227a) == null) {
                                    Cursor cursor3 = (Cursor) com.google.android.gms.dynamic.d.z2(nVarL.G2(com.google.android.gms.dynamic.d.A2(context), str, z, ((Long) l.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i2 = cursor3.getInt(0);
                                                cursor2 = (i2 <= 0 || !j(cursor3)) ? cursor3 : null;
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                iB2 = i2;
                                            } else {
                                                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                                if (cursor3 != null) {
                                                    cursor3.close();
                                                }
                                            }
                                        } catch (RemoteException e5) {
                                            e2 = e5;
                                            cursor2 = cursor3;
                                            Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e2.getMessage());
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor2 = cursor3;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            throw th;
                                        }
                                    } else {
                                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                    }
                                } else {
                                    iB2 = cursor.getInt(0);
                                }
                            } else if (iZze == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                iB2 = nVarL.C2(com.google.android.gms.dynamic.d.A2(context), str, z);
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                iB2 = nVarL.B2(com.google.android.gms.dynamic.d.A2(context), str, z);
                            }
                        } catch (RemoteException e6) {
                            e2 = e6;
                        }
                    }
                    return iB2;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            com.google.android.gms.common.util.h.a(context, th4);
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00dc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    private static int g(Context context, String str, boolean z, boolean z2) throws Throwable {
        Throwable th;
        Exception e2;
        ?? r0 = 0;
        ?? r1 = 0;
        ?? r2 = 0;
        ?? r3 = 0;
        try {
            try {
                boolean z3 = true;
                Cursor cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) l.get()).longValue())).build(), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            boolean z4 = false;
                            int i2 = cursorQuery.getInt(0);
                            if (i2 > 0) {
                                synchronized (DynamiteModule.class) {
                                    g = cursorQuery.getString(2);
                                    int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                                    if (columnIndex >= 0) {
                                        i = cursorQuery.getInt(columnIndex);
                                    }
                                    int columnIndex2 = cursorQuery.getColumnIndex("disableStandaloneDynamiteLoader2");
                                    if (columnIndex2 >= 0) {
                                        if (cursorQuery.getInt(columnIndex2) == 0) {
                                            z3 = false;
                                        }
                                        h = z3;
                                        z4 = z3;
                                    }
                                }
                                if (j(cursorQuery)) {
                                    cursorQuery = null;
                                }
                            }
                            if (z2 && z4) {
                                throw new LoadingException("forcing fallback to container DynamiteLoader impl", r2 == true ? 1 : 0);
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return i2;
                        }
                    } catch (Exception e3) {
                        e2 = e3;
                        if (e2 instanceof LoadingException) {
                            throw e2;
                        }
                        throw new LoadingException("V2 version check failed: " + e2.getMessage(), e2, r1 == true ? 1 : 0);
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new LoadingException("Failed to connect to dynamite module ContentResolver.", r3 == true ? 1 : 0);
            } catch (Throwable th2) {
                th = th2;
                r0 = context;
                if (r0 != 0) {
                    r0.close();
                }
                throw th;
            }
        } catch (Exception e4) {
            e2 = e4;
        } catch (Throwable th3) {
            th = th3;
            if (r0 != 0) {
                r0.close();
            }
            throw th;
        }
    }

    private static DynamiteModule h(Context context, String str) {
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context);
    }

    private static void i(ClassLoader classLoader) throws LoadingException {
        o oVar;
        m mVar = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                oVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                oVar = iInterfaceQueryLocalInterface instanceof o ? (o) iInterfaceQueryLocalInterface : new o(iBinder);
            }
            o = oVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new LoadingException("Failed to instantiate dynamite loader", e2, mVar);
        }
    }

    private static boolean j(Cursor cursor) {
        k kVar = (k) k.get();
        if (kVar == null || kVar.f5227a != null) {
            return false;
        }
        kVar.f5227a = cursor;
        return true;
    }

    private static boolean k(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(j)) {
            return true;
        }
        boolean zBooleanValue = false;
        if (j == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (com.google.android.gms.common.d.h().j(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                zBooleanValue = true;
            }
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            j = boolValueOf;
            zBooleanValue = boolValueOf.booleanValue();
            if (zBooleanValue && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                h = true;
            }
        }
        if (!zBooleanValue) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return zBooleanValue;
    }

    private static n l(Context context) {
        n nVar;
        synchronized (DynamiteModule.class) {
            n nVar2 = n;
            if (nVar2 != null) {
                return nVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    nVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    nVar = iInterfaceQueryLocalInterface instanceof n ? (n) iInterfaceQueryLocalInterface : new n(iBinder);
                }
                if (nVar != null) {
                    n = nVar;
                    return nVar;
                }
            } catch (Exception e2) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e2.getMessage());
            }
            return null;
        }
    }

    @ResultIgnorabilityUnspecified
    public Context b() {
        return this.f5221a;
    }

    public IBinder d(String str) throws LoadingException {
        try {
            return (IBinder) this.f5221a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new LoadingException("Failed to instantiate module class: ".concat(String.valueOf(str)), e2, null);
        }
    }
}
