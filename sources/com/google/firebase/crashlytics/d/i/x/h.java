package com.google.firebase.crashlytics.d.i.x;

import android.util.Base64;
import android.util.JsonReader;
import com.google.firebase.crashlytics.d.i.v;
import com.google.firebase.crashlytics.d.i.w;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: CrashlyticsReportJsonTransform.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.encoders.a f8494a;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CrashlyticsReportJsonTransform.java */
    interface a<T> {
        T a(JsonReader jsonReader) throws IOException;
    }

    static {
        com.google.firebase.encoders.h.d dVar = new com.google.firebase.encoders.h.d();
        dVar.g(com.google.firebase.crashlytics.d.i.a.f8243a);
        dVar.h(true);
        f8494a = dVar.f();
    }

    private static v A(JsonReader jsonReader) throws IOException {
        v.a aVarB = v.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "ndkPayload":
                    aVarB.f(y(jsonReader));
                    break;
                case "sdkVersion":
                    aVarB.h(jsonReader.nextString());
                    break;
                case "buildVersion":
                    aVarB.b(jsonReader.nextString());
                    break;
                case "gmpAppId":
                    aVarB.d(jsonReader.nextString());
                    break;
                case "installationUuid":
                    aVarB.e(jsonReader.nextString());
                    break;
                case "platform":
                    aVarB.g(jsonReader.nextInt());
                    break;
                case "displayVersion":
                    aVarB.c(jsonReader.nextString());
                    break;
                case "session":
                    aVarB.i(B(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarB.a();
    }

    private static v.d B(JsonReader jsonReader) throws IOException {
        v.d.b bVarA = v.d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "startedAt":
                    bVarA.l(jsonReader.nextLong());
                    break;
                case "identifier":
                    bVarA.j(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "endedAt":
                    bVarA.e(Long.valueOf(jsonReader.nextLong()));
                    break;
                case "device":
                    bVarA.d(m(jsonReader));
                    break;
                case "events":
                    bVarA.f(k(jsonReader, com.google.firebase.crashlytics.d.i.x.a.b()));
                    break;
                case "os":
                    bVarA.k(z(jsonReader));
                    break;
                case "app":
                    bVarA.b(j(jsonReader));
                    break;
                case "user":
                    bVarA.m(C(jsonReader));
                    break;
                case "generator":
                    bVarA.g(jsonReader.nextString());
                    break;
                case "crashed":
                    bVarA.c(jsonReader.nextBoolean());
                    break;
                case "generatorType":
                    bVarA.h(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarA.a();
    }

    private static v.d.f C(JsonReader jsonReader) throws IOException {
        v.d.f.a aVarA = v.d.f.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("identifier")) {
                aVarA.b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static v.d.a j(JsonReader jsonReader) throws IOException {
        v.d.a.AbstractC0242a abstractC0242aA = v.d.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "identifier":
                    abstractC0242aA.e(jsonReader.nextString());
                    break;
                case "developmentPlatform":
                    abstractC0242aA.b(jsonReader.nextString());
                    break;
                case "developmentPlatformVersion":
                    abstractC0242aA.c(jsonReader.nextString());
                    break;
                case "version":
                    abstractC0242aA.g(jsonReader.nextString());
                    break;
                case "installationUuid":
                    abstractC0242aA.f(jsonReader.nextString());
                    break;
                case "displayVersion":
                    abstractC0242aA.d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0242aA.a();
    }

    private static <T> w<T> k(JsonReader jsonReader, a<T> aVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(aVar.a(jsonReader));
        }
        jsonReader.endArray();
        return w.b(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static v.b l(JsonReader jsonReader) throws IOException {
        v.b.a aVarA = v.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("key")) {
                aVarA.b(jsonReader.nextString());
            } else if (strNextName.equals("value")) {
                aVarA.c(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static v.d.c m(JsonReader jsonReader) throws IOException {
        v.d.c.a aVarA = v.d.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "simulator":
                    aVarA.i(jsonReader.nextBoolean());
                    break;
                case "manufacturer":
                    aVarA.e(jsonReader.nextString());
                    break;
                case "ram":
                    aVarA.h(jsonReader.nextLong());
                    break;
                case "arch":
                    aVarA.b(jsonReader.nextInt());
                    break;
                case "diskSpace":
                    aVarA.d(jsonReader.nextLong());
                    break;
                case "cores":
                    aVarA.c(jsonReader.nextInt());
                    break;
                case "model":
                    aVarA.f(jsonReader.nextString());
                    break;
                case "state":
                    aVarA.j(jsonReader.nextInt());
                    break;
                case "modelClass":
                    aVarA.g(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static v.d.AbstractC0243d n(JsonReader jsonReader) throws IOException {
        v.d.AbstractC0243d.b bVarA = v.d.AbstractC0243d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "device":
                    bVarA.c(q(jsonReader));
                    break;
                case "app":
                    bVarA.b(o(jsonReader));
                    break;
                case "log":
                    bVarA.d(u(jsonReader));
                    break;
                case "type":
                    bVarA.f(jsonReader.nextString());
                    break;
                case "timestamp":
                    bVarA.e(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarA.a();
    }

    private static v.d.AbstractC0243d.a o(JsonReader jsonReader) throws IOException {
        v.d.AbstractC0243d.a.AbstractC0244a abstractC0244aA = v.d.AbstractC0243d.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "background":
                    abstractC0244aA.b(Boolean.valueOf(jsonReader.nextBoolean()));
                    break;
                case "execution":
                    abstractC0244aA.d(r(jsonReader));
                    break;
                case "customAttributes":
                    abstractC0244aA.c(k(jsonReader, c.b()));
                    break;
                case "uiOrientation":
                    abstractC0244aA.e(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0244aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static v.d.AbstractC0243d.a.b.AbstractC0245a p(JsonReader jsonReader) throws IOException {
        v.d.AbstractC0243d.a.b.AbstractC0245a.AbstractC0246a abstractC0246aA = v.d.AbstractC0243d.a.b.AbstractC0245a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "name":
                    abstractC0246aA.c(jsonReader.nextString());
                    break;
                case "size":
                    abstractC0246aA.d(jsonReader.nextLong());
                    break;
                case "uuid":
                    abstractC0246aA.f(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "baseAddress":
                    abstractC0246aA.b(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0246aA.a();
    }

    private static v.d.AbstractC0243d.c q(JsonReader jsonReader) throws IOException {
        v.d.AbstractC0243d.c.a aVarA = v.d.AbstractC0243d.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "batteryLevel":
                    aVarA.b(Double.valueOf(jsonReader.nextDouble()));
                    break;
                case "batteryVelocity":
                    aVarA.c(jsonReader.nextInt());
                    break;
                case "orientation":
                    aVarA.e(jsonReader.nextInt());
                    break;
                case "diskUsed":
                    aVarA.d(jsonReader.nextLong());
                    break;
                case "ramUsed":
                    aVarA.g(jsonReader.nextLong());
                    break;
                case "proximityOn":
                    aVarA.f(jsonReader.nextBoolean());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static v.d.AbstractC0243d.a.b r(JsonReader jsonReader) throws IOException {
        v.d.AbstractC0243d.a.b.AbstractC0247b abstractC0247bA = v.d.AbstractC0243d.a.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "threads":
                    abstractC0247bA.e(k(jsonReader, d.b()));
                    break;
                case "signal":
                    abstractC0247bA.d(v(jsonReader));
                    break;
                case "binaries":
                    abstractC0247bA.b(k(jsonReader, e.b()));
                    break;
                case "exception":
                    abstractC0247bA.c(s(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0247bA.a();
    }

    private static v.d.AbstractC0243d.a.b.c s(JsonReader jsonReader) throws IOException {
        v.d.AbstractC0243d.a.b.c.AbstractC0248a abstractC0248aA = v.d.AbstractC0243d.a.b.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "frames":
                    abstractC0248aA.c(k(jsonReader, f.b()));
                    break;
                case "reason":
                    abstractC0248aA.e(jsonReader.nextString());
                    break;
                case "type":
                    abstractC0248aA.f(jsonReader.nextString());
                    break;
                case "causedBy":
                    abstractC0248aA.b(s(jsonReader));
                    break;
                case "overflowCount":
                    abstractC0248aA.d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0248aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static v.d.AbstractC0243d.a.b.e.AbstractC0252b t(JsonReader jsonReader) throws IOException {
        v.d.AbstractC0243d.a.b.e.AbstractC0252b.AbstractC0253a abstractC0253aA = v.d.AbstractC0243d.a.b.e.AbstractC0252b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "offset":
                    abstractC0253aA.d(jsonReader.nextLong());
                    break;
                case "symbol":
                    abstractC0253aA.f(jsonReader.nextString());
                    break;
                case "pc":
                    abstractC0253aA.e(jsonReader.nextLong());
                    break;
                case "file":
                    abstractC0253aA.b(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0253aA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0253aA.a();
    }

    private static v.d.AbstractC0243d.AbstractC0254d u(JsonReader jsonReader) throws IOException {
        v.d.AbstractC0243d.AbstractC0254d.a aVarA = v.d.AbstractC0243d.AbstractC0254d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("content")) {
                aVarA.b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static v.d.AbstractC0243d.a.b.AbstractC0249d v(JsonReader jsonReader) throws IOException {
        v.d.AbstractC0243d.a.b.AbstractC0249d.AbstractC0250a abstractC0250aA = v.d.AbstractC0243d.a.b.AbstractC0249d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "address":
                    abstractC0250aA.b(jsonReader.nextLong());
                    break;
                case "code":
                    abstractC0250aA.c(jsonReader.nextString());
                    break;
                case "name":
                    abstractC0250aA.d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0250aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static v.d.AbstractC0243d.a.b.e w(JsonReader jsonReader) throws IOException {
        v.d.AbstractC0243d.a.b.e.AbstractC0251a abstractC0251aA = v.d.AbstractC0243d.a.b.e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "frames":
                    abstractC0251aA.b(k(jsonReader, g.b()));
                    break;
                case "name":
                    abstractC0251aA.d(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0251aA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0251aA.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static v.c.b x(JsonReader jsonReader) throws IOException {
        v.c.b.a aVarA = v.c.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("filename")) {
                aVarA.c(jsonReader.nextString());
            } else if (strNextName.equals("contents")) {
                aVarA.b(Base64.decode(jsonReader.nextString(), 2));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static v.c y(JsonReader jsonReader) throws IOException {
        v.c.a aVarA = v.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("files")) {
                aVarA.b(k(jsonReader, b.b()));
            } else if (strNextName.equals("orgId")) {
                aVarA.c(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    private static v.d.e z(JsonReader jsonReader) throws IOException {
        v.d.e.a aVarA = v.d.e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "buildVersion":
                    aVarA.b(jsonReader.nextString());
                    break;
                case "jailbroken":
                    aVarA.c(jsonReader.nextBoolean());
                    break;
                case "version":
                    aVarA.e(jsonReader.nextString());
                    break;
                case "platform":
                    aVarA.d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    public v D(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                v vVarA = A(jsonReader);
                jsonReader.close();
                return vVarA;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        } catch (IllegalStateException e2) {
            throw new IOException(e2);
        }
    }

    public String E(v vVar) {
        return f8494a.a(vVar);
    }

    public v.d.AbstractC0243d h(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                v.d.AbstractC0243d abstractC0243dN = n(jsonReader);
                jsonReader.close();
                return abstractC0243dN;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        } catch (IllegalStateException e2) {
            throw new IOException(e2);
        }
    }

    public String i(v.d.AbstractC0243d abstractC0243d) {
        return f8494a.a(abstractC0243d);
    }
}
