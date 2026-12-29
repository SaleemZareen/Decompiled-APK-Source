package com.facebook;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.facebook.internal.x;
import java.net.HttpURLConnection;
import java.util.List;

/* JADX INFO: compiled from: GraphRequestAsyncTask.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends AsyncTask<Void, Void, List<k>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f3760d = i.class.getCanonicalName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpURLConnection f3761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f3762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Exception f3763c;

    public i(j jVar) {
        this(null, jVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<k> doInBackground(Void... voidArr) {
        try {
            HttpURLConnection httpURLConnection = this.f3761a;
            return httpURLConnection == null ? this.f3762b.e() : GraphRequest.p(httpURLConnection, this.f3762b);
        } catch (Exception e2) {
            this.f3763c = e2;
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(List<k> list) {
        super.onPostExecute(list);
        Exception exc = this.f3763c;
        if (exc != null) {
            x.T(f3760d, String.format("onPostExecute: exception encountered during request: %s", exc.getMessage()));
        }
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        super.onPreExecute();
        if (h.s()) {
            x.T(f3760d, String.format("execute async task: %s", this));
        }
        if (this.f3762b.q() == null) {
            this.f3762b.B(Thread.currentThread() instanceof HandlerThread ? new Handler() : new Handler(Looper.getMainLooper()));
        }
    }

    public String toString() {
        return "{RequestAsyncTask:  connection: " + this.f3761a + ", requests: " + this.f3762b + "}";
    }

    public i(HttpURLConnection httpURLConnection, j jVar) {
        this.f3762b = jVar;
        this.f3761a = httpURLConnection;
    }
}
