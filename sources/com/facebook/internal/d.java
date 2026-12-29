package com.facebook.internal;

import android.content.Intent;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: CallbackManagerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements com.facebook.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<Integer, a> f3794b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<Integer, a> f3795a = new HashMap();

    /* JADX INFO: compiled from: CallbackManagerImpl.java */
    public interface a {
        boolean a(int i, Intent intent);
    }

    /* JADX INFO: compiled from: CallbackManagerImpl.java */
    public enum b {
        Login(0),
        Share(1),
        Message(2),
        Like(3),
        GameRequest(4),
        AppGroupCreate(5),
        AppGroupJoin(6),
        AppInvite(7),
        DeviceShare(8);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f3796f;

        b(int i) {
            this.f3796f = i;
        }

        public int a() {
            return com.facebook.h.j() + this.f3796f;
        }
    }

    private static synchronized a b(Integer num) {
        return f3794b.get(num);
    }

    public static synchronized void d(int i, a aVar) {
        y.i(aVar, "callback");
        if (f3794b.containsKey(Integer.valueOf(i))) {
            return;
        }
        f3794b.put(Integer.valueOf(i), aVar);
    }

    private static boolean e(int i, int i2, Intent intent) {
        a aVarB = b(Integer.valueOf(i));
        if (aVarB != null) {
            return aVarB.a(i2, intent);
        }
        return false;
    }

    @Override // com.facebook.e
    public boolean a(int i, int i2, Intent intent) {
        a aVar = this.f3795a.get(Integer.valueOf(i));
        return aVar != null ? aVar.a(i2, intent) : e(i, i2, intent);
    }

    public void c(int i, a aVar) {
        y.i(aVar, "callback");
        this.f3795a.put(Integer.valueOf(i), aVar);
    }
}
