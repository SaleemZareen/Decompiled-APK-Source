package a.a.o;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.s0;
import androidx.appcompat.widget.z;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: SupportMenuInflater.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Class<?>[] f104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Class<?>[] f105f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Context f108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f109d;

    /* JADX INFO: compiled from: SupportMenuInflater.java */
    private static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class<?>[] f110c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f112b;

        public a(Object obj, String str) {
            this.f111a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f112b = cls.getMethod(str, f110c);
            } catch (Exception e2) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e2);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f112b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f112b.invoke(this.f111a, menuItem)).booleanValue();
                }
                this.f112b.invoke(this.f111a, menuItem);
                return true;
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    /* JADX INFO: compiled from: SupportMenuInflater.java */
    private class b {
        a.h.l.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Menu f113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f115c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f116d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f117e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f118f;
        private boolean g;
        private boolean h;
        private int i;
        private int j;
        private CharSequence k;
        private CharSequence l;
        private int m;
        private char n;
        private int o;
        private char p;
        private int q;
        private int r;
        private boolean s;
        private boolean t;
        private boolean u;
        private int v;
        private int w;
        private String x;
        private String y;
        private String z;

        public b(Menu menu) {
            this.f113a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private <T> T e(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f108c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e2) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e2);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z = false;
            menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
            int i = this.v;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.z != null) {
                if (g.this.f108c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.z));
            }
            if (this.r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.i) {
                    ((androidx.appcompat.view.menu.i) menuItem).t(true);
                } else if (menuItem instanceof j) {
                    ((j) menuItem).h(true);
                }
            }
            String str = this.x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f104e, g.this.f106a));
                z = true;
            }
            int i2 = this.w;
            if (i2 > 0) {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i2);
                }
            }
            a.h.l.b bVar = this.A;
            if (bVar != null) {
                a.h.l.i.a(menuItem, bVar);
            }
            a.h.l.i.c(menuItem, this.B);
            a.h.l.i.g(menuItem, this.C);
            a.h.l.i.b(menuItem, this.n, this.o);
            a.h.l.i.f(menuItem, this.p, this.q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                a.h.l.i.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                a.h.l.i.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.h = true;
            i(this.f113a.add(this.f114b, this.i, this.j, this.k));
        }

        public SubMenu b() {
            this.h = true;
            SubMenu subMenuAddSubMenu = this.f113a.addSubMenu(this.f114b, this.i, this.j, this.k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.f108c.obtainStyledAttributes(attributeSet, a.a.j.p1);
            this.f114b = typedArrayObtainStyledAttributes.getResourceId(a.a.j.r1, 0);
            this.f115c = typedArrayObtainStyledAttributes.getInt(a.a.j.t1, 0);
            this.f116d = typedArrayObtainStyledAttributes.getInt(a.a.j.u1, 0);
            this.f117e = typedArrayObtainStyledAttributes.getInt(a.a.j.v1, 0);
            this.f118f = typedArrayObtainStyledAttributes.getBoolean(a.a.j.s1, true);
            this.g = typedArrayObtainStyledAttributes.getBoolean(a.a.j.q1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            s0 s0VarU = s0.u(g.this.f108c, attributeSet, a.a.j.w1);
            this.i = s0VarU.n(a.a.j.z1, 0);
            this.j = (s0VarU.k(a.a.j.C1, this.f115c) & (-65536)) | (s0VarU.k(a.a.j.D1, this.f116d) & 65535);
            this.k = s0VarU.p(a.a.j.E1);
            this.l = s0VarU.p(a.a.j.F1);
            this.m = s0VarU.n(a.a.j.x1, 0);
            this.n = c(s0VarU.o(a.a.j.G1));
            this.o = s0VarU.k(a.a.j.N1, RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT);
            this.p = c(s0VarU.o(a.a.j.H1));
            this.q = s0VarU.k(a.a.j.R1, RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT);
            int i = a.a.j.I1;
            if (s0VarU.s(i)) {
                this.r = s0VarU.a(i, false) ? 1 : 0;
            } else {
                this.r = this.f117e;
            }
            this.s = s0VarU.a(a.a.j.A1, false);
            this.t = s0VarU.a(a.a.j.B1, this.f118f);
            this.u = s0VarU.a(a.a.j.y1, this.g);
            this.v = s0VarU.k(a.a.j.S1, -1);
            this.z = s0VarU.o(a.a.j.J1);
            this.w = s0VarU.n(a.a.j.K1, 0);
            this.x = s0VarU.o(a.a.j.M1);
            String strO = s0VarU.o(a.a.j.L1);
            this.y = strO;
            boolean z = strO != null;
            if (z && this.w == 0 && this.x == null) {
                this.A = (a.h.l.b) e(strO, g.f105f, g.this.f107b);
            } else {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.A = null;
            }
            this.B = s0VarU.p(a.a.j.O1);
            this.C = s0VarU.p(a.a.j.T1);
            int i2 = a.a.j.Q1;
            if (s0VarU.s(i2)) {
                this.E = z.e(s0VarU.k(i2, -1), this.E);
            } else {
                this.E = null;
            }
            int i3 = a.a.j.P1;
            if (s0VarU.s(i3)) {
                this.D = s0VarU.c(i3);
            } else {
                this.D = null;
            }
            s0VarU.w();
            this.h = false;
        }

        public void h() {
            this.f114b = 0;
            this.f115c = 0;
            this.f116d = 0;
            this.f117e = 0;
            this.f118f = true;
            this.g = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f104e = clsArr;
        f105f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f108c = context;
        Object[] objArr = {context};
        this.f106a = objArr;
        this.f107b = objArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                }
                throw new RuntimeException("Expecting menu, got " + name);
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        String str = null;
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z2 && name2.equals(str)) {
                        str = null;
                        z2 = false;
                    } else if (name2.equals("group")) {
                        bVar.h();
                    } else if (name2.equals("item")) {
                        if (!bVar.d()) {
                            a.h.l.b bVar2 = bVar.A;
                            if (bVar2 == null || !bVar2.a()) {
                                bVar.a();
                            } else {
                                bVar.b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z = true;
                    }
                }
            } else if (!z2) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.g(attributeSet);
                } else if (name3.equals("menu")) {
                    c(xmlPullParser, attributeSet, bVar.b());
                } else {
                    str = name3;
                    z2 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    Object b() {
        if (this.f109d == null) {
            this.f109d = a(this.f108c);
        }
        return this.f109d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i, Menu menu) {
        if (!(menu instanceof a.h.g.a.a)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f108c.getResources().getLayout(i);
                    c(layout, Xml.asAttributeSet(layout), menu);
                    if (layout != null) {
                        layout.close();
                    }
                } catch (XmlPullParserException e2) {
                    throw new InflateException("Error inflating menu XML", e2);
                }
            } catch (IOException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
