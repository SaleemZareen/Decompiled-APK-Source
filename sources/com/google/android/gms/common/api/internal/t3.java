package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class t3 extends Fragment implements i {
    private static final WeakHashMap i = new WeakHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f4925f = Collections.synchronizedMap(new a.e.a());
    private int g = 0;
    private Bundle h;

    public static t3 C(androidx.fragment.app.c cVar) {
        t3 t3Var;
        WeakHashMap weakHashMap = i;
        WeakReference weakReference = (WeakReference) weakHashMap.get(cVar);
        if (weakReference != null && (t3Var = (t3) weakReference.get()) != null) {
            return t3Var;
        }
        try {
            t3 t3Var2 = (t3) cVar.getSupportFragmentManager().Z("SupportLifecycleFragmentImpl");
            if (t3Var2 == null || t3Var2.isRemoving()) {
                t3Var2 = new t3();
                androidx.fragment.app.s sVarJ = cVar.getSupportFragmentManager().j();
                sVarJ.f(t3Var2, "SupportLifecycleFragmentImpl");
                sVarJ.k();
            }
            weakHashMap.put(cVar, new WeakReference(t3Var2));
            return t3Var2;
        } catch (ClassCastException e2) {
            throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = this.f4925f.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).a(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.internal.i
    public final void e(String str, LifecycleCallback lifecycleCallback) {
        if (this.f4925f.containsKey(str)) {
            throw new IllegalArgumentException("LifecycleCallback with tag " + str + " already added to this fragment.");
        }
        this.f4925f.put(str, lifecycleCallback);
        if (this.g > 0) {
            new b.d.a.c.d.f.i(Looper.getMainLooper()).post(new s3(this, lifecycleCallback, str));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        Iterator it = this.f4925f.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).e(i2, i3, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.g = 1;
        this.h = bundle;
        for (Map.Entry entry : this.f4925f.entrySet()) {
            ((LifecycleCallback) entry.getValue()).f(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.g = 5;
        Iterator it = this.f4925f.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).g();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.g = 3;
        Iterator it = this.f4925f.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).h();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.f4925f.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((LifecycleCallback) entry.getValue()).i(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.g = 2;
        Iterator it = this.f4925f.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).j();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.g = 4;
        Iterator it = this.f4925f.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).k();
        }
    }

    @Override // com.google.android.gms.common.api.internal.i
    public final <T extends LifecycleCallback> T t(String str, Class<T> cls) {
        return cls.cast(this.f4925f.get(str));
    }

    @Override // com.google.android.gms.common.api.internal.i
    public final /* synthetic */ Activity w() {
        return getActivity();
    }
}
