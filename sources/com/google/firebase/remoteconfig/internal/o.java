package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigStorageClient.java */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, o> f9584c = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9586b;

    private o(Context context, String str) {
        this.f9585a = context;
        this.f9586b = str;
    }

    public static synchronized o c(Context context, String str) {
        Map<String, o> map;
        map = f9584c;
        if (!map.containsKey(str)) {
            map.put(str, new o(context, str));
        }
        return map.get(str);
    }

    public synchronized Void a() {
        this.f9585a.deleteFile(this.f9586b);
        return null;
    }

    String b() {
        return this.f9586b;
    }

    public synchronized f d() throws IOException {
        FileInputStream fileInputStreamOpenFileInput;
        Throwable th;
        try {
            try {
                fileInputStreamOpenFileInput = this.f9585a.openFileInput(this.f9586b);
                try {
                    int iAvailable = fileInputStreamOpenFileInput.available();
                    byte[] bArr = new byte[iAvailable];
                    fileInputStreamOpenFileInput.read(bArr, 0, iAvailable);
                    f fVarB = f.b(new JSONObject(new String(bArr, "UTF-8")));
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                    return fVarB;
                } catch (FileNotFoundException | JSONException unused) {
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        } catch (FileNotFoundException | JSONException unused2) {
            fileInputStreamOpenFileInput = null;
        } catch (Throwable th4) {
            fileInputStreamOpenFileInput = null;
            th = th4;
        }
    }

    public synchronized Void e(f fVar) throws IOException {
        FileOutputStream fileOutputStreamOpenFileOutput = this.f9585a.openFileOutput(this.f9586b, 0);
        try {
            fileOutputStreamOpenFileOutput.write(fVar.toString().getBytes("UTF-8"));
            fileOutputStreamOpenFileOutput.close();
        } catch (Throwable th) {
            fileOutputStreamOpenFileOutput.close();
            throw th;
        }
        return null;
    }
}
