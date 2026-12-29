package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* JADX INFO: compiled from: SavedStateViewModelFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class v extends x.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Class<?>[] f1760f = {Application.class, u.class};
    private static final Class<?>[] g = {u.class};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Application f1761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x.a f1762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bundle f1763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f1764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SavedStateRegistry f1765e;

    @SuppressLint({"LambdaLast"})
    public v(Application application, androidx.savedstate.b bVar, Bundle bundle) {
        this.f1765e = bVar.getSavedStateRegistry();
        this.f1764d = bVar.getLifecycle();
        this.f1763c = bundle;
        this.f1761a = application;
        this.f1762b = x.a.b(application);
    }

    private static <T> Constructor<T> c(Class<T> cls, Class<?>[] clsArr) {
        for (Object obj : cls.getConstructors()) {
            Constructor<T> constructor = (Constructor<T>) obj;
            if (Arrays.equals(clsArr, constructor.getParameterTypes())) {
                return constructor;
            }
        }
        return null;
    }

    @Override // androidx.lifecycle.x.e
    void a(w wVar) {
        SavedStateHandleController.h(wVar, this.f1765e, this.f1764d);
    }

    @Override // androidx.lifecycle.x.c
    public <T extends w> T b(String str, Class<T> cls) {
        boolean zIsAssignableFrom = a.class.isAssignableFrom(cls);
        Constructor constructorC = zIsAssignableFrom ? c(cls, f1760f) : c(cls, g);
        if (constructorC == null) {
            return (T) this.f1762b.create(cls);
        }
        SavedStateHandleController savedStateHandleControllerJ = SavedStateHandleController.j(this.f1765e, this.f1764d, str, this.f1763c);
        try {
            T t = zIsAssignableFrom ? (T) constructorC.newInstance(this.f1761a, savedStateHandleControllerJ.k()) : (T) constructorC.newInstance(savedStateHandleControllerJ.k());
            t.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", savedStateHandleControllerJ);
            return t;
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Failed to access " + cls, e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e4.getCause());
        }
    }

    @Override // androidx.lifecycle.x.c, androidx.lifecycle.x.b
    public <T extends w> T create(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) b(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
