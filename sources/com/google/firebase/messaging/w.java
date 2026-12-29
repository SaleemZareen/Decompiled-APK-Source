package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f9310a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f9314e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque<String> f9313d = new ArrayDeque<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9315f = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9311b = "topic_operation_queue";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9312c = ",";

    private w(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f9310a = sharedPreferences;
        this.f9314e = executor;
    }

    private boolean b(boolean z) {
        if (!z || this.f9315f) {
            return z;
        }
        i();
        return true;
    }

    static w c(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        w wVar = new w(sharedPreferences, "topic_operation_queue", ",", executor);
        wVar.d();
        return wVar;
    }

    private void d() {
        synchronized (this.f9313d) {
            this.f9313d.clear();
            String string = this.f9310a.getString(this.f9311b, BuildConfig.FLAVOR);
            if (!TextUtils.isEmpty(string) && string.contains(this.f9312c)) {
                String[] strArrSplit = string.split(this.f9312c, -1);
                if (strArrSplit.length == 0) {
                    Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                }
                for (String str : strArrSplit) {
                    if (!TextUtils.isEmpty(str)) {
                        this.f9313d.add(str);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void a() {
        synchronized (this.f9313d) {
            this.f9310a.edit().putString(this.f9311b, g()).commit();
        }
    }

    private void i() {
        this.f9314e.execute(new Runnable(this) { // from class: com.google.firebase.messaging.v

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final w f9309f;

            {
                this.f9309f = this;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f9309f.a();
            }
        });
    }

    public String e() {
        String strPeek;
        synchronized (this.f9313d) {
            strPeek = this.f9313d.peek();
        }
        return strPeek;
    }

    public boolean f(Object obj) {
        boolean zRemove;
        synchronized (this.f9313d) {
            zRemove = this.f9313d.remove(obj);
            b(zRemove);
        }
        return zRemove;
    }

    public String g() {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = this.f9313d.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(this.f9312c);
        }
        return sb.toString();
    }
}
