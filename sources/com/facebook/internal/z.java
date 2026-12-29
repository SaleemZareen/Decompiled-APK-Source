package com.facebook.internal;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.facebook.AccessToken;
import com.facebook.FacebookDialogException;
import com.facebook.FacebookException;
import com.facebook.FacebookGraphResponseException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.GraphRequest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: WebDialog.java */
/* JADX INFO: loaded from: classes.dex */
public class z extends Dialog {
    private static final int r = com.facebook.common.f.f3742a;
    private static volatile int s;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f3881f;
    private String g;
    private g h;
    private WebView i;
    private ProgressDialog j;
    private ImageView k;
    private FrameLayout l;
    private h m;
    private boolean n;
    private boolean o;
    private boolean p;
    private WindowManager.LayoutParams q;

    /* JADX INFO: compiled from: WebDialog.java */
    class a implements DialogInterface.OnCancelListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            z.this.cancel();
        }
    }

    /* JADX INFO: compiled from: WebDialog.java */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z.this.cancel();
        }
    }

    /* JADX INFO: compiled from: WebDialog.java */
    class c extends WebView {
        c(z zVar, Context context) {
            super(context);
        }

        @Override // android.webkit.WebView, android.view.View
        public void onWindowFocusChanged(boolean z) {
            try {
                super.onWindowFocusChanged(z);
            } catch (NullPointerException unused) {
            }
        }
    }

    /* JADX INFO: compiled from: WebDialog.java */
    class d implements View.OnTouchListener {
        d(z zVar) {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (view.hasFocus()) {
                return false;
            }
            view.requestFocus();
            return false;
        }
    }

    /* JADX INFO: compiled from: WebDialog.java */
    private class f extends WebViewClient {
        private f() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (!z.this.o) {
                z.this.j.dismiss();
            }
            z.this.l.setBackgroundColor(0);
            z.this.i.setVisibility(0);
            z.this.k.setVisibility(0);
            z.this.p = true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            x.T("FacebookSDK.WebDialog", "Webview loading URL: " + str);
            super.onPageStarted(webView, str, bitmap);
            if (z.this.o) {
                return;
            }
            z.this.j.show();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            z.this.t(new FacebookDialogException(str, i, str2));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            sslErrorHandler.cancel();
            z.this.t(new FacebookDialogException(null, -11, null));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            int i;
            x.T("FacebookSDK.WebDialog", "Redirect URL: " + str);
            if (!str.startsWith(z.this.g)) {
                if (str.startsWith("fbconnect://cancel")) {
                    z.this.cancel();
                    return true;
                }
                if (str.contains("touch")) {
                    return false;
                }
                try {
                    z.this.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    return true;
                } catch (ActivityNotFoundException unused) {
                    return false;
                }
            }
            Bundle bundleR = z.this.r(str);
            String string = bundleR.getString("error");
            if (string == null) {
                string = bundleR.getString("error_type");
            }
            String string2 = bundleR.getString("error_msg");
            if (string2 == null) {
                string2 = bundleR.getString("error_message");
            }
            if (string2 == null) {
                string2 = bundleR.getString("error_description");
            }
            String string3 = bundleR.getString("error_code");
            if (x.O(string3)) {
                i = -1;
            } else {
                try {
                    i = Integer.parseInt(string3);
                } catch (NumberFormatException unused2) {
                    i = -1;
                }
            }
            if (x.O(string) && x.O(string2) && i == -1) {
                z.this.u(bundleR);
            } else if ((string == null || !(string.equals("access_denied") || string.equals("OAuthAccessDeniedException"))) && i != 4201) {
                z.this.t(new FacebookServiceException(new FacebookRequestError(i, string, string2), string2));
            } else {
                z.this.cancel();
            }
            return true;
        }

        /* synthetic */ f(z zVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: WebDialog.java */
    public interface g {
        void a(Bundle bundle, FacebookException facebookException);
    }

    /* JADX INFO: compiled from: WebDialog.java */
    private class h extends AsyncTask<Void, Void, String[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bundle f3892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Exception[] f3893c;

        /* JADX INFO: compiled from: WebDialog.java */
        class a implements GraphRequest.f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String[] f3895a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f3896b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ CountDownLatch f3897c;

            a(String[] strArr, int i, CountDownLatch countDownLatch) {
                this.f3895a = strArr;
                this.f3896b = i;
                this.f3897c = countDownLatch;
            }

            @Override // com.facebook.GraphRequest.f
            public void b(com.facebook.k kVar) {
                try {
                    FacebookRequestError facebookRequestErrorG = kVar.g();
                    String str = "Error staging photo.";
                    if (facebookRequestErrorG != null) {
                        String strD = facebookRequestErrorG.d();
                        if (strD != null) {
                            str = strD;
                        }
                        throw new FacebookGraphResponseException(kVar, str);
                    }
                    JSONObject jSONObjectH = kVar.h();
                    if (jSONObjectH == null) {
                        throw new FacebookException("Error staging photo.");
                    }
                    String strOptString = jSONObjectH.optString("uri");
                    if (strOptString == null) {
                        throw new FacebookException("Error staging photo.");
                    }
                    this.f3895a[this.f3896b] = strOptString;
                    this.f3897c.countDown();
                } catch (Exception e2) {
                    h.this.f3893c[this.f3896b] = e2;
                }
            }
        }

        h(String str, Bundle bundle) {
            this.f3891a = str;
            this.f3892b = bundle;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String[] doInBackground(Void... voidArr) {
            String[] stringArray = this.f3892b.getStringArray("media");
            String[] strArr = new String[stringArray.length];
            this.f3893c = new Exception[stringArray.length];
            CountDownLatch countDownLatch = new CountDownLatch(stringArray.length);
            ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
            AccessToken accessTokenG = AccessToken.g();
            for (int i = 0; i < stringArray.length; i++) {
                try {
                    if (isCancelled()) {
                        Iterator it = concurrentLinkedQueue.iterator();
                        while (it.hasNext()) {
                            ((AsyncTask) it.next()).cancel(true);
                        }
                        return null;
                    }
                    Uri uri = Uri.parse(stringArray[i]);
                    if (x.Q(uri)) {
                        strArr[i] = uri.toString();
                        countDownLatch.countDown();
                    } else {
                        concurrentLinkedQueue.add(com.facebook.share.internal.b.b(accessTokenG, uri, new a(strArr, i, countDownLatch)).i());
                    }
                } catch (Exception unused) {
                    Iterator it2 = concurrentLinkedQueue.iterator();
                    while (it2.hasNext()) {
                        ((AsyncTask) it2.next()).cancel(true);
                    }
                    return null;
                }
            }
            countDownLatch.await();
            return strArr;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String[] strArr) {
            z.this.j.dismiss();
            for (Exception exc : this.f3893c) {
                if (exc != null) {
                    z.this.t(exc);
                    return;
                }
            }
            if (strArr == null) {
                z.this.t(new FacebookException("Failed to stage photos for web dialog"));
                return;
            }
            List listAsList = Arrays.asList(strArr);
            if (listAsList.contains(null)) {
                z.this.t(new FacebookException("Failed to stage photos for web dialog"));
                return;
            }
            x.Z(this.f3892b, "media", new JSONArray((Collection) listAsList));
            z.this.f3881f = x.e(v.b(), com.facebook.h.o() + "/dialog/" + this.f3891a, this.f3892b).toString();
            z.this.x((z.this.k.getDrawable().getIntrinsicWidth() / 2) + 1);
        }
    }

    protected z(Context context, String str) {
        this(context, str, l());
    }

    private void j() {
        ImageView imageView = new ImageView(getContext());
        this.k = imageView;
        imageView.setOnClickListener(new b());
        this.k.setImageDrawable(getContext().getResources().getDrawable(com.facebook.common.b.f3725b));
        this.k.setVisibility(4);
    }

    private int k(int i, float f2, int i2, int i3) {
        int i4 = (int) (i / f2);
        double d2 = 0.5d;
        if (i4 <= i2) {
            d2 = 1.0d;
        } else if (i4 < i3) {
            double d3 = i3 - i4;
            double d4 = i3 - i2;
            Double.isNaN(d3);
            Double.isNaN(d4);
            d2 = 0.5d + ((d3 / d4) * 0.5d);
        }
        double d5 = i;
        Double.isNaN(d5);
        return (int) (d5 * d2);
    }

    public static int l() {
        y.k();
        return s;
    }

    protected static void n(Context context) {
        if (context == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || applicationInfo.metaData == null || s != 0) {
                return;
            }
            y(applicationInfo.metaData.getInt("com.facebook.sdk.WebDialogTheme"));
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static z q(Context context, String str, Bundle bundle, int i, g gVar) {
        n(context);
        return new z(context, str, bundle, i, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetJavaScriptEnabled"})
    public void x(int i) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        c cVar = new c(this, getContext());
        this.i = cVar;
        cVar.setVerticalScrollBarEnabled(false);
        this.i.setHorizontalScrollBarEnabled(false);
        this.i.setWebViewClient(new f(this, null));
        this.i.getSettings().setJavaScriptEnabled(true);
        this.i.loadUrl(this.f3881f);
        this.i.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.i.setVisibility(4);
        this.i.getSettings().setSavePassword(false);
        this.i.getSettings().setSaveFormData(false);
        this.i.setFocusable(true);
        this.i.setFocusableInTouchMode(true);
        this.i.setOnTouchListener(new d(this));
        linearLayout.setPadding(i, i, i, i);
        linearLayout.addView(this.i);
        linearLayout.setBackgroundColor(-872415232);
        this.l.addView(linearLayout);
    }

    public static void y(int i) {
        if (i == 0) {
            i = r;
        }
        s = i;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.h == null || this.n) {
            return;
        }
        t(new FacebookOperationCanceledException());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ProgressDialog progressDialog;
        WebView webView = this.i;
        if (webView != null) {
            webView.stopLoading();
        }
        if (!this.o && (progressDialog = this.j) != null && progressDialog.isShowing()) {
            this.j.dismiss();
        }
        super.dismiss();
    }

    protected WebView m() {
        return this.i;
    }

    protected boolean o() {
        return this.n;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        WindowManager.LayoutParams layoutParams;
        this.o = false;
        if (x.X(getContext()) && (layoutParams = this.q) != null && layoutParams.token == null) {
            layoutParams.token = getOwnerActivity().getWindow().getAttributes().token;
            x.T("FacebookSDK.WebDialog", "Set token on onAttachedToWindow(): " + this.q.token);
        }
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ProgressDialog progressDialog = new ProgressDialog(getContext());
        this.j = progressDialog;
        progressDialog.requestWindowFeature(1);
        this.j.setMessage(getContext().getString(com.facebook.common.e.f3739d));
        this.j.setCanceledOnTouchOutside(false);
        this.j.setOnCancelListener(new a());
        requestWindowFeature(1);
        this.l = new FrameLayout(getContext());
        s();
        getWindow().setGravity(17);
        getWindow().setSoftInputMode(16);
        j();
        if (this.f3881f != null) {
            x((this.k.getDrawable().getIntrinsicWidth() / 2) + 1);
        }
        this.l.addView(this.k, new ViewGroup.LayoutParams(-2, -2));
        setContentView(this.l);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.o = true;
        super.onDetachedFromWindow();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            cancel();
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        h hVar = this.m;
        if (hVar == null || hVar.getStatus() != AsyncTask.Status.PENDING) {
            s();
        } else {
            this.m.execute(new Void[0]);
            this.j.show();
        }
    }

    @Override // android.app.Dialog
    protected void onStop() {
        h hVar = this.m;
        if (hVar != null) {
            hVar.cancel(true);
            this.j.dismiss();
        }
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        if (layoutParams.token == null) {
            this.q = layoutParams;
        }
        super.onWindowAttributesChanged(layoutParams);
    }

    protected boolean p() {
        return this.p;
    }

    protected Bundle r(String str) {
        Uri uri = Uri.parse(str);
        Bundle bundleY = x.Y(uri.getQuery());
        bundleY.putAll(x.Y(uri.getFragment()));
        return bundleY;
    }

    public void s() {
        Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        int i3 = i < i2 ? i : i2;
        if (i < i2) {
            i = i2;
        }
        getWindow().setLayout(Math.min(k(i3, displayMetrics.density, 480, 800), displayMetrics.widthPixels), Math.min(k(i, displayMetrics.density, 800, 1280), displayMetrics.heightPixels));
    }

    protected void t(Throwable th) {
        if (this.h == null || this.n) {
            return;
        }
        this.n = true;
        this.h.a(null, th instanceof FacebookException ? (FacebookException) th : new FacebookException(th));
        dismiss();
    }

    protected void u(Bundle bundle) {
        g gVar = this.h;
        if (gVar == null || this.n) {
            return;
        }
        this.n = true;
        gVar.a(bundle, null);
        dismiss();
    }

    protected void v(String str) {
        this.g = str;
    }

    public void w(g gVar) {
        this.h = gVar;
    }

    private z(Context context, String str, int i) {
        super(context, i == 0 ? l() : i);
        this.g = "fbconnect://success";
        this.n = false;
        this.o = false;
        this.p = false;
        this.f3881f = str;
    }

    /* JADX INFO: compiled from: WebDialog.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f3884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3885b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f3886c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f3887d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private g f3888e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Bundle f3889f;
        private AccessToken g;

        public e(Context context, String str, Bundle bundle) {
            this.g = AccessToken.g();
            if (!AccessToken.s()) {
                String strY = x.y(context);
                if (strY == null) {
                    throw new FacebookException("Attempted to create a builder without a valid access token or a valid default Application ID.");
                }
                this.f3885b = strY;
            }
            b(context, str, bundle);
        }

        private void b(Context context, String str, Bundle bundle) {
            this.f3884a = context;
            this.f3886c = str;
            if (bundle != null) {
                this.f3889f = bundle;
            } else {
                this.f3889f = new Bundle();
            }
        }

        public z a() {
            AccessToken accessToken = this.g;
            if (accessToken != null) {
                this.f3889f.putString("app_id", accessToken.f());
                this.f3889f.putString("access_token", this.g.q());
            } else {
                this.f3889f.putString("app_id", this.f3885b);
            }
            return z.q(this.f3884a, this.f3886c, this.f3889f, this.f3887d, this.f3888e);
        }

        public String c() {
            return this.f3885b;
        }

        public Context d() {
            return this.f3884a;
        }

        public g e() {
            return this.f3888e;
        }

        public Bundle f() {
            return this.f3889f;
        }

        public int g() {
            return this.f3887d;
        }

        public e h(g gVar) {
            this.f3888e = gVar;
            return this;
        }

        public e(Context context, String str, String str2, Bundle bundle) {
            str = str == null ? x.y(context) : str;
            y.j(str, "applicationId");
            this.f3885b = str;
            b(context, str2, bundle);
        }
    }

    private z(Context context, String str, Bundle bundle, int i, g gVar) {
        super(context, i == 0 ? l() : i);
        this.g = "fbconnect://success";
        this.n = false;
        this.o = false;
        this.p = false;
        bundle = bundle == null ? new Bundle() : bundle;
        String str2 = x.K(context) ? "fbconnect://chrome_os_success" : "fbconnect://success";
        this.g = str2;
        bundle.putString("redirect_uri", str2);
        bundle.putString("display", "touch");
        bundle.putString("client_id", com.facebook.h.f());
        bundle.putString("sdk", String.format(Locale.ROOT, "android-%s", com.facebook.h.r()));
        this.h = gVar;
        if (str.equals("share") && bundle.containsKey("media")) {
            this.m = new h(str, bundle);
            return;
        }
        this.f3881f = x.e(v.b(), com.facebook.h.o() + "/dialog/" + str, bundle).toString();
    }
}
