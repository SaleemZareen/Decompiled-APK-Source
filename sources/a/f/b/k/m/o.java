package a.f.b.k.m;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: WidgetGroup.java */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static int f284f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f287c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<a.f.b.k.e> f285a = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<a> f288d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f289e = -1;

    /* JADX INFO: compiled from: WidgetGroup.java */
    class a {
        public a(o oVar, a.f.b.k.e eVar, a.f.b.d dVar, int i) {
            new WeakReference(eVar);
            dVar.x(eVar.F);
            dVar.x(eVar.G);
            dVar.x(eVar.H);
            dVar.x(eVar.I);
            dVar.x(eVar.J);
        }
    }

    public o(int i) {
        this.f286b = -1;
        this.f287c = 0;
        int i2 = f284f;
        f284f = i2 + 1;
        this.f286b = i2;
        this.f287c = i;
    }

    private String e() {
        int i = this.f287c;
        if (i == 0) {
            return "Horizontal";
        }
        if (i == 1) {
            return "Vertical";
        }
        return i == 2 ? "Both" : "Unknown";
    }

    private int j(a.f.b.d dVar, ArrayList<a.f.b.k.e> arrayList, int i) {
        int iX;
        int iX2;
        a.f.b.k.f fVar = (a.f.b.k.f) arrayList.get(0).I();
        dVar.D();
        fVar.g(dVar, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList.get(i2).g(dVar, false);
        }
        if (i == 0 && fVar.y0 > 0) {
            a.f.b.k.b.b(fVar, dVar, arrayList, 0);
        }
        if (i == 1 && fVar.z0 > 0) {
            a.f.b.k.b.b(fVar, dVar, arrayList, 1);
        }
        try {
            dVar.z();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.f288d = new ArrayList<>();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.f288d.add(new a(this, arrayList.get(i3), dVar, i));
        }
        if (i == 0) {
            iX = dVar.x(fVar.F);
            iX2 = dVar.x(fVar.H);
            dVar.D();
        } else {
            iX = dVar.x(fVar.G);
            iX2 = dVar.x(fVar.I);
            dVar.D();
        }
        return iX2 - iX;
    }

    public boolean a(a.f.b.k.e eVar) {
        if (this.f285a.contains(eVar)) {
            return false;
        }
        this.f285a.add(eVar);
        return true;
    }

    public void b(ArrayList<o> arrayList) {
        int size = this.f285a.size();
        if (this.f289e != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                o oVar = arrayList.get(i);
                if (this.f289e == oVar.f286b) {
                    g(this.f287c, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c() {
        return this.f286b;
    }

    public int d() {
        return this.f287c;
    }

    public int f(a.f.b.d dVar, int i) {
        if (this.f285a.size() == 0) {
            return 0;
        }
        return j(dVar, this.f285a, i);
    }

    public void g(int i, o oVar) {
        for (a.f.b.k.e eVar : this.f285a) {
            oVar.a(eVar);
            if (i == 0) {
                eVar.m0 = oVar.c();
            } else {
                eVar.n0 = oVar.c();
            }
        }
        this.f289e = oVar.f286b;
    }

    public void h(boolean z) {
    }

    public void i(int i) {
        this.f287c = i;
    }

    public String toString() {
        String str = e() + " [" + this.f286b + "] <";
        Iterator<a.f.b.k.e> it = this.f285a.iterator();
        while (it.hasNext()) {
            str = str + " " + it.next().r();
        }
        return str + " >";
    }
}
