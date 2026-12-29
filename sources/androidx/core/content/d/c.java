package androidx.core.content.d;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.Base64;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: FontResourcesParserCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    public interface a {
    }

    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    public static final class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C0060c[] f1499a;

        public b(C0060c[] c0060cArr) {
            this.f1499a = c0060cArr;
        }

        public C0060c[] a() {
            return this.f1499a;
        }
    }

    /* JADX INFO: renamed from: androidx.core.content.d.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    public static final class C0060c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f1500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f1502c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f1503d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1504e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f1505f;

        public C0060c(String str, int i, boolean z, String str2, int i2, int i3) {
            this.f1500a = str;
            this.f1501b = i;
            this.f1502c = z;
            this.f1503d = str2;
            this.f1504e = i2;
            this.f1505f = i3;
        }

        public String a() {
            return this.f1500a;
        }

        public int b() {
            return this.f1505f;
        }

        public int c() {
            return this.f1504e;
        }

        public String d() {
            return this.f1503d;
        }

        public int e() {
            return this.f1501b;
        }

        public boolean f() {
            return this.f1502c;
        }
    }

    /* JADX INFO: compiled from: FontResourcesParserCompat.java */
    public static final class d implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a.h.i.a f1506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f1507b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f1508c;

        public d(a.h.i.a aVar, int i, int i2) {
            this.f1506a = aVar;
            this.f1508c = i;
            this.f1507b = i2;
        }

        public int a() {
            return this.f1508c;
        }

        public a.h.i.a b() {
            return this.f1506a;
        }

        public int c() {
            return this.f1507b;
        }
    }

    private static int a(TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return typedArray.getType(i);
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i, typedValue);
        return typedValue.type;
    }

    public static a b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List<List<byte[]>> c(Resources resources, int i) {
        if (i == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i2 = 0; i2 < typedArrayObtainTypedArray.length(); i2++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        arrayList.add(h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(h(resources.getStringArray(i)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    private static a d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return e(xmlPullParser, resources);
        }
        g(xmlPullParser);
        return null;
    }

    private static a e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), a.h.d.f319e);
        String string = typedArrayObtainAttributes.getString(a.h.d.f320f);
        String string2 = typedArrayObtainAttributes.getString(a.h.d.j);
        String string3 = typedArrayObtainAttributes.getString(a.h.d.k);
        int resourceId = typedArrayObtainAttributes.getResourceId(a.h.d.g, 0);
        int integer = typedArrayObtainAttributes.getInteger(a.h.d.h, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(a.h.d.i, 500);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                g(xmlPullParser);
            }
            return new d(new a.h.i.a(string, string2, string3, c(resources, resourceId)), integer, integer2);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(f(xmlPullParser, resources));
                } else {
                    g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new b((C0060c[]) arrayList.toArray(new C0060c[arrayList.size()]));
    }

    private static C0060c f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), a.h.d.l);
        int i = a.h.d.u;
        if (!typedArrayObtainAttributes.hasValue(i)) {
            i = a.h.d.n;
        }
        int i2 = typedArrayObtainAttributes.getInt(i, 400);
        int i3 = a.h.d.s;
        if (!typedArrayObtainAttributes.hasValue(i3)) {
            i3 = a.h.d.o;
        }
        boolean z = 1 == typedArrayObtainAttributes.getInt(i3, 0);
        int i4 = a.h.d.v;
        if (!typedArrayObtainAttributes.hasValue(i4)) {
            i4 = a.h.d.p;
        }
        int i5 = a.h.d.t;
        if (!typedArrayObtainAttributes.hasValue(i5)) {
            i5 = a.h.d.q;
        }
        String string = typedArrayObtainAttributes.getString(i5);
        int i6 = typedArrayObtainAttributes.getInt(i4, 0);
        int i7 = a.h.d.r;
        if (!typedArrayObtainAttributes.hasValue(i7)) {
            i7 = a.h.d.m;
        }
        int resourceId = typedArrayObtainAttributes.getResourceId(i7, 0);
        String string2 = typedArrayObtainAttributes.getString(i7);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new C0060c(string2, i2, z, string, i6, resourceId);
    }

    private static void g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    private static List<byte[]> h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
