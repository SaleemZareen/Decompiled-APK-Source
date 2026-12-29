package com.facebook.v;

import android.content.Context;
import android.util.Log;
import com.facebook.internal.x;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;

/* JADX INFO: compiled from: AppEventStore.java */
/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4060a = "com.facebook.v.f";

    /* JADX INFO: compiled from: AppEventStore.java */
    private static class a extends ObjectInputStream {
        public a(InputStream inputStream) throws IOException {
            super(inputStream);
        }

        @Override // java.io.ObjectInputStream
        protected ObjectStreamClass readClassDescriptor() throws ClassNotFoundException, IOException {
            ObjectStreamClass classDescriptor = super.readClassDescriptor();
            if (classDescriptor.getName().equals("com.facebook.appevents.AppEventsLogger$AccessTokenAppIdPair$SerializationProxyV1")) {
                return ObjectStreamClass.lookup(com.facebook.v.a.b.class);
            }
            return classDescriptor.getName().equals("com.facebook.appevents.AppEventsLogger$AppEvent$SerializationProxyV1") ? ObjectStreamClass.lookup(c.b.class) : classDescriptor;
        }
    }

    f() {
    }

    public static synchronized void a(com.facebook.v.a aVar, o oVar) {
        com.facebook.v.t.b.b();
        n nVarC = c();
        if (nVarC.b(aVar)) {
            nVarC.c(aVar).addAll(oVar.d());
        } else {
            nVarC.a(aVar, oVar.d());
        }
        d(nVarC);
    }

    public static synchronized void b(d dVar) {
        com.facebook.v.t.b.b();
        n nVarC = c();
        for (com.facebook.v.a aVar : dVar.f()) {
            nVarC.a(aVar, dVar.c(aVar).d());
        }
        d(nVarC);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x008a A[Catch: all -> 0x0091, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x0021, B:9:0x0024, B:41:0x008a, B:12:0x002f, B:21:0x0047, B:22:0x004a, B:25:0x0055, B:26:0x0059, B:28:0x005e, B:29:0x0061, B:33:0x0073, B:32:0x006c, B:35:0x0075, B:36:0x0078, B:39:0x0083), top: B:50:0x0003, inners: #1, #4, #8, #10 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Closeable] */
    public static synchronized n c() {
        n nVar;
        ?? r4;
        Throwable th;
        a aVar;
        String str;
        String str2;
        Object obj;
        Object obj2;
        com.facebook.v.t.b.b();
        ?? E = com.facebook.h.e();
        nVar = null;
        try {
            try {
                aVar = new a(new BufferedInputStream(E.openFileInput("AppEventsLogger.persistedevents")));
                try {
                    n nVar2 = (n) aVar.readObject();
                    x.h(aVar);
                    try {
                        File fileStreamPath = E.getFileStreamPath("AppEventsLogger.persistedevents");
                        fileStreamPath.delete();
                        obj2 = fileStreamPath;
                        obj = aVar;
                    } catch (Exception e2) {
                        Log.w(f4060a, "Got unexpected exception when removing events file: ", e2);
                        obj2 = e2;
                        obj = "Got unexpected exception when removing events file: ";
                    }
                    nVar = nVar2;
                    E = obj2;
                    r4 = obj;
                } catch (FileNotFoundException unused) {
                    x.h(aVar);
                    try {
                        E.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception e3) {
                        e = e3;
                        str = f4060a;
                        str2 = "Got unexpected exception when removing events file: ";
                        Log.w(str, str2, e);
                    }
                    if (nVar == null) {
                        nVar = new n();
                    }
                    return nVar;
                } catch (Exception e4) {
                    e = e4;
                    Log.w(f4060a, "Got unexpected exception while reading events: ", e);
                    x.h(aVar);
                    try {
                        File fileStreamPath2 = E.getFileStreamPath("AppEventsLogger.persistedevents");
                        fileStreamPath2.delete();
                        E = fileStreamPath2;
                        r4 = aVar;
                    } catch (Exception e5) {
                        e = e5;
                        str = f4060a;
                        str2 = "Got unexpected exception when removing events file: ";
                        Log.w(str, str2, e);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                x.h(r4);
                try {
                    E.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                } catch (Exception e6) {
                    Log.w(f4060a, "Got unexpected exception when removing events file: ", e6);
                }
                throw th;
            }
        } catch (FileNotFoundException unused2) {
            aVar = null;
        } catch (Exception e7) {
            e = e7;
            aVar = null;
        } catch (Throwable th3) {
            r4 = 0;
            th = th3;
            x.h(r4);
            E.getFileStreamPath("AppEventsLogger.persistedevents").delete();
            throw th;
        }
        if (nVar == null) {
            nVar = new n();
        }
        return nVar;
    }

    private static void d(n nVar) throws Throwable {
        Context contextE = com.facebook.h.e();
        ObjectOutputStream objectOutputStream = null;
        try {
            try {
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(new BufferedOutputStream(contextE.openFileOutput("AppEventsLogger.persistedevents", 0)));
                try {
                    objectOutputStream2.writeObject(nVar);
                    x.h(objectOutputStream2);
                } catch (Exception e2) {
                    e = e2;
                    objectOutputStream = objectOutputStream2;
                    Log.w(f4060a, "Got unexpected exception while persisting events: ", e);
                    try {
                        contextE.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception unused) {
                    }
                    x.h(objectOutputStream);
                } catch (Throwable th) {
                    th = th;
                    objectOutputStream = objectOutputStream2;
                    x.h(objectOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
