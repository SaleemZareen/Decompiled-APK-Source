package com.jbs.hk.c.k;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.RingtoneManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.SpannableString;
import android.util.Base64;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.jbs.hk.c.R;
import com.jbs.hk.c.app.MyApplication;
import com.jbs.hk.c.components.custom_fonts.CustomTypefaceSpan;
import com.jbs.hk.c.database.Hkb_account;
import com.jbs.hk.c.database.Hkb_budget;
import com.jbs.hk.c.database.Hkb_category;
import com.jbs.hk.c.database.Hkb_event;
import com.jbs.hk.c.database.Hkb_goal;
import com.jbs.hk.c.database.Hkb_goal_trx;
import com.jbs.hk.c.database.Hkb_notifications;
import com.jbs.hk.c.database.Hkb_reminder;
import com.jbs.hk.c.database.Hkb_voucher;
import com.orm.SugarDb;
import com.orm.SugarRecord;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.DateFormatSymbols;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String[] f11165a = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};

    /* JADX INFO: compiled from: Utils.java */
    /* JADX INFO: loaded from: classes2.dex */
    class a implements b.b.a.g {
        a() {
        }

        @Override // b.b.a.g
        public void a(b.b.a.d dVar) {
            dVar.q();
        }

        @Override // b.b.a.g
        public void b(b.b.a.d dVar) {
            dVar.q();
        }

        @Override // b.b.a.g
        public void c(b.b.a.d dVar) {
            dVar.q();
        }

        @Override // b.b.a.g
        public void d(b.b.a.d dVar) {
            dVar.q();
        }
    }

    /* JADX INFO: compiled from: Utils.java */
    /* JADX INFO: loaded from: classes2.dex */
    class b implements c.a.a.b.g<Integer> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f11166f;
        final /* synthetic */ FirebaseAnalytics g;
        final /* synthetic */ Activity h;

        b(int i, FirebaseAnalytics firebaseAnalytics, Activity activity) {
            this.f11166f = i;
            this.g = firebaseAnalytics;
            this.h = activity;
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
            try {
                if (this.f11166f == 0) {
                    this.g.a("wipe_data", new Bundle());
                } else {
                    this.g.a("Wipe_Server", new Bundle());
                }
                n.i0(this.h.getResources().getAssets().open("core/hkb_category.json"), this.h.getResources().getAssets().open("core/hkb_account.json"), this.h.getResources().getAssets().open("core/core_country.json"), this.h.getResources().getAssets().open("core/core_city.json"), this.h.getResources().getAssets().open("core/core_area.json"));
                Intent intent = this.h.getIntent();
                this.h.finish();
                this.h.startActivity(intent);
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: Utils.java */
    /* JADX INFO: loaded from: classes2.dex */
    class c implements Callable<Integer> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Activity f11167f;

        c(Activity activity) {
            this.f11167f = activity;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() throws Exception {
            n.i(this.f11167f);
            return 0;
        }
    }

    public static String A(String str, String str2, int i) {
        Date date;
        SimpleDateFormat simpleDateFormat = i == 1 ? new SimpleDateFormat("yyyy-M-dd HH-mm-ss") : new SimpleDateFormat("dd/M/yyyy");
        Date date2 = null;
        try {
            date = simpleDateFormat.parse(str);
            try {
                date2 = simpleDateFormat.parse(str2);
            } catch (ParseException e2) {
                e = e2;
                e.printStackTrace();
            }
        } catch (ParseException e3) {
            e = e3;
            date = null;
        }
        long time = date.getTime() - date2.getTime();
        System.out.println("startDate : " + date2);
        System.out.println("endDate : " + date);
        System.out.println("different : " + time);
        long j = time / 86400000;
        long j2 = time % 86400000;
        long j3 = j2 / 3600000;
        long j4 = j2 % 3600000;
        long j5 = j4 / 60000;
        System.out.printf("%d days, %d hours, %d minutes, %d seconds%n", Long.valueOf(j), Long.valueOf(j3), Long.valueOf(j5), Long.valueOf((j4 % 60000) / 1000));
        if (j != 0) {
            if (i == 1) {
                return BuildConfig.FLAVOR + j + " day(s) ";
            }
            return BuildConfig.FLAVOR + j + " day(s) ";
        }
        if (j3 != 0) {
            return BuildConfig.FLAVOR + j3 + " hr(s) ";
        }
        if (j5 == 0 || j5 <= 3) {
            return "Just Now";
        }
        return BuildConfig.FLAVOR + j5 + " mins ";
    }

    public static String A0(String str) {
        for (int length = str.length() - 1; length >= 0; length--) {
            if (str.charAt(length) != ' ') {
                return str.substring(0, length + 1);
            }
        }
        return str;
    }

    public static int B(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
        Calendar calendar = Calendar.getInstance();
        int i = 1;
        try {
            calendar.setTime(simpleDateFormat.parse(str));
            System.out.println("Year = " + calendar.get(1));
            System.out.println("Month = " + calendar.get(2));
            i = calendar.get(5);
            System.out.println("Day = " + calendar.get(5));
            return i;
        } catch (ParseException e2) {
            e2.printStackTrace();
            return i;
        }
    }

    public static void B0(int i, Activity activity, FirebaseAnalytics firebaseAnalytics) {
        c.a.a.b.e.c(new c(activity)).j(c.a.a.g.a.a()).e(c.a.a.a.b.b.b()).a(new b(i, firebaseAnalytics, activity));
    }

    public static int C(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Calendar calendar = Calendar.getInstance();
        int i = 1;
        try {
            calendar.setTime(simpleDateFormat.parse(str));
            System.out.println("Year = " + calendar.get(1));
            System.out.println("Month = " + calendar.get(2));
            i = calendar.get(5);
            System.out.println("Day = " + calendar.get(5));
            return i;
        } catch (ParseException e2) {
            e2.printStackTrace();
            return i;
        }
    }

    public static String[] D() {
        return new String[]{"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
    }

    public static int E(String str, Context context) {
        if (str == null) {
            return context.getResources().getIdentifier("@drawable/bt_1", null, context.getPackageName());
        }
        if (!str.contains("@drawable")) {
            str = "@drawable/" + str;
        }
        try {
            return context.getResources().getIdentifier(str, null, context.getPackageName());
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int F(String str, String str2) {
        if (str.equalsIgnoreCase("Income")) {
            return 0;
        }
        if (str.equalsIgnoreCase("Expense")) {
            return 1;
        }
        if (str.equalsIgnoreCase("Transfer")) {
            return (str2 == null || str2.equalsIgnoreCase("Transfer") || str2.equalsIgnoreCase("atm")) ? 2 : 3;
        }
        return 3;
    }

    public static int G(String str) {
        if (str.contains("-")) {
            return Integer.parseInt(str.split("-")[0]);
        }
        return 0;
    }

    public static HashMap<String, String> H() {
        m0();
        HashMap<String, String> map = new HashMap<>();
        map.put("auth-token", "7513f48395fca348b20cc898dfb3c53ae563da38aaf9393345c449f5df1a4636");
        map.put("auth-mac", "leltqtjmdemgquqfqwln");
        return map;
    }

    public static HashMap<String, String> I(com.jbs.hk.c.helper.i iVar) {
        m0();
        HashMap<String, String> map = new HashMap<>();
        map.put("auth-token", "7513f48395fca348b20cc898dfb3c53ae563da38aaf9393345c449f5df1a4636");
        map.put("device_id", iVar.l());
        map.put("auth-mac", "leltqtjmdemgquqfqwln");
        return map;
    }

    public static HashMap<String, String> J() {
        String strM0 = m0();
        HashMap<String, String> map = new HashMap<>();
        map.put("MAC", e(strM0 + "yGDj5RN8$>TpvrQmRgA&)R8is[IfH"));
        map.put("random", strM0);
        return map;
    }

    public static Location K(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        Location location = null;
        for (String str : locationManager.getProviders(true)) {
            if (androidx.core.content.a.a(context, "android.permission.ACCESS_FINE_LOCATION") != 0 && androidx.core.content.a.a(context, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                return null;
            }
            Location lastKnownLocation = locationManager.getLastKnownLocation(str);
            if (lastKnownLocation != null && (location == null || lastKnownLocation.getAccuracy() < location.getAccuracy())) {
                location = lastKnownLocation;
            }
        }
        return location;
    }

    public static int L(String str) {
        if (str.contains("-")) {
            return Integer.parseInt(str.split("-")[1]);
        }
        return 0;
    }

    public static double M(String str, String[] strArr) {
        SQLiteDatabase sQLiteDatabaseA = new SugarDb(MyApplication.h()).a();
        Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery(str, strArr, null);
        double d2 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getDouble(cursorRawQuery.getColumnIndex("s")) : 0.0d;
        sQLiteDatabaseA.close();
        cursorRawQuery.close();
        return d2;
    }

    public static int N(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
        Calendar calendar = Calendar.getInstance();
        int i = 8;
        try {
            calendar.setTime(simpleDateFormat.parse(str));
            System.out.println("Year = " + calendar.get(1));
            System.out.println("Month = " + calendar.get(2));
            i = calendar.get(2);
            System.out.println("Day = " + calendar.get(5));
            return i;
        } catch (ParseException e2) {
            e2.printStackTrace();
            return i;
        }
    }

    public static int O(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Calendar calendar = Calendar.getInstance();
        int i = 8;
        try {
            calendar.setTime(simpleDateFormat.parse(str));
            System.out.println("Year = " + calendar.get(1));
            System.out.println("Month = " + calendar.get(2));
            i = calendar.get(2);
            System.out.println("Day = " + calendar.get(5));
            return i;
        } catch (ParseException e2) {
            e2.printStackTrace();
            return i;
        }
    }

    public static String P(int i) {
        return (i < 0 || i > 11) ? BuildConfig.FLAVOR : f11165a[i];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String Q(int i, String str) {
        new DateFormatSymbols();
        int i2 = Calendar.getInstance().get(2);
        str.hashCode();
        switch (str) {
            case "DEFAULT":
                String[] strArr = {"JAN", "FEB", "MAR", "APR", "MAY", "JUN", "JUL", "AUG", "SEP", "OCT", "NOV", "DEC"};
                if (i >= 0 && i <= 11) {
                    return strArr[i];
                }
                return "wrong";
            case "HALF_YEARLY":
                return i2 < 7 ? new String[]{"JAN", "FEB", "MAR", "APR", "MAY", "JUN"}[i] : new String[]{"JUL", "AUG", "SEP", "OCT", "NOV", "DEC"}[i];
            case "QUARTERLY":
                if (i2 >= 0 && i2 < 3) {
                    return new String[]{"JAN", "FEB", "MAR"}[i];
                }
                if (i2 > 2 && i2 < 6) {
                    return new String[]{"APR", "MAY", "JUN"}[i];
                }
                if (i2 > 5 && i2 < 9) {
                    return new String[]{"JUL", "AUG", "SEP"}[i];
                }
                if (i2 > 8 && i2 <= 11) {
                    return new String[]{"OCT", "NOV", "DEC"}[i];
                }
                return "wrong";
            default:
                return "wrong";
        }
    }

    public static int R(String str) {
        if (str.equalsIgnoreCase("Pay")) {
            return R.id.rb_pay_money;
        }
        if (str.equalsIgnoreCase("Receive")) {
            return R.id.rb_receive_money;
        }
        if (str.equalsIgnoreCase("lend")) {
            return R.id.rb_lend_money;
        }
        if (str.equalsIgnoreCase("borrow")) {
            return R.id.rb_borrow_money;
        }
        return 0;
    }

    public static String S(Context context, Uri uri) throws Throwable {
        String str;
        String str2;
        boolean zD = com.jbs.hk.c.k.c.d(uri);
        String string = BuildConfig.FLAVOR;
        if (zD) {
            String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(":");
            String str3 = strArrSplit[0];
            if ("primary".equalsIgnoreCase(str3)) {
                return Environment.getExternalStorageDirectory() + "/" + strArrSplit[1];
            }
            if (Build.VERSION.SDK_INT <= 20) {
                return "/storage/" + str3 + "/" + strArrSplit[1];
            }
            File[] externalMediaDirs = context.getExternalMediaDirs();
            if (externalMediaDirs.length <= 1) {
                return BuildConfig.FLAVOR;
            }
            String absolutePath = externalMediaDirs[1].getAbsolutePath();
            return absolutePath.substring(0, absolutePath.indexOf("Android")) + strArrSplit[1];
        }
        Uri uri2 = null;
        Cursor cursor = null;
        if (!com.jbs.hk.c.k.c.c(uri)) {
            if (!DocumentsContract.isDocumentUri(context, uri)) {
                Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
                if (cursorQuery != null) {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
                    if (cursorQuery.moveToFirst()) {
                        string = cursorQuery.getString(columnIndexOrThrow);
                    }
                    cursorQuery.close();
                }
                return string;
            }
            String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(":");
            if (strArrSplit2.length > 1) {
                str = strArrSplit2[1];
                str2 = strArrSplit2[0];
            } else {
                str = strArrSplit2[0];
                str2 = strArrSplit2[0];
            }
            if ("image".equals(str2)) {
                uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            } else if ("video".equals(str2)) {
                uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            } else if ("audio".equals(str2)) {
                uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
            }
            Cursor cursorQuery2 = context.getContentResolver().query(uri2, new String[]{"_data"}, "_id=?", new String[]{str}, null);
            if (cursorQuery2 != null) {
                int columnIndex = cursorQuery2.getColumnIndex("_data");
                if (cursorQuery2.moveToFirst()) {
                    string = cursorQuery2.getString(columnIndex);
                }
                cursorQuery2.close();
            }
            return string;
        }
        DocumentsContract.getDocumentId(uri);
        try {
            Cursor cursorQuery3 = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
            if (cursorQuery3 != null) {
                try {
                    if (cursorQuery3.moveToFirst()) {
                        String string2 = cursorQuery3.getString(cursorQuery3.getColumnIndexOrThrow("_data"));
                        cursorQuery3.close();
                        if (cursorQuery3 != null) {
                            cursorQuery3.close();
                        }
                        return string2;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery3;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery3 != null) {
                cursorQuery3.close();
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String T(int i) {
        if (i == R.id.tv_date_asc) {
            return "vchyear ,month ,vchday";
        }
        if (i == R.id.tv_date_dsc) {
            return "vchyear desc,month DESC,vchday desc";
        }
        return i == R.id.tv_price_asc ? "vchamount" : "vchamount desc";
    }

    public static double U(String str, String[] strArr) {
        String str2 = "Select Sum(vchamount) as s from hkbvoucher " + str;
        System.out.print(str2);
        double d2 = 0.0d;
        try {
            SQLiteDatabase sQLiteDatabaseA = MyApplication.m().a();
            Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery(str2, strArr, null);
            d2 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getDouble(cursorRawQuery.getColumnIndex("s")) : 0.0d;
            sQLiteDatabaseA.close();
            cursorRawQuery.close();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return d2;
    }

    public static double V(String str, String[] strArr, long j) {
        String str2 = "Select Sum(vchamount) as s from hkbvoucher " + str;
        System.out.print(str2);
        double d2 = 0.0d;
        double openingbalance = j != 0 ? ((Hkb_account) SugarRecord.findById(Hkb_account.class, Long.valueOf(j))).getOpeningbalance() : 0.0d;
        try {
            SQLiteDatabase sQLiteDatabaseA = MyApplication.m().a();
            Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery(str2, strArr, null);
            d2 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getDouble(cursorRawQuery.getColumnIndex("s")) : 0.0d;
            sQLiteDatabaseA.close();
            cursorRawQuery.close();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return d2 + openingbalance;
    }

    public static double W(String str, String[] strArr) {
        String str2;
        String str3 = "Select Sum(hkbbudget.budgetvalue) as s from hkbbudget join hkbcategory on hkbcategory.id = hkbbudget.categoryid " + str;
        System.out.print(str3);
        if (str3.contains("where")) {
            str2 = str3 + " and hkbcategory.isexpense = 1 ";
        } else {
            str2 = str3 + " where hkbcategory.isexpense = 1 ";
        }
        SQLiteDatabase sQLiteDatabaseA = MyApplication.m().a();
        Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery(str2, strArr, null);
        double d2 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getDouble(cursorRawQuery.getColumnIndex("s")) : 0.0d;
        sQLiteDatabaseA.close();
        cursorRawQuery.close();
        return d2;
    }

    public static Double X(String str, String[] strArr) {
        String str2 = "Select Sum(amount) as s from hkbgoaltrx " + str;
        System.out.print(str2);
        Cursor cursorRawQuery = MyApplication.m().a().rawQuery(str2, strArr, null);
        double d2 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getDouble(cursorRawQuery.getColumnIndex("s")) : 0.0d;
        cursorRawQuery.close();
        return Double.valueOf(d2);
    }

    public static long Y() {
        return System.currentTimeMillis();
    }

    public static String Z(String str) {
        if (str == null) {
            return "Transfer";
        }
        if (str.equalsIgnoreCase("Pay")) {
            return "Money Sent";
        }
        if (str.equalsIgnoreCase("Receive")) {
            return "Money Received";
        }
        if (str.equalsIgnoreCase("lend")) {
            return "Money Lent";
        }
        if (str.equalsIgnoreCase("borrow")) {
            return "Money Borrowed";
        }
        if (str.equalsIgnoreCase("atm")) {
            return "ATM Withdrawal";
        }
        return str.equalsIgnoreCase("savings") ? "Savings" : "Transfer";
    }

    public static String a(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 40, byteArrayOutputStream);
        return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
    }

    public static String a0(int i) {
        if (i == 1) {
            return "Expense";
        }
        return i == 0 ? "Income" : "Transfer";
    }

    public static int b(int i) {
        if (i == 1) {
            Log.d("Screen", "Small");
            return 15;
        }
        if (i == 2) {
            Log.d("Screen", "Normal");
            return 20;
        }
        if (i != 3) {
            Log.d("Screen", "default no size");
            return 0;
        }
        Log.d("Screen", "Large");
        return 30;
    }

    public static String b0(int i) {
        if (i == 1) {
            return "vchtype = \"Income\" and";
        }
        if (i == 0) {
            return BuildConfig.FLAVOR;
        }
        if (i == 2) {
        }
        return "vchtype = \"Expense\" and";
    }

    public static byte[] c(String str) {
        try {
            return Base64.decode(str, 0);
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    public static int c0(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
        Calendar calendar = Calendar.getInstance();
        int i = 2017;
        try {
            calendar.setTime(simpleDateFormat.parse(str));
            System.out.println("Year = " + calendar.get(1));
            System.out.println("Month = " + calendar.get(2));
            i = calendar.get(1);
            System.out.println("Day = " + calendar.get(5));
            return i;
        } catch (ParseException e2) {
            e2.printStackTrace();
            return i;
        }
    }

    public static Date d(String str) {
        try {
            return new SimpleDateFormat("dd/MM/yyyy").parse(str);
        } catch (Exception unused) {
            return y();
        }
    }

    public static int d0(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Calendar calendar = Calendar.getInstance();
        int i = 2017;
        try {
            calendar.setTime(simpleDateFormat.parse(str));
            System.out.println("Year = " + calendar.get(1));
            System.out.println("Month = " + calendar.get(2));
            i = calendar.get(1);
            System.out.println("Day = " + calendar.get(5));
            return i;
        } catch (ParseException e2) {
            e2.printStackTrace();
            return i;
        }
    }

    public static String e(String str) {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            messageDigest = null;
        }
        messageDigest.update(str.getBytes(StandardCharsets.UTF_8));
        return String.format("%064x", new BigInteger(1, messageDigest.digest()));
    }

    public static void e0(Context context) {
        try {
            ((Activity) context).getWindow().setSoftInputMode(3);
            if (((Activity) context).getCurrentFocus() == null || ((Activity) context).getCurrentFocus().getWindowToken() == null) {
                return;
            }
            ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(((Activity) context).getCurrentFocus().getWindowToken(), 0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void f(MenuItem menuItem, Typeface typeface) {
        SpannableString spannableString = new SpannableString(menuItem.getTitle());
        spannableString.setSpan(new CustomTypefaceSpan(BuildConfig.FLAVOR, typeface, 13), 0, spannableString.length(), 18);
        menuItem.setTitle(spannableString);
    }

    public static boolean f0(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            Log.d("ERROR", "Some error occured");
        } else if (connectivityManager.getNetworkInfo(0).getState() != null || connectivityManager.getNetworkInfo(1).getState() != null) {
            if (connectivityManager.getNetworkInfo(0).getState() == NetworkInfo.State.CONNECTED || connectivityManager.getNetworkInfo(0).getState() == NetworkInfo.State.CONNECTING || connectivityManager.getNetworkInfo(1).getState() == NetworkInfo.State.CONNECTING || connectivityManager.getNetworkInfo(1).getState() == NetworkInfo.State.CONNECTED) {
                return true;
            }
            if (connectivityManager.getNetworkInfo(0).getState() == NetworkInfo.State.DISCONNECTED || connectivityManager.getNetworkInfo(1).getState() == NetworkInfo.State.DISCONNECTED) {
                return false;
            }
        }
        return false;
    }

    public static boolean g(EditText editText) {
        if (!editText.getText().toString().trim().matches(BuildConfig.FLAVOR)) {
            return true;
        }
        editText.setError("Required field");
        return false;
    }

    public static void g0(String str, Context context, int i) throws Throwable {
        try {
            if (!new File(com.jbs.hk.c.helper.c.f11015c + str + ".db").exists()) {
                if (i == 0) {
                    i0(context.getAssets().open("core/hkb_category.json"), context.getAssets().open("core/hkb_account.json"), context.getAssets().open("core/core_country.json"), context.getAssets().open("core/core_city.json"), context.getAssets().open("core/core_area.json"));
                    return;
                }
                return;
            }
            SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(com.jbs.hk.c.helper.c.f11015c + str + ".db", null, 0);
            if (sQLiteDatabaseOpenDatabase.getVersion() >= 10) {
                f.c(str);
            } else if (sQLiteDatabaseOpenDatabase.getVersion() == 9) {
                sQLiteDatabaseOpenDatabase.setVersion(10);
                String[] strArrSplit = h0(context.getResources().getAssets().open("10.sql")).split(";");
                if (strArrSplit.length > 0) {
                    for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                        try {
                            if (strArrSplit[i2].contains("Expense")) {
                                sQLiteDatabaseOpenDatabase.execSQL(strArrSplit[i2]);
                            } else {
                                sQLiteDatabaseOpenDatabase.execSQL(strArrSplit[i2].toUpperCase());
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                f.c(str);
            }
            sQLiteDatabaseOpenDatabase.close();
        } catch (Exception e2) {
            e2.printStackTrace();
            if (i == 0) {
                try {
                    i0(context.getAssets().open("core/hkb_category.json"), context.getAssets().open("core/hkb_account.json"), context.getAssets().open("core/core_country.json"), context.getAssets().open("core/core_city.json"), context.getAssets().open("core/core_area.json"));
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    @TargetApi(16)
    public static boolean h(Context context) {
        if (Build.VERSION.SDK_INT < 23 || androidx.core.content.a.a(context, "android.permission.READ_EXTERNAL_STORAGE") == 0 || androidx.core.content.a.a(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        Activity activity = (Activity) context;
        if (androidx.core.app.a.w(activity, "android.permission.READ_EXTERNAL_STORAGE") && androidx.core.app.a.w(activity, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            return false;
        }
        androidx.core.app.a.t(activity, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowMinWidthMinor);
        return false;
    }

    public static String h0(InputStream inputStream) {
        try {
            byte[] bArr = new byte[inputStream.available()];
            inputStream.read(bArr);
            inputStream.close();
            return new String(bArr, StandardCharsets.UTF_8);
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void i(Context context) {
        SugarRecord.deleteAll(Hkb_account.class);
        SugarRecord.deleteAll(Hkb_category.class);
        SugarRecord.deleteAll(Hkb_voucher.class);
        SugarRecord.deleteAll(Hkb_goal.class);
        SugarRecord.deleteAll(Hkb_goal_trx.class);
        SugarRecord.deleteAll(Hkb_budget.class);
        SugarRecord.deleteAll(Hkb_notifications.class);
        SugarRecord.deleteAll(Hkb_event.class);
        com.jbs.hk.c.k.a.b(context);
        SugarRecord.deleteAll(Hkb_reminder.class);
    }

    public static void i0(InputStream inputStream, InputStream inputStream2, InputStream inputStream3, InputStream inputStream4, InputStream inputStream5) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(h0(inputStream));
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = (JSONObject) jSONArray.get(i);
                Hkb_category hkb_category = new Hkb_category(jSONObject.getDouble("budget_amount"), jSONObject.getString("title"), jSONObject.getString("box_icon"), jSONObject.getString("box_color"), Double.parseDouble(jSONObject.getString("balance_amount")), jSONObject.getInt("is_expense"), Integer.parseInt(jSONObject.getString("user_id")));
                hkb_category.setFlex3(jSONObject.getString("tags"));
                hkb_category.setId(Long.valueOf(jSONObject.getLong("category_id")));
                hkb_category.setSync(1);
                arrayList.add(hkb_category);
            }
            SugarRecord.saveInTx(arrayList);
            JSONArray jSONArray2 = new JSONArray(h0(inputStream2));
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                JSONObject jSONObject2 = (JSONObject) jSONArray2.get(i2);
                Hkb_account hkb_account = new Hkb_account(jSONObject2.getString("title"), Double.parseDouble(jSONObject2.getString("balance_amount")), Integer.parseInt(jSONObject2.getString("user_id")), jSONObject2.getString("box_color"), jSONObject2.getString("box_icon"), 1);
                hkb_account.setFlex1("1");
                hkb_account.setId(Long.valueOf(jSONObject2.getLong("account_id")));
                hkb_account.setAcctype(jSONObject2.getString("acc_type"));
                hkb_account.setSync(1);
                arrayList2.add(hkb_account);
            }
            SugarRecord.saveInTx(arrayList2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public static void j(Uri uri, Context context) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("vnd.android.cursor.dir/email");
        intent.putExtra("android.intent.extra.EMAIL", new String[0]);
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.addFlags(1);
        intent.addFlags(2);
        intent.putExtra("android.intent.extra.SUBJECT", "HYSAB KYTAB transaction data ");
        context.startActivity(Intent.createChooser(intent, "Send email..."));
    }

    public static String j0() {
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("Y-M-d HH:mm");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        Date date2 = new Date(simpleDateFormat.format(date));
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date2);
        calendar.add(12, 2);
        return simpleDateFormat2.format(calendar.getTime());
    }

    public static String k(Date date) {
        return new SimpleDateFormat("yyyy-M-dd HH-mm-ss").format(date);
    }

    public static boolean k0(Date date, Date date2, Date date3) {
        return (date.before(date2) || date.after(date3)) ? false : true;
    }

    public static String l(Date date) {
        return new SimpleDateFormat("dd/MM/yyyy").format(date);
    }

    public static String l0(int i) {
        String[] strArr = {"th", "st", "nd", "rd", "th", "th", "th", "th", "th", "th"};
        switch (i % 100) {
            case 11:
            case 12:
            case 13:
                return i + "th";
            default:
                return i + strArr[i % 10];
        }
    }

    public static String m(String str) {
        Date date;
        try {
            date = new SimpleDateFormat("yyyy-M-dd HH-mm-ss").parse(str);
        } catch (ParseException e2) {
            e2.printStackTrace();
            date = null;
        }
        return new SimpleDateFormat("dd-MMM-yyyy hh:mm a").format(date);
    }

    public static String m0() {
        char[] charArray = "abcdefghijklmnopqrstuvwxyz".toCharArray();
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        for (int i = 0; i < 20; i++) {
            sb.append(charArray[secureRandom.nextInt(charArray.length)]);
        }
        String string = sb.toString();
        System.out.println(string);
        return string;
    }

    public static String n(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String str2 = BuildConfig.FLAVOR;
        try {
            str2 = new SimpleDateFormat("dd MMM yyyy").format(simpleDateFormat.parse(str));
            System.out.println(str2);
            return str2;
        } catch (Exception unused) {
            return str2;
        }
    }

    public static Double n0(String str) {
        Double dValueOf = Double.valueOf(0.0d);
        try {
            return Double.valueOf(NumberFormat.getInstance(Locale.getDefault()).parse(str).doubleValue());
        } catch (Exception e2) {
            e2.printStackTrace();
            if (!str.contains(",")) {
                return dValueOf;
            }
            try {
                return Double.valueOf(str.replaceAll(",", BuildConfig.FLAVOR).trim());
            } catch (NumberFormatException e3) {
                e3.printStackTrace();
                return dValueOf;
            } catch (Exception e4) {
                e4.printStackTrace();
                return dValueOf;
            }
        }
    }

    public static String o(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
        String str2 = BuildConfig.FLAVOR;
        try {
            str2 = new SimpleDateFormat("dd MMM yyyy").format(simpleDateFormat.parse(str));
            System.out.println(str2);
            return str2;
        } catch (Exception unused) {
            return str2;
        }
    }

    public static void o0(PendingIntent pendingIntent, String str, Context context) {
        androidx.core.app.i.e eVar;
        if (Build.VERSION.SDK_INT >= 16) {
            eVar = new androidx.core.app.i.e(context);
            eVar.f(true);
            eVar.k("Hysab Kytab");
            eVar.j(str);
            eVar.u(R.drawable.hk_icon);
            eVar.i(pendingIntent);
            eVar.p(-65536, com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS, com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS);
            eVar.y(new long[]{250, 250, 250, 250});
            eVar.s(2);
            eVar.g("channel_reminder");
        } else {
            eVar = new androidx.core.app.i.e(context);
            eVar.f(true);
            eVar.k("Hysab Kytab");
            eVar.j(str);
            eVar.u(R.drawable.hk_icon);
            eVar.i(pendingIntent);
            eVar.s(1);
            eVar.p(-65536, com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS, com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS);
            eVar.y(new long[]{250, 250, 250, 250});
        }
        try {
            RingtoneManager.getRingtone(context, RingtoneManager.getDefaultUri(2)).play();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (Build.VERSION.SDK_INT >= 26) {
            notificationManager.createNotificationChannel(new NotificationChannel("channel_reminder", "Reminder", 4));
        }
        notificationManager.notify(0, eVar.b());
    }

    public static String p(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
        String str2 = BuildConfig.FLAVOR;
        try {
            str2 = new SimpleDateFormat("dd MMM, EEE").format(simpleDateFormat.parse(str));
            System.out.println(str2);
            return str2;
        } catch (Exception unused) {
            return str2;
        }
    }

    public static void p0(Context context, int i, ProgressBar progressBar, TextView textView) {
        if (i > 80 && i < 100) {
            textView.setText(i + "%");
            progressBar.setProgressDrawable(androidx.core.content.a.f(context, R.drawable.progressbar_yellow));
        } else if (i >= 100) {
            textView.setText("100%");
            progressBar.setProgressDrawable(androidx.core.content.a.f(context, R.drawable.progressbar_red));
            i = 100;
        } else {
            textView.setText(i + "%");
            progressBar.setProgressDrawable(androidx.core.content.a.f(context, R.drawable.progressbar));
        }
        progressBar.setProgress(i);
    }

    public static String q(double d2, int i, boolean z) {
        com.jbs.hk.c.helper.i iVar = new com.jbs.hk.c.helper.i(com.jbs.hk.c.a.a.o());
        if (i == 0) {
            DecimalFormat decimalFormat = new DecimalFormat("#,###,###");
            if (!z) {
                return decimalFormat.format(d2);
            }
            return iVar.P() + " " + decimalFormat.format(d2);
        }
        if (i == 1) {
            if (d2 != 0.0d) {
                DecimalFormat decimalFormat2 = new DecimalFormat("#,###,###.0");
                if (!z) {
                    return decimalFormat2.format(d2);
                }
                return iVar.P() + " " + decimalFormat2.format(d2);
            }
            DecimalFormat decimalFormat3 = new DecimalFormat("#,###,###0.0");
            if (!z) {
                return decimalFormat3.format(d2);
            }
            return iVar.P() + " " + decimalFormat3.format(d2);
        }
        if (i == 2) {
            if (d2 != 0.0d) {
                DecimalFormat decimalFormat4 = new DecimalFormat("#,###,###.00");
                if (!z) {
                    return decimalFormat4.format(d2);
                }
                return iVar.P() + " " + decimalFormat4.format(d2);
            }
            DecimalFormat decimalFormat5 = new DecimalFormat("#,###,###0.00");
            if (!z) {
                return decimalFormat5.format(d2);
            }
            return iVar.P() + " " + decimalFormat5.format(d2);
        }
        if (i != 3) {
            return "Invalid format";
        }
        if (d2 != 0.0d) {
            DecimalFormat decimalFormat6 = new DecimalFormat("#,###,###.000");
            if (!z) {
                return decimalFormat6.format(d2);
            }
            return iVar.P() + " " + decimalFormat6.format(d2);
        }
        DecimalFormat decimalFormat7 = new DecimalFormat("#,###,###0.000");
        if (!z) {
            return decimalFormat7.format(d2);
        }
        return iVar.P() + " " + decimalFormat7.format(d2);
    }

    public static void q0(TabLayout tabLayout) {
        ViewGroup viewGroup = (ViewGroup) tabLayout.getChildAt(0);
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(0);
        int childCount = viewGroup2.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup2.getChildAt(i);
            if (childAt instanceof TextView) {
                ((TextView) childAt).setTypeface(MyApplication.j().n(1));
            }
        }
        ViewGroup viewGroup3 = (ViewGroup) viewGroup.getChildAt(1);
        int childCount2 = viewGroup3.getChildCount();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt2 = viewGroup3.getChildAt(i2);
            if (childAt2 instanceof TextView) {
                ((TextView) childAt2).setTypeface(MyApplication.j().n(1));
            }
        }
    }

    public static String r(double d2, int i, boolean z) {
        new com.jbs.hk.c.helper.i(com.jbs.hk.c.a.a.o());
        if (i == 0) {
            DecimalFormat decimalFormat = new DecimalFormat("#,###,###");
            if (!z) {
                return decimalFormat.format(d2);
            }
            return "Rs " + decimalFormat.format(d2);
        }
        if (i == 1) {
            if (d2 != 0.0d) {
                DecimalFormat decimalFormat2 = new DecimalFormat("#,###,###.0");
                if (!z) {
                    return decimalFormat2.format(d2);
                }
                return "Rs " + decimalFormat2.format(d2);
            }
            DecimalFormat decimalFormat3 = new DecimalFormat("#,###,###0.0");
            if (!z) {
                return decimalFormat3.format(d2);
            }
            return "Rs " + decimalFormat3.format(d2);
        }
        if (i == 2) {
            if (d2 != 0.0d) {
                DecimalFormat decimalFormat4 = new DecimalFormat("#,###,###.00");
                if (!z) {
                    return decimalFormat4.format(d2);
                }
                return "Rs " + decimalFormat4.format(d2);
            }
            DecimalFormat decimalFormat5 = new DecimalFormat("#,###,###0.00");
            if (!z) {
                return decimalFormat5.format(d2);
            }
            return "Rs " + decimalFormat5.format(d2);
        }
        if (i != 3) {
            return "Invalid format";
        }
        if (d2 != 0.0d) {
            DecimalFormat decimalFormat6 = new DecimalFormat("#,###,###.000");
            if (!z) {
                return decimalFormat6.format(d2);
            }
            return "Rs " + decimalFormat6.format(d2);
        }
        DecimalFormat decimalFormat7 = new DecimalFormat("#,###,###0.000");
        if (!z) {
            return decimalFormat7.format(d2);
        }
        return "Rs " + decimalFormat7.format(d2);
    }

    public static void r0(RelativeLayout relativeLayout, int i) {
        Drawable drawableR = androidx.core.graphics.drawable.a.r(relativeLayout.getBackground().mutate());
        drawableR.mutate().setColorFilter(i, PorterDuff.Mode.SRC_IN);
        relativeLayout.setBackground(drawableR);
    }

    public static String s(String str) {
        Date date;
        try {
            date = new SimpleDateFormat("HH:mm").parse(str);
        } catch (ParseException e2) {
            e2.printStackTrace();
            date = null;
        }
        return new SimpleDateFormat("hh:mm a").format(date);
    }

    public static void s0(FloatingActionButton floatingActionButton, int i) {
        if (Build.VERSION.SDK_INT <= 19) {
            Drawable drawableR = androidx.core.graphics.drawable.a.r(floatingActionButton.getBackground().mutate());
            drawableR.mutate().setColorFilter(i, PorterDuff.Mode.SRC_IN);
            floatingActionButton.setBackground(drawableR);
        }
    }

    public static long t() {
        double time = new Date().getTime();
        double dRandom = Math.random();
        double d2 = com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
        Double.isNaN(d2);
        double dFloor = Math.floor(dRandom * d2);
        Double.isNaN(time);
        double d3 = time + dFloor;
        double d4 = 1;
        Double.isNaN(d4);
        return (long) (d3 + d4);
    }

    public static void t0(CardView cardView, int i) {
        Drawable drawableR = androidx.core.graphics.drawable.a.r(cardView.getBackground());
        androidx.core.graphics.drawable.a.o(drawableR, ColorStateList.valueOf(i));
        cardView.setBackground(drawableR);
    }

    public static String u(Activity activity) {
        try {
            return String.valueOf(activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void u0(ImageView imageView, int i, int i2, Context context) {
        try {
            imageView.setBackground(androidx.core.graphics.drawable.a.r(androidx.core.content.a.f(context, i2).mutate()));
        } catch (Exception unused) {
            imageView.setBackground(androidx.core.content.a.f(context, R.drawable.profit_inactive));
        }
    }

    public static String v(Activity activity) {
        try {
            return activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void v0(LinearLayout linearLayout, int i) {
        try {
            Drawable drawableR = androidx.core.graphics.drawable.a.r(linearLayout.getBackground());
            androidx.core.graphics.drawable.a.o(drawableR, ColorStateList.valueOf(i));
            linearLayout.setBackground(drawableR);
        } catch (Exception unused) {
        }
    }

    public static int w(Context context, int i) {
        return context.getResources().getIntArray(R.array.mdcolor_700)[i];
    }

    public static void w0(TextView textView, int i) {
        Drawable drawableR = androidx.core.graphics.drawable.a.r(textView.getBackground());
        androidx.core.graphics.drawable.a.o(drawableR, ColorStateList.valueOf(i));
        textView.setBackground(drawableR);
    }

    public static String x(String str, Context context) {
        try {
            JSONArray jSONArray = new JSONArray(h0(context.getResources().getAssets().open("core/core_country.json")));
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                com.jbs.hk.c.i.f fVar = new com.jbs.hk.c.i.f(jSONObject.getString("currency_name"), jSONObject.getString("iso_code_3dg"), jSONObject.getString("country_iso_code_2dg"), BuildConfig.FLAVOR, BuildConfig.FLAVOR, jSONObject.getInt("currency_precision"));
                if (fVar.d().equals(str)) {
                    return fVar.a();
                }
            }
            return "pk";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "pk";
        }
    }

    public static void x0(Context context, String str, String str2, View view) {
        b.b.a.f fVar = new b.b.a.f((Activity) context);
        fVar.D(str);
        fVar.b(androidx.core.content.a.d(context, R.color.hk_black));
        fVar.C(view);
        fVar.z(new a());
        fVar.B();
    }

    public static Date y() {
        return Calendar.getInstance().getTime();
    }

    public static void y0(Context context) {
        if (context != null) {
            ((InputMethodManager) context.getSystemService("input_method")).toggleSoftInput(2, 1);
        }
    }

    public static String z(String str, String str2, int i) {
        Date date;
        SimpleDateFormat simpleDateFormat = i == 1 ? new SimpleDateFormat("yyyy-M-dd HH:mm:ss") : new SimpleDateFormat("dd/M/yyyy");
        Date date2 = null;
        try {
            date = simpleDateFormat.parse(str);
            try {
                date2 = simpleDateFormat.parse(str2);
            } catch (ParseException e2) {
                e = e2;
                e.printStackTrace();
            }
        } catch (ParseException e3) {
            e = e3;
            date = null;
        }
        long time = date.getTime() - date2.getTime();
        System.out.println("startDate : " + date2);
        System.out.println("endDate : " + date);
        System.out.println("different : " + time);
        long j = time / 86400000;
        long j2 = time % 86400000;
        long j3 = j2 / 3600000;
        long j4 = j2 % 3600000;
        long j5 = j4 / 60000;
        System.out.printf("%d days, %d hours, %d minutes, %d seconds%n", Long.valueOf(j), Long.valueOf(j3), Long.valueOf(j5), Long.valueOf((j4 % 60000) / 1000));
        if (j != 0) {
            if (i != 1) {
                return BuildConfig.FLAVOR + j;
            }
            return BuildConfig.FLAVOR + j + " day(s) ago";
        }
        if (j3 != 0) {
            return BuildConfig.FLAVOR + j3 + " hr(s) ago";
        }
        if (j5 == 0 || j5 <= 3) {
            return "Just Now";
        }
        return BuildConfig.FLAVOR + j5 + " mins ago";
    }

    public static int z0(int i) {
        if (i == 1) {
            Log.d("Screen", "Small");
            return 5;
        }
        if (i == 2) {
            Log.d("Screen", "Normal");
            return 9;
        }
        if (i != 3) {
            Log.d("Screen", "default no size");
            return 0;
        }
        Log.d("Screen", "Large");
        return 11;
    }
}
