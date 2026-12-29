package com.facebook.v.r;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListView;
import com.facebook.FacebookException;
import com.facebook.h;
import com.facebook.internal.l;
import com.facebook.internal.m;
import com.facebook.internal.p;
import com.facebook.internal.x;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: CodelessMatcher.java */
/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f4108f = "com.facebook.v.r.c";
    private static c g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f4109a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Set<Activity> f4110b = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<ViewTreeObserverOnGlobalLayoutListenerC0153c> f4111c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashSet<String> f4112d = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashMap<Integer, HashSet<String>> f4113e = new HashMap<>();

    /* JADX INFO: compiled from: CodelessMatcher.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.g();
        }
    }

    /* JADX INFO: compiled from: CodelessMatcher.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<View> f4115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4116b;

        public b(View view, String str) {
            this.f4115a = new WeakReference<>(view);
            this.f4116b = str;
        }

        public View a() {
            WeakReference<View> weakReference = this.f4115a;
            if (weakReference == null) {
                return null;
            }
            return weakReference.get();
        }

        public String b() {
            return this.f4116b;
        }
    }

    /* JADX INFO: renamed from: com.facebook.v.r.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CodelessMatcher.java */
    protected static class ViewTreeObserverOnGlobalLayoutListenerC0153c implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private WeakReference<View> f4117f;
        private List<com.facebook.v.r.g.a> g;
        private final Handler h;
        private HashSet<String> i;
        private final String j;

        public ViewTreeObserverOnGlobalLayoutListenerC0153c(View view, Handler handler, HashSet<String> hashSet, String str) {
            this.f4117f = new WeakReference<>(view);
            this.h = handler;
            this.i = hashSet;
            this.j = str;
            handler.postDelayed(this, 200L);
        }

        private void a(b bVar, View view, com.facebook.v.r.g.a aVar) {
            if (aVar == null) {
                return;
            }
            try {
                View viewA = bVar.a();
                if (viewA == null) {
                    return;
                }
                View viewA2 = com.facebook.v.r.g.f.a(viewA);
                if (viewA2 != null && com.facebook.v.r.g.f.o(viewA, viewA2)) {
                    d(bVar, view, aVar);
                    return;
                }
                if (viewA.getClass().getName().startsWith("com.facebook.react")) {
                    return;
                }
                if (!(viewA instanceof AdapterView)) {
                    b(bVar, view, aVar);
                } else if (viewA instanceof ListView) {
                    c(bVar, view, aVar);
                }
            } catch (Exception e2) {
                x.S(c.f4108f, e2);
            }
        }

        private void b(b bVar, View view, com.facebook.v.r.g.a aVar) {
            View viewA = bVar.a();
            if (viewA == null) {
                return;
            }
            String strB = bVar.b();
            View.OnClickListener onClickListenerF = com.facebook.v.r.g.f.f(viewA);
            boolean z = (onClickListenerF instanceof com.facebook.v.r.a.b) && ((com.facebook.v.r.a.b) onClickListenerF).a();
            if (this.i.contains(strB) || z) {
                return;
            }
            viewA.setOnClickListener(com.facebook.v.r.a.b(aVar, view, viewA));
            this.i.add(strB);
        }

        private void c(b bVar, View view, com.facebook.v.r.g.a aVar) {
            AdapterView adapterView = (AdapterView) bVar.a();
            if (adapterView == null) {
                return;
            }
            String strB = bVar.b();
            AdapterView.OnItemClickListener onItemClickListener = adapterView.getOnItemClickListener();
            boolean z = (onItemClickListener instanceof com.facebook.v.r.a.c) && ((com.facebook.v.r.a.c) onItemClickListener).a();
            if (this.i.contains(strB) || z) {
                return;
            }
            adapterView.setOnItemClickListener(com.facebook.v.r.a.c(aVar, view, adapterView));
            this.i.add(strB);
        }

        private void d(b bVar, View view, com.facebook.v.r.g.a aVar) {
            View viewA = bVar.a();
            if (viewA == null) {
                return;
            }
            String strB = bVar.b();
            View.OnTouchListener onTouchListenerG = com.facebook.v.r.g.f.g(viewA);
            boolean z = (onTouchListenerG instanceof d.a) && ((d.a) onTouchListenerG).a();
            if (this.i.contains(strB) || z) {
                return;
            }
            viewA.setOnTouchListener(d.a(aVar, view, viewA));
            this.i.add(strB);
        }

        public static List<b> f(com.facebook.v.r.g.a aVar, View view, List<com.facebook.v.r.g.c> list, int i, int i2, String str) {
            String str2 = str + "." + String.valueOf(i2);
            ArrayList arrayList = new ArrayList();
            if (view == null) {
                return arrayList;
            }
            if (i >= list.size()) {
                arrayList.add(new b(view, str2));
            } else {
                com.facebook.v.r.g.c cVar = list.get(i);
                if (cVar.f4140a.equals("..")) {
                    ViewParent parent = view.getParent();
                    if (parent instanceof ViewGroup) {
                        List<View> listG = g((ViewGroup) parent);
                        int size = listG.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            arrayList.addAll(f(aVar, listG.get(i3), list, i + 1, i3, str2));
                        }
                    }
                    return arrayList;
                }
                if (cVar.f4140a.equals(".")) {
                    arrayList.add(new b(view, str2));
                    return arrayList;
                }
                if (!h(view, cVar, i2)) {
                    return arrayList;
                }
                if (i == list.size() - 1) {
                    arrayList.add(new b(view, str2));
                }
            }
            if (view instanceof ViewGroup) {
                List<View> listG2 = g((ViewGroup) view);
                int size2 = listG2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    arrayList.addAll(f(aVar, listG2.get(i4), list, i + 1, i4, str2));
                }
            }
            return arrayList;
        }

        private static List<View> g(ViewGroup viewGroup) {
            ArrayList arrayList = new ArrayList();
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    arrayList.add(childAt);
                }
            }
            return arrayList;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
        
            if (r5.getClass().getSimpleName().equals(r7[r7.length - 1]) == false) goto L14;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static boolean h(android.view.View r5, com.facebook.v.r.g.c r6, int r7) {
            /*
                Method dump skipped, instruction units count: 265
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.v.r.c.ViewTreeObserverOnGlobalLayoutListenerC0153c.h(android.view.View, com.facebook.v.r.g.c, int):boolean");
        }

        private void i() {
            if (this.g == null || this.f4117f.get() == null) {
                return;
            }
            for (int i = 0; i < this.g.size(); i++) {
                e(this.g.get(i), this.f4117f.get());
            }
        }

        public void e(com.facebook.v.r.g.a aVar, View view) {
            if (aVar == null || view == null) {
                return;
            }
            if (TextUtils.isEmpty(aVar.a()) || aVar.a().equals(this.j)) {
                List<com.facebook.v.r.g.c> listE = aVar.e();
                if (listE.size() > 25) {
                    return;
                }
                Iterator<b> it = f(aVar, view, listE, 0, -1, this.j).iterator();
                while (it.hasNext()) {
                    a(it.next(), view, aVar);
                }
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            i();
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            i();
        }

        @Override // java.lang.Runnable
        public void run() {
            View view;
            l lVarJ = m.j(h.f());
            if (lVarJ == null || !lVarJ.b()) {
                return;
            }
            List<com.facebook.v.r.g.a> listF = com.facebook.v.r.g.a.f(lVarJ.d());
            this.g = listF;
            if (listF == null || (view = this.f4117f.get()) == null) {
                return;
            }
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnGlobalLayoutListener(this);
                viewTreeObserver.addOnScrollChangedListener(this);
            }
            i();
        }
    }

    private c() {
    }

    public static synchronized c e() {
        if (g == null) {
            g = new c();
        }
        return g;
    }

    public static Bundle f(com.facebook.v.r.g.a aVar, View view, View view2) {
        List<com.facebook.v.r.g.b> listD;
        Bundle bundle = new Bundle();
        if (aVar != null && (listD = aVar.d()) != null) {
            for (com.facebook.v.r.g.b bVar : listD) {
                String str = bVar.f4137b;
                if (str != null && str.length() > 0) {
                    bundle.putString(bVar.f4136a, bVar.f4137b);
                } else if (bVar.f4138c.size() > 0) {
                    for (b bVar2 : bVar.f4139d.equals("relative") ? ViewTreeObserverOnGlobalLayoutListenerC0153c.f(aVar, view2, bVar.f4138c, 0, -1, view2.getClass().getSimpleName()) : ViewTreeObserverOnGlobalLayoutListenerC0153c.f(aVar, view, bVar.f4138c, 0, -1, view.getClass().getSimpleName())) {
                        if (bVar2.a() != null) {
                            String strJ = com.facebook.v.r.g.f.j(bVar2.a());
                            if (strJ.length() > 0) {
                                bundle.putString(bVar.f4136a, strJ);
                                break;
                            }
                        }
                    }
                }
            }
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        for (Activity activity : this.f4110b) {
            if (activity != null) {
                this.f4111c.add(new ViewTreeObserverOnGlobalLayoutListenerC0153c(activity.getWindow().getDecorView().getRootView(), this.f4109a, this.f4112d, activity.getClass().getSimpleName()));
            }
        }
    }

    private void i() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            g();
        } else {
            this.f4109a.post(new a());
        }
    }

    public void c(Activity activity) {
        if (p.b()) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            throw new FacebookException("Can't add activity to CodelessMatcher on non-UI thread");
        }
        this.f4110b.add(activity);
        this.f4112d.clear();
        if (this.f4113e.containsKey(Integer.valueOf(activity.hashCode()))) {
            this.f4112d = this.f4113e.get(Integer.valueOf(activity.hashCode()));
        }
        i();
    }

    public void d(Activity activity) {
        this.f4113e.remove(Integer.valueOf(activity.hashCode()));
    }

    public void h(Activity activity) {
        if (p.b()) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            throw new FacebookException("Can't remove activity from CodelessMatcher on non-UI thread");
        }
        this.f4110b.remove(activity);
        this.f4111c.clear();
        this.f4113e.put(Integer.valueOf(activity.hashCode()), (HashSet) this.f4112d.clone());
        this.f4112d.clear();
    }
}
