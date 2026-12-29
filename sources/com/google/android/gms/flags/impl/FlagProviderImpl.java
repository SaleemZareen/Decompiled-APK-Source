package com.google.android.gms.flags.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.common.util.DynamiteApi;

/* JADX INFO: loaded from: classes.dex */
@DynamiteApi
public class FlagProviderImpl extends b.d.a.c.c.f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5229f = false;
    private SharedPreferences g;

    @Override // b.d.a.c.c.e
    public boolean getBooleanFlagValue(String str, boolean z, int i) {
        return !this.f5229f ? z : b.a(this.g, str, Boolean.valueOf(z)).booleanValue();
    }

    @Override // b.d.a.c.c.e
    public int getIntFlagValue(String str, int i, int i2) {
        return !this.f5229f ? i : d.a(this.g, str, Integer.valueOf(i)).intValue();
    }

    @Override // b.d.a.c.c.e
    public long getLongFlagValue(String str, long j, int i) {
        return !this.f5229f ? j : f.a(this.g, str, Long.valueOf(j)).longValue();
    }

    @Override // b.d.a.c.c.e
    public String getStringFlagValue(String str, String str2, int i) {
        return !this.f5229f ? str2 : h.a(this.g, str, str2);
    }

    @Override // b.d.a.c.c.e
    public void init(com.google.android.gms.dynamic.b bVar) {
        Context context = (Context) com.google.android.gms.dynamic.d.z2(bVar);
        if (this.f5229f) {
            return;
        }
        try {
            this.g = j.a(context.createPackageContext("com.google.android.gms", 0));
            this.f5229f = true;
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Exception e2) {
            String strValueOf = String.valueOf(e2.getMessage());
            Log.w("FlagProviderImpl", strValueOf.length() != 0 ? "Could not retrieve sdk flags, continuing with defaults: ".concat(strValueOf) : new String("Could not retrieve sdk flags, continuing with defaults: "));
        }
    }
}
