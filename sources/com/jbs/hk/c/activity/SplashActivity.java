package com.jbs.hk.c.activity;

import android.app.ProgressDialog;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.StrictMode;
import android.util.Log;
import android.view.Window;
import androidx.appcompat.app.e;
import c.a.a.b.g;
import com.android.volley.o.k;
import com.facebook.login.f;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.jbs.hk.c.PasscodeActivity;
import com.jbs.hk.c.R;
import com.jbs.hk.c.app.MyApplication;
import com.jbs.hk.c.c.y;
import com.jbs.hk.c.helper.i;
import com.jbs.hk.c.k.n;
import com.jbs.hk.c.l.h;
import java.io.IOException;
import java.util.concurrent.Callable;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class SplashActivity extends e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    i f10094f;
    private Intent g;
    private ProgressDialog h;

    class a implements Runnable {

        /* JADX INFO: renamed from: com.jbs.hk.c.activity.SplashActivity$a$a, reason: collision with other inner class name */
        class C0298a implements y {
            C0298a() {
            }

            @Override // com.jbs.hk.c.c.y
            public void a(String str) {
                Log.d("Expired", str);
                if (str.equalsIgnoreCase("400")) {
                    SplashActivity.this.startActivityForResult(new Intent(SplashActivity.this, (Class<?>) VerifyEmailActivity.class), k.DEFAULT_IMAGE_TIMEOUT_MS);
                } else {
                    SplashActivity.this.startActivityForResult(new Intent(SplashActivity.this, (Class<?>) MainActivity.class), k.DEFAULT_IMAGE_TIMEOUT_MS);
                }
            }

            @Override // com.jbs.hk.c.c.y
            public <T> T[] z(T t) {
                if (SplashActivity.this.f10094f.Z()) {
                    try {
                        SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(com.jbs.hk.c.helper.c.f11013a, null, 0);
                        if (sQLiteDatabaseOpenDatabase.getVersion() == 10 && !SplashActivity.this.f10094f.x().booleanValue()) {
                            SplashActivity splashActivity = SplashActivity.this;
                            splashActivity.h = ProgressDialog.show(splashActivity, BuildConfig.FLAVOR, "Please wait", true);
                            SplashActivity.this.p(sQLiteDatabaseOpenDatabase);
                            SplashActivity.this.f10094f.z0(Boolean.TRUE);
                            SplashActivity.this.h.dismiss();
                        }
                        sQLiteDatabaseOpenDatabase.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                if (SplashActivity.this.f10094f.g().equalsIgnoreCase("true")) {
                    f.e().m();
                    com.google.android.gms.auth.api.signin.a.a(SplashActivity.this, new GoogleSignInOptions.a(GoogleSignInOptions.p).a()).A();
                    n.i(SplashActivity.this.getApplicationContext());
                    SplashActivity.this.f10094f.a();
                    SplashActivity.this.startActivity(new Intent(SplashActivity.this, (Class<?>) GetStartedActivity.class));
                    SplashActivity.this.finish();
                } else if (SplashActivity.this.f10094f.q().booleanValue()) {
                    if (SplashActivity.this.f10094f.G() == null || !SplashActivity.this.f10094f.v().booleanValue()) {
                        Log.d("InsideELse", "checkkk");
                        SplashActivity.this.startActivity(new Intent(SplashActivity.this, (Class<?>) MainActivity.class));
                    } else {
                        SplashActivity.this.g = new Intent(SplashActivity.this, (Class<?>) PasscodeActivity.class);
                        SplashActivity splashActivity2 = SplashActivity.this;
                        splashActivity2.startActivity(splashActivity2.g);
                        SplashActivity.this.o();
                    }
                    SplashActivity.this.finish();
                } else if (SplashActivity.this.f10094f.G() != null && SplashActivity.this.f10094f.v().booleanValue()) {
                    SplashActivity.this.g = new Intent(SplashActivity.this, (Class<?>) PasscodeActivity.class);
                    SplashActivity splashActivity3 = SplashActivity.this;
                    splashActivity3.startActivity(splashActivity3.g);
                    SplashActivity.this.o();
                    SplashActivity.this.finish();
                } else if (SplashActivity.this.f10094f.Z()) {
                    SplashActivity.this.g = new Intent(SplashActivity.this, (Class<?>) SignUpActivity.class);
                    SplashActivity splashActivity4 = SplashActivity.this;
                    splashActivity4.startActivity(splashActivity4.g);
                    SplashActivity.this.finish();
                } else {
                    SplashActivity.this.g = new Intent(SplashActivity.this, (Class<?>) OnBoardActivity.class);
                    SplashActivity splashActivity5 = SplashActivity.this;
                    splashActivity5.startActivity(splashActivity5.g);
                    SplashActivity.this.finish();
                }
                return null;
            }
        }

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!SplashActivity.this.f10094f.l().equalsIgnoreCase(BuildConfig.FLAVOR)) {
                if (!com.jbs.hk.c.k.i.b(SplashActivity.this)) {
                    if (SplashActivity.this.f10094f.g().equalsIgnoreCase("true")) {
                        f.e().m();
                        com.google.android.gms.auth.api.signin.a.a(SplashActivity.this, new GoogleSignInOptions.a(GoogleSignInOptions.p).a()).A();
                        n.i(SplashActivity.this.getApplicationContext());
                        SplashActivity.this.f10094f.a();
                        SplashActivity.this.startActivity(new Intent(SplashActivity.this, (Class<?>) GetStartedActivity.class));
                    } else {
                        SplashActivity.this.startActivity(new Intent(SplashActivity.this, (Class<?>) MainActivity.class));
                    }
                    SplashActivity.this.finish();
                    return;
                }
                if (com.jbs.hk.c.k.i.a(SplashActivity.this)) {
                    h.A(SplashActivity.this.f10094f, new C0298a());
                    return;
                }
                if (SplashActivity.this.f10094f.g().equalsIgnoreCase("true")) {
                    f.e().m();
                    com.google.android.gms.auth.api.signin.a.a(SplashActivity.this, new GoogleSignInOptions.a(GoogleSignInOptions.p).a()).A();
                    n.i(SplashActivity.this.getApplicationContext());
                    SplashActivity.this.f10094f.a();
                    SplashActivity.this.startActivity(new Intent(SplashActivity.this, (Class<?>) GetStartedActivity.class));
                } else {
                    SplashActivity.this.startActivity(new Intent(SplashActivity.this, (Class<?>) MainActivity.class));
                }
                SplashActivity.this.finish();
                return;
            }
            if (SplashActivity.this.f10094f.Z()) {
                try {
                    SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(com.jbs.hk.c.helper.c.f11013a, null, 0);
                    if (sQLiteDatabaseOpenDatabase.getVersion() == 10 && !SplashActivity.this.f10094f.x().booleanValue()) {
                        SplashActivity splashActivity = SplashActivity.this;
                        splashActivity.h = ProgressDialog.show(splashActivity, BuildConfig.FLAVOR, "Please wait", true);
                        SplashActivity.this.p(sQLiteDatabaseOpenDatabase);
                        SplashActivity.this.f10094f.z0(Boolean.TRUE);
                        SplashActivity.this.h.dismiss();
                    }
                    sQLiteDatabaseOpenDatabase.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            if (SplashActivity.this.f10094f.q().booleanValue()) {
                if (SplashActivity.this.f10094f.G() == null || !SplashActivity.this.f10094f.v().booleanValue()) {
                    SplashActivity.this.startActivity(new Intent(SplashActivity.this, (Class<?>) MainActivity.class));
                    SplashActivity.this.finish();
                    return;
                } else {
                    SplashActivity.this.g = new Intent(SplashActivity.this, (Class<?>) PasscodeActivity.class);
                    SplashActivity splashActivity2 = SplashActivity.this;
                    splashActivity2.startActivity(splashActivity2.g);
                    SplashActivity.this.o();
                    SplashActivity.this.finish();
                    return;
                }
            }
            if (SplashActivity.this.f10094f.G() != null && SplashActivity.this.f10094f.v().booleanValue()) {
                SplashActivity.this.g = new Intent(SplashActivity.this, (Class<?>) PasscodeActivity.class);
                SplashActivity splashActivity3 = SplashActivity.this;
                splashActivity3.startActivity(splashActivity3.g);
                SplashActivity.this.o();
                SplashActivity.this.finish();
                return;
            }
            if (SplashActivity.this.f10094f.Z()) {
                SplashActivity.this.g = new Intent(SplashActivity.this, (Class<?>) SignUpActivity.class);
                SplashActivity splashActivity4 = SplashActivity.this;
                splashActivity4.startActivity(splashActivity4.g);
                SplashActivity.this.finish();
                return;
            }
            SplashActivity.this.g = new Intent(SplashActivity.this, (Class<?>) OnBoardActivity.class);
            SplashActivity splashActivity5 = SplashActivity.this;
            splashActivity5.startActivity(splashActivity5.g);
            SplashActivity.this.finish();
        }
    }

    class b implements g<Integer> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ProgressDialog f10097f;

        b(ProgressDialog progressDialog) {
            this.f10097f = progressDialog;
        }

        @Override // c.a.a.b.g
        public void a() {
        }

        @Override // c.a.a.b.g
        public void b(c.a.a.c.c cVar) {
        }

        @Override // c.a.a.b.g
        public void c(Throwable th) {
        }

        @Override // c.a.a.b.g
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(Integer num) {
            this.f10097f.dismiss();
            if (SplashActivity.this.f10094f.q().booleanValue()) {
                if (SplashActivity.this.f10094f.G() == null || !SplashActivity.this.f10094f.v().booleanValue()) {
                    SplashActivity.this.startActivity(new Intent(SplashActivity.this, (Class<?>) MainActivity.class));
                    SplashActivity.this.finish();
                    return;
                } else {
                    SplashActivity.this.g = new Intent(SplashActivity.this, (Class<?>) PasscodeActivity.class);
                    SplashActivity splashActivity = SplashActivity.this;
                    splashActivity.startActivity(splashActivity.g);
                    SplashActivity.this.o();
                    SplashActivity.this.finish();
                    return;
                }
            }
            if (SplashActivity.this.f10094f.G() != null && SplashActivity.this.f10094f.v().booleanValue()) {
                SplashActivity.this.g = new Intent(SplashActivity.this, (Class<?>) PasscodeActivity.class);
                SplashActivity splashActivity2 = SplashActivity.this;
                splashActivity2.startActivity(splashActivity2.g);
                SplashActivity.this.o();
                SplashActivity.this.finish();
                return;
            }
            if (SplashActivity.this.f10094f.Z()) {
                SplashActivity.this.g = new Intent(SplashActivity.this, (Class<?>) SignUpActivity.class);
                SplashActivity splashActivity3 = SplashActivity.this;
                splashActivity3.startActivity(splashActivity3.g);
                SplashActivity.this.finish();
                return;
            }
            SplashActivity.this.g = new Intent(SplashActivity.this, (Class<?>) OnBoardActivity.class);
            SplashActivity splashActivity4 = SplashActivity.this;
            splashActivity4.startActivity(splashActivity4.g);
            SplashActivity.this.finish();
        }
    }

    class c implements Callable<Integer> {
        c() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            return Integer.valueOf((int) com.jbs.hk.c.helper.b.h(SplashActivity.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(SQLiteDatabase sQLiteDatabase) {
        String strH0;
        try {
            strH0 = n.h0(getResources().getAssets().open("9.sql"));
        } catch (IOException e2) {
            e2.printStackTrace();
            strH0 = null;
        }
        String[] strArrSplit = strH0.split(";");
        if (strArrSplit.length > 0) {
            for (int i = 0; i < strArrSplit.length; i++) {
                try {
                    if (strArrSplit[i].contains("Expense")) {
                        sQLiteDatabase.execSQL(strArrSplit[i]);
                    } else {
                        sQLiteDatabase.execSQL(strArrSplit[i].toUpperCase());
                    }
                } catch (Exception unused) {
                }
            }
        }
        try {
            strH0 = n.h0(getResources().getAssets().open("10.sql"));
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        String[] strArrSplit2 = strH0.split(";");
        if (strArrSplit.length > 0) {
            for (int i2 = 0; i2 < strArrSplit2.length; i2++) {
                try {
                    if (strArrSplit2[i2].contains("Expense")) {
                        sQLiteDatabase.execSQL(strArrSplit2[i2]);
                    } else {
                        sQLiteDatabase.execSQL(strArrSplit2[i2].toUpperCase());
                    }
                } catch (Exception unused2) {
                }
            }
        }
    }

    private void q(ProgressDialog progressDialog) {
        c.a.a.b.e.c(new c()).j(c.a.a.g.a.a()).e(c.a.a.a.b.b.b()).a(new b(progressDialog));
    }

    @Override // androidx.fragment.app.c, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1000) {
            q(new ProgressDialog(this));
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // androidx.appcompat.app.e, androidx.fragment.app.c, androidx.activity.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_splash);
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());
        i iVar = new i(getApplicationContext());
        this.f10094f = iVar;
        iVar.r();
        Window window = getWindow();
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            window.addFlags(Integer.MIN_VALUE);
        }
        if (i >= 21) {
            window.setStatusBarColor(getResources().getColor(R.color.colorPrimaryDark));
        }
        try {
            SQLiteDatabase sQLiteDatabaseA = MyApplication.m().a();
            if (sQLiteDatabaseA.getVersion() <= 8) {
                sQLiteDatabaseA.setVersion(10);
            }
            sQLiteDatabaseA.close();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        new Handler().postDelayed(new a(), 1000L);
    }
}
