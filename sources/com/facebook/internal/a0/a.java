package com.facebook.internal.a0;

import android.os.Build;
import com.facebook.internal.x;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: InstrumentData.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f3777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Long f3778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f3779f;

    /* JADX INFO: renamed from: com.facebook.internal.a0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InstrumentData.java */
    static /* synthetic */ class C0138a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3780a;

        static {
            int[] iArr = new int[b.values().length];
            f3780a = iArr;
            try {
                iArr[b.CrashReport.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3780a[b.CrashShield.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3780a[b.ThreadCheck.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: InstrumentData.java */
    public enum b {
        CrashReport,
        CrashShield,
        ThreadCheck;

        @Override // java.lang.Enum
        public String toString() {
            int i2 = C0138a.f3780a[ordinal()];
            if (i2 == 1) {
                return "CrashReport";
            }
            if (i2 != 2) {
                return i2 != 3 ? "Unknown" : "ThreadCheck";
            }
            return "CrashShield";
        }
    }

    public a(Throwable th, b bVar) {
        this.f3775b = x.s();
        this.f3776c = c.b(th);
        this.f3777d = c.d(th);
        this.f3778e = Long.valueOf(System.currentTimeMillis() / 1000);
        this.f3779f = bVar.toString();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("crash_log_");
        stringBuffer.append(this.f3778e.toString());
        stringBuffer.append(".json");
        this.f3774a = stringBuffer.toString();
    }

    public void a() {
        c.a(this.f3774a);
    }

    public int b(a aVar) {
        Long l = this.f3778e;
        if (l == null) {
            return -1;
        }
        Long l2 = aVar.f3778e;
        if (l2 == null) {
            return 1;
        }
        return l2.compareTo(l);
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_os_version", Build.VERSION.RELEASE);
            jSONObject.put("device_model", Build.MODEL);
            String str = this.f3775b;
            if (str != null) {
                jSONObject.put("app_version", str);
            }
            Long l = this.f3778e;
            if (l != null) {
                jSONObject.put("timestamp", l);
            }
            String str2 = this.f3776c;
            if (str2 != null) {
                jSONObject.put("reason", str2);
            }
            String str3 = this.f3777d;
            if (str3 != null) {
                jSONObject.put("callstack", str3);
            }
            String str4 = this.f3779f;
            if (str4 != null) {
                jSONObject.put("type", str4);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public boolean d() {
        return (this.f3777d == null || this.f3778e == null) ? false : true;
    }

    public void e() {
        if (d()) {
            c.i(this.f3774a, toString());
        }
    }

    public String toString() {
        JSONObject jSONObjectC = c();
        if (jSONObjectC == null) {
            return null;
        }
        return jSONObjectC.toString();
    }

    public a(File file) {
        String name = file.getName();
        this.f3774a = name;
        JSONObject jSONObjectG = c.g(name, true);
        if (jSONObjectG != null) {
            this.f3775b = jSONObjectG.optString("app_version", null);
            this.f3776c = jSONObjectG.optString("reason", null);
            this.f3777d = jSONObjectG.optString("callstack", null);
            this.f3778e = Long.valueOf(jSONObjectG.optLong("timestamp", 0L));
            this.f3779f = jSONObjectG.optString("type", null);
        }
    }
}
