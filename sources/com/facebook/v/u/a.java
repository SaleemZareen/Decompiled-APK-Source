package com.facebook.v.u;

import android.os.AsyncTask;
import com.facebook.h;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Model.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final List<String> v = Arrays.asList("fb_mobile_add_to_cart", "fb_mobile_complete_registration", "other", "fb_mobile_purchase");
    private static final Map<String, String> w = new C0161a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private File f4195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private File f4196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private File f4197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f4199f;
    private String g;
    private String h;
    private d i;
    private d j;
    private d k;
    private d l;
    private d m;
    private d n;
    private d o;
    private d p;
    private d q;
    private d r;
    private d s;
    private d t;
    private d u;

    /* JADX INFO: renamed from: com.facebook.v.u.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Model.java */
    static class C0161a extends HashMap<String, String> {
        C0161a() {
            put("embedding.weight", "embed.weight");
            put("dense1.weight", "fc1.weight");
            put("dense2.weight", "fc2.weight");
            put("dense3.weight", "fc3.weight");
            put("dense1.bias", "fc1.bias");
            put("dense2.bias", "fc2.bias");
            put("dense3.bias", "fc3.bias");
        }
    }

    /* JADX INFO: compiled from: Model.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Runnable f4200f;

        b(Runnable runnable) {
            this.f4200f = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.h()) {
                a.this.e(this.f4200f);
            }
        }
    }

    /* JADX INFO: compiled from: Model.java */
    static class c extends AsyncTask<String, Void, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Runnable f4201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        File f4202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f4203c;

        c(String str, File file, Runnable runnable) {
            this.f4203c = str;
            this.f4202b = file;
            this.f4201a = runnable;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground(String... strArr) {
            try {
                URL url = new URL(this.f4203c);
                int contentLength = ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection())).getContentLength();
                DataInputStream dataInputStream = new DataInputStream(FirebasePerfUrlConnection.openStream(url));
                byte[] bArr = new byte[contentLength];
                dataInputStream.readFully(bArr);
                dataInputStream.close();
                DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(this.f4202b));
                dataOutputStream.write(bArr);
                dataOutputStream.flush();
                dataOutputStream.close();
                return Boolean.TRUE;
            } catch (Exception unused) {
                return Boolean.FALSE;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Boolean bool) {
            if (bool.booleanValue()) {
                this.f4201a.run();
            }
        }
    }

    /* JADX INFO: compiled from: Model.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f4204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float[] f4205b;

        d(int[] iArr, float[] fArr) {
            this.f4204a = iArr;
            this.f4205b = fArr;
        }
    }

    a(String str, int i, String str2, String str3, float[] fArr) {
        this.f4194a = str;
        this.f4198e = i;
        this.f4199f = fArr;
        this.g = str2;
        this.h = str3;
        File file = new File(h.e().getFilesDir(), "facebook_ml/");
        this.f4197d = file;
        if (!file.exists()) {
            this.f4197d.mkdirs();
        }
        this.f4195b = new File(this.f4197d, str + "_" + i);
        this.f4196c = new File(this.f4197d, str + "_" + i + "_rule");
    }

    private void c() {
        File[] fileArrListFiles = this.f4197d.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        String str = this.f4194a + "_" + this.f4198e;
        for (File file : fileArrListFiles) {
            String name = file.getName();
            if (name.startsWith(this.f4194a) && !name.startsWith(str)) {
                file.delete();
            }
        }
    }

    private void d(Runnable runnable) {
        if (this.f4195b.exists()) {
            runnable.run();
        } else if (this.g != null) {
            new c(this.g, this.f4195b, runnable).execute(new String[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Runnable runnable) {
        if (this.f4196c.exists() || this.h == null) {
            runnable.run();
        } else {
            new c(this.h, this.f4196c, runnable).execute(new String[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h() {
        try {
            FileInputStream fileInputStream = new FileInputStream(this.f4195b);
            int iAvailable = fileInputStream.available();
            DataInputStream dataInputStream = new DataInputStream(fileInputStream);
            byte[] bArr = new byte[iAvailable];
            dataInputStream.readFully(bArr);
            dataInputStream.close();
            if (iAvailable < 4) {
                return false;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, 4);
            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
            int i = byteBufferWrap.getInt();
            int i2 = i + 4;
            if (iAvailable < i2) {
                return false;
            }
            JSONObject jSONObject = new JSONObject(new String(bArr, 4, i));
            JSONArray jSONArrayNames = jSONObject.names();
            int length = jSONArrayNames.length();
            String[] strArr = new String[length];
            for (int i3 = 0; i3 < length; i3++) {
                strArr[i3] = jSONArrayNames.getString(i3);
            }
            Arrays.sort(strArr);
            HashMap map = new HashMap();
            int i4 = 0;
            while (true) {
                int i5 = 1;
                if (i4 >= length) {
                    this.i = (d) map.get("embed.weight");
                    this.j = (d) map.get("convs.0.weight");
                    this.k = (d) map.get("convs.1.weight");
                    this.l = (d) map.get("convs.2.weight");
                    d dVar = this.j;
                    float[] fArr = dVar.f4205b;
                    int[] iArr = dVar.f4204a;
                    dVar.f4205b = com.facebook.v.u.c.k(fArr, iArr[0], iArr[1], iArr[2]);
                    d dVar2 = this.k;
                    float[] fArr2 = dVar2.f4205b;
                    int[] iArr2 = dVar2.f4204a;
                    dVar2.f4205b = com.facebook.v.u.c.k(fArr2, iArr2[0], iArr2[1], iArr2[2]);
                    d dVar3 = this.l;
                    float[] fArr3 = dVar3.f4205b;
                    int[] iArr3 = dVar3.f4204a;
                    dVar3.f4205b = com.facebook.v.u.c.k(fArr3, iArr3[0], iArr3[1], iArr3[2]);
                    this.m = (d) map.get("convs.0.bias");
                    this.n = (d) map.get("convs.1.bias");
                    this.o = (d) map.get("convs.2.bias");
                    this.p = (d) map.get("fc1.weight");
                    this.q = (d) map.get("fc2.weight");
                    this.r = (d) map.get("fc3.weight");
                    d dVar4 = this.p;
                    float[] fArr4 = dVar4.f4205b;
                    int[] iArr4 = dVar4.f4204a;
                    dVar4.f4205b = com.facebook.v.u.c.j(fArr4, iArr4[0], iArr4[1]);
                    d dVar5 = this.q;
                    float[] fArr5 = dVar5.f4205b;
                    int[] iArr5 = dVar5.f4204a;
                    dVar5.f4205b = com.facebook.v.u.c.j(fArr5, iArr5[0], iArr5[1]);
                    d dVar6 = this.r;
                    float[] fArr6 = dVar6.f4205b;
                    int[] iArr6 = dVar6.f4204a;
                    dVar6.f4205b = com.facebook.v.u.c.j(fArr6, iArr6[0], iArr6[1]);
                    this.s = (d) map.get("fc1.bias");
                    this.t = (d) map.get("fc2.bias");
                    this.u = (d) map.get("fc3.bias");
                    return true;
                }
                String str = strArr[i4];
                JSONArray jSONArray = jSONObject.getJSONArray(str);
                int length2 = jSONArray.length();
                int[] iArr7 = new int[length2];
                for (int i6 = 0; i6 < length2; i6++) {
                    iArr7[i6] = jSONArray.getInt(i6);
                    i5 *= iArr7[i6];
                }
                int i7 = i5 * 4;
                int i8 = i2 + i7;
                if (i8 > iAvailable) {
                    return false;
                }
                ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr, i2, i7);
                byteBufferWrap2.order(ByteOrder.LITTLE_ENDIAN);
                float[] fArr7 = new float[i5];
                byteBufferWrap2.asFloatBuffer().get(fArr7, 0, i5);
                Map<String, String> map2 = w;
                if (map2.containsKey(str)) {
                    str = map2.get(str);
                }
                map.put(str, new d(iArr7, fArr7));
                i4++;
                i2 = i8;
            }
        } catch (Exception unused) {
            return false;
        }
    }

    File f() {
        return this.f4196c;
    }

    void g(Runnable runnable) {
        d(new b(runnable));
        c();
    }

    String i(float[] fArr, String str) {
        float[] fArrE = com.facebook.v.u.c.e(com.facebook.v.u.d.b(str, 128), this.i.f4205b, 1, 128, 64);
        d dVar = this.j;
        float[] fArr2 = dVar.f4205b;
        int[] iArr = dVar.f4204a;
        float[] fArrC = com.facebook.v.u.c.c(fArrE, fArr2, 1, 128, 64, iArr[2], iArr[0]);
        d dVar2 = this.k;
        float[] fArr3 = dVar2.f4205b;
        int[] iArr2 = dVar2.f4204a;
        float[] fArrC2 = com.facebook.v.u.c.c(fArrE, fArr3, 1, 128, 64, iArr2[2], iArr2[0]);
        d dVar3 = this.l;
        float[] fArr4 = dVar3.f4205b;
        int[] iArr3 = dVar3.f4204a;
        float[] fArrC3 = com.facebook.v.u.c.c(fArrE, fArr4, 1, 128, 64, iArr3[2], iArr3[0]);
        float[] fArr5 = this.m.f4205b;
        int[] iArr4 = this.j.f4204a;
        com.facebook.v.u.c.a(fArrC, fArr5, 1, (128 - iArr4[2]) + 1, iArr4[0]);
        float[] fArr6 = this.n.f4205b;
        int[] iArr5 = this.k.f4204a;
        com.facebook.v.u.c.a(fArrC2, fArr6, 1, (128 - iArr5[2]) + 1, iArr5[0]);
        float[] fArr7 = this.o.f4205b;
        int[] iArr6 = this.l.f4204a;
        com.facebook.v.u.c.a(fArrC3, fArr7, 1, (128 - iArr6[2]) + 1, iArr6[0]);
        int[] iArr7 = this.j.f4204a;
        com.facebook.v.u.c.h(fArrC, ((128 - iArr7[2]) + 1) * iArr7[0]);
        int[] iArr8 = this.k.f4204a;
        com.facebook.v.u.c.h(fArrC2, ((128 - iArr8[2]) + 1) * iArr8[0]);
        int[] iArr9 = this.l.f4204a;
        com.facebook.v.u.c.h(fArrC3, ((128 - iArr9[2]) + 1) * iArr9[0]);
        int[] iArr10 = this.j.f4204a;
        float[] fArrF = com.facebook.v.u.c.f(fArrC, (128 - iArr10[2]) + 1, iArr10[0], (128 - iArr10[2]) + 1);
        int[] iArr11 = this.k.f4204a;
        float[] fArrF2 = com.facebook.v.u.c.f(fArrC2, (128 - iArr11[2]) + 1, iArr11[0], (128 - iArr11[2]) + 1);
        int[] iArr12 = this.l.f4204a;
        float[] fArrB = com.facebook.v.u.c.b(com.facebook.v.u.c.b(com.facebook.v.u.c.b(fArrF, fArrF2), com.facebook.v.u.c.f(fArrC3, (128 - iArr12[2]) + 1, iArr12[0], (128 - iArr12[2]) + 1)), fArr);
        d dVar4 = this.p;
        float[] fArr8 = dVar4.f4205b;
        float[] fArr9 = this.s.f4205b;
        int[] iArr13 = dVar4.f4204a;
        float[] fArrD = com.facebook.v.u.c.d(fArrB, fArr8, fArr9, 1, iArr13[1], iArr13[0]);
        com.facebook.v.u.c.h(fArrD, this.s.f4204a[0]);
        d dVar5 = this.q;
        float[] fArr10 = dVar5.f4205b;
        float[] fArr11 = this.t.f4205b;
        int[] iArr14 = dVar5.f4204a;
        float[] fArrD2 = com.facebook.v.u.c.d(fArrD, fArr10, fArr11, 1, iArr14[1], iArr14[0]);
        com.facebook.v.u.c.h(fArrD2, this.t.f4204a[0]);
        d dVar6 = this.r;
        float[] fArr12 = dVar6.f4205b;
        float[] fArr13 = this.u.f4205b;
        int[] iArr15 = dVar6.f4204a;
        float[] fArrD3 = com.facebook.v.u.c.d(fArrD2, fArr12, fArr13, 1, iArr15[1], iArr15[0]);
        com.facebook.v.u.c.i(fArrD3, this.u.f4204a[0]);
        return k(fArrD3);
    }

    String j(float[] fArr) {
        if (fArr[1] >= this.f4199f[0]) {
            return "SHOULD_FILTER";
        }
        return null;
    }

    String k(float[] fArr) {
        if (fArr.length != 0 && this.f4199f.length != 0) {
            if (this.f4194a.equals("SUGGEST_EVENT")) {
                return l(fArr);
            }
            if (this.f4194a.equals("DATA_DETECTION_ADDRESS")) {
                return j(fArr);
            }
        }
        return null;
    }

    String l(float[] fArr) {
        if (this.f4199f.length != fArr.length) {
            return null;
        }
        int i = 0;
        while (true) {
            float[] fArr2 = this.f4199f;
            if (i >= fArr2.length) {
                return "other";
            }
            if (fArr[i] >= fArr2[i]) {
                return v.get(i);
            }
            i++;
        }
    }
}
