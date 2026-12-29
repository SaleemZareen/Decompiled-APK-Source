package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ConstraintLayoutStates.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SparseArray<a> f1359a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SparseArray<d> f1360b = new SparseArray<>();

    /* JADX INFO: compiled from: ConstraintLayoutStates.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<b> f1362b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1363c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        d f1364d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f1363c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), i.K3);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == i.L3) {
                    this.f1361a = typedArrayObtainStyledAttributes.getResourceId(index, this.f1361a);
                } else if (index == i.M3) {
                    this.f1363c = typedArrayObtainStyledAttributes.getResourceId(index, this.f1363c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f1363c);
                    context.getResources().getResourceName(this.f1363c);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f1364d = dVar;
                        dVar.f(context, this.f1363c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f1362b.add(bVar);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayoutStates.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f1365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f1366b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f1367c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f1368d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1369e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        d f1370f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f1365a = Float.NaN;
            this.f1366b = Float.NaN;
            this.f1367c = Float.NaN;
            this.f1368d = Float.NaN;
            this.f1369e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), i.Z3);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == i.a4) {
                    this.f1369e = typedArrayObtainStyledAttributes.getResourceId(index, this.f1369e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f1369e);
                    context.getResources().getResourceName(this.f1369e);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f1370f = dVar;
                        dVar.f(context, this.f1369e);
                    }
                } else if (index == i.b4) {
                    this.f1368d = typedArrayObtainStyledAttributes.getDimension(index, this.f1368d);
                } else if (index == i.c4) {
                    this.f1366b = typedArrayObtainStyledAttributes.getDimension(index, this.f1366b);
                } else if (index == i.d4) {
                    this.f1367c = typedArrayObtainStyledAttributes.getDimension(index, this.f1367c);
                } else if (index == i.e4) {
                    this.f1365a = typedArrayObtainStyledAttributes.getDimension(index, this.f1365a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    c(Context context, ConstraintLayout constraintLayout, int i) {
        a(context, i);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void a(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        a aVar = null;
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    byte b2 = -1;
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                b2 = 4;
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                b2 = 2;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                b2 = 1;
                            }
                            break;
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                b2 = 0;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b2 = 3;
                            }
                            break;
                    }
                    if (b2 != 0 && b2 != 1) {
                        if (b2 == 2) {
                            aVar = new a(context, xml);
                            this.f1359a.put(aVar.f1361a, aVar);
                        } else if (b2 == 3) {
                            b bVar = new b(context, xml);
                            if (aVar != null) {
                                aVar.a(bVar);
                            }
                        } else if (b2 != 4) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            b(context, xml);
                        }
                    }
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (XmlPullParserException e3) {
            e3.printStackTrace();
        }
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        d dVar = new d();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if ("id".equals(xmlPullParser.getAttributeName(i))) {
                String attributeValue = xmlPullParser.getAttributeValue(i);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue == null || attributeValue.length() <= 1) {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    } else {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    }
                }
                dVar.n(context, xmlPullParser);
                this.f1360b.put(identifier, dVar);
                return;
            }
        }
    }

    public void c(f fVar) {
    }
}
