package com.afollestad.materialdialogs.p;

import a.e.g;
import android.content.Context;
import android.graphics.Typeface;

/* JADX INFO: compiled from: TypefaceHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g<String, Typeface> f3008a = new g<>();

    public static Typeface a(Context context, String str) {
        g<String, Typeface> gVar = f3008a;
        synchronized (gVar) {
            if (gVar.containsKey(str)) {
                return gVar.get(str);
            }
            try {
                Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), String.format("fonts/%s", str));
                gVar.put(str, typefaceCreateFromAsset);
                return typefaceCreateFromAsset;
            } catch (RuntimeException unused) {
                return null;
            }
        }
    }
}
