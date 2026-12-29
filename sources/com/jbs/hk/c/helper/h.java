package com.jbs.hk.c.helper;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: InternetConnection.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: compiled from: InternetConnection.java */
    class a implements Callable<InetAddress> {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InetAddress call() {
            try {
                return InetAddress.getByName("google.com");
            } catch (UnknownHostException unused) {
                return null;
            }
        }
    }

    public static boolean a(int i) {
        InetAddress inetAddress;
        InetAddress inetAddress2 = null;
        try {
            Future futureSubmit = Executors.newSingleThreadExecutor().submit(new a());
            inetAddress = (InetAddress) futureSubmit.get(i, TimeUnit.MILLISECONDS);
            try {
                futureSubmit.cancel(true);
            } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                inetAddress2 = inetAddress;
                inetAddress = inetAddress2;
            }
        } catch (InterruptedException | ExecutionException | TimeoutException unused2) {
        }
        return (inetAddress == null || inetAddress.equals(BuildConfig.FLAVOR)) ? false : true;
    }
}
