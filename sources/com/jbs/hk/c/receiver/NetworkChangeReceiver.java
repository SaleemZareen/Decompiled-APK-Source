package com.jbs.hk.c.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.jbs.hk.c.app.MyApplication;

/* JADX INFO: loaded from: classes2.dex */
public class NetworkChangeReceiver extends BroadcastReceiver {
    private boolean a(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (NullPointerException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            if (a(context)) {
                MyApplication.k.l(Boolean.TRUE);
                Log.e("keshav", "Online Connect Intenet ");
            } else {
                MyApplication.k.l(Boolean.FALSE);
                Log.e("keshav", "Conectivity Failure !!! ");
            }
        } catch (NullPointerException e2) {
            e2.printStackTrace();
        }
    }
}
