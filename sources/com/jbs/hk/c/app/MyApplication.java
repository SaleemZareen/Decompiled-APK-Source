package com.jbs.hk.c.app;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.StrictMode;
import androidx.lifecycle.p;
import com.android.volley.i;
import com.android.volley.j;
import com.google.firebase.remoteconfig.e;
import com.google.gson.f;
import com.jbs.hk.c.R;
import com.jbs.hk.c.i.q;
import com.jbs.hk.c.k.n;
import com.orm.SugarApp;
import com.orm.SugarDb;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Calendar;
import java.util.HashMap;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public class MyApplication extends SugarApp {
    private static MyApplication i;
    private static Context j;
    public static p<Boolean> k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private j f10111f;
    private com.jbs.hk.c.components.custom_fonts.a g;
    public static final String h = MyApplication.class.getSimpleName();
    public static SugarDb l = null;

    class a extends com.android.volley.o.j {
        a() {
        }

        @Override // com.android.volley.o.j
        protected HttpURLConnection g(URL url) throws IOException {
            try {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) super.g(url);
                httpsURLConnection.setSSLSocketFactory(MyApplication.this.l(MyApplication.i));
                httpsURLConnection.setHostnameVerifier(MyApplication.this.i());
                return httpsURLConnection;
            } catch (Exception e2) {
                e2.printStackTrace();
                return super.g(url);
            }
        }
    }

    class b implements HostnameVerifier {
        b(MyApplication myApplication) {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify("services.hysabkytab.app", sSLSession);
        }
    }

    class c implements X509TrustManager {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ X509TrustManager f10113a;

        c(MyApplication myApplication, X509TrustManager x509TrustManager) {
            this.f10113a = x509TrustManager;
        }

        /* JADX WARN: Code duplicated, block: B:6:0x000c A[Catch: CertificateException -> 0x0011, TRY_LEAVE, TryCatch #0 {CertificateException -> 0x0011, blocks: (B:3:0x0002, B:5:0x0005, B:6:0x000c), top: B:10:0x0002 }] */
        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
            if (x509CertificateArr != null) {
                try {
                    if (x509CertificateArr.length > 0) {
                        x509CertificateArr[0].checkValidity();
                    } else {
                        this.f10113a.checkClientTrusted(x509CertificateArr, str);
                    }
                } catch (CertificateException unused) {
                }
            } else {
                this.f10113a.checkClientTrusted(x509CertificateArr, str);
            }
        }

        /* JADX WARN: Code duplicated, block: B:6:0x000c A[Catch: CertificateException -> 0x0011, TRY_LEAVE, TryCatch #0 {CertificateException -> 0x0011, blocks: (B:3:0x0002, B:5:0x0005, B:6:0x000c), top: B:10:0x0002 }] */
        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
            if (x509CertificateArr != null) {
                try {
                    if (x509CertificateArr.length > 0) {
                        x509CertificateArr[0].checkValidity();
                    } else {
                        this.f10113a.checkServerTrusted(x509CertificateArr, str);
                    }
                } catch (CertificateException unused) {
                }
            } else {
                this.f10113a.checkServerTrusted(x509CertificateArr, str);
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return this.f10113a.getAcceptedIssuers();
        }
    }

    private void f() {
    }

    private void g() {
        if (Build.VERSION.SDK_INT >= 26) {
            ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel("backupRecordsId", "backupRecordChannelName", 3));
        }
    }

    public static Context h() {
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HostnameVerifier i() {
        return new b(this);
    }

    public static synchronized MyApplication j() {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SSLSocketFactory l(Context context) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, CertificateException, KeyStoreException, KeyManagementException {
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.cert);
        Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(inputStreamOpenRawResource);
        inputStreamOpenRawResource.close();
        KeyStore keyStore = KeyStore.getInstance("BKS");
        keyStore.load(null, null);
        keyStore.setCertificateEntry("ca", certificateGenerateCertificate);
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init(keyStore);
        TrustManager[] trustManagerArrO = o(trustManagerFactory.getTrustManagers());
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, trustManagerArrO, null);
        return sSLContext.getSocketFactory();
    }

    public static SugarDb m() {
        SugarDb sugarDb = l;
        return sugarDb == null ? new SugarDb(h()) : sugarDb;
    }

    private TrustManager[] o(TrustManager[] trustManagerArr) {
        return new TrustManager[]{new c(this, (X509TrustManager) trustManagerArr[0])};
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        a.r.a.l(this);
    }

    public <T> void d(i<T> iVar) {
        iVar.setTag(h);
        k().a(iVar);
    }

    protected boolean e() {
        return true;
    }

    public j k() {
        if (this.f10111f == null) {
            this.f10111f = com.android.volley.o.p.c(getApplicationContext(), new a());
        }
        return this.f10111f;
    }

    public Typeface n(int i2) {
        if (this.g == null) {
            this.g = new com.jbs.hk.c.components.custom_fonts.a(this);
        }
        if (i2 == 1) {
            return this.g.c();
        }
        if (i2 == 2) {
            return this.g.a();
        }
        if (i2 != 3) {
            return i2 != 4 ? this.g.c() : this.g.b();
        }
        return this.g.d();
    }

    @Override // com.orm.SugarApp, android.app.Application
    public void onCreate() {
        if (e()) {
            super.onCreate();
        }
        j = getApplicationContext();
        i = this;
        k = new p<>();
        e.g();
        g();
        f();
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder().build());
        HashMap map = new HashMap();
        map.put("force_update_required", Boolean.FALSE);
        map.put("force_update_current_version", "1.0.0");
        map.put("force_update_store_url", "https://play.google.com/store/apps/details?id=com.jbs.hk.c");
        com.jbs.hk.c.helper.i iVar = new com.jbs.hk.c.helper.i(getApplicationContext());
        if (iVar.M() != null) {
            q qVar = (q) new f().i(iVar.M(), q.class);
            if (n.k0(n.d(Calendar.getInstance().get(5) + "/" + (Calendar.getInstance().get(2) + 1) + "/" + Calendar.getInstance().get(1)), n.d(qVar.e()), n.d(qVar.d()))) {
                return;
            }
            iVar.Q0(null, "MyApp");
        }
    }

    @Override // com.orm.SugarApp, android.app.Application
    public void onTerminate() {
        if (e()) {
            super.onTerminate();
        }
    }
}
