package com.google.android.gms.common;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.p1;
import com.google.android.gms.common.api.internal.q1;
import com.google.android.gms.common.util.j;
import com.google.android.gms.common.util.m;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class c extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f4967d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f4968e = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f4969c;

    public static c q() {
        return f4968e;
    }

    public final boolean A(Context context, ConnectionResult connectionResult, int i) {
        PendingIntent pendingIntentP;
        if (com.google.android.gms.common.m.a.a(context) || (pendingIntentP = p(context, connectionResult)) == null) {
            return false;
        }
        x(context, connectionResult.W1(), null, b.d.a.c.d.d.e.a(context, 0, GoogleApiActivity.a(context, pendingIntentP, i, true), b.d.a.c.d.d.e.f2458a | 134217728));
        return true;
    }

    @Override // com.google.android.gms.common.d
    public Intent d(Context context, int i, String str) {
        return super.d(context, i, str);
    }

    @Override // com.google.android.gms.common.d
    public PendingIntent e(Context context, int i, int i2) {
        return super.e(context, i, i2);
    }

    @Override // com.google.android.gms.common.d
    public final String g(int i) {
        return super.g(i);
    }

    @Override // com.google.android.gms.common.d
    public int i(Context context) {
        return super.i(context);
    }

    @Override // com.google.android.gms.common.d
    public int j(Context context, int i) {
        return super.j(context, i);
    }

    @Override // com.google.android.gms.common.d
    public final boolean m(int i) {
        return super.m(i);
    }

    public Dialog n(Activity activity, int i, int i2) {
        return o(activity, i, i2, null);
    }

    public Dialog o(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        return t(activity, i, com.google.android.gms.common.internal.e0.b(activity, d(activity, i, "d"), i2), onCancelListener);
    }

    public PendingIntent p(Context context, ConnectionResult connectionResult) {
        return connectionResult.Z1() ? connectionResult.Y1() : e(context, connectionResult.W1(), 0);
    }

    public boolean r(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogO = o(activity, i, i2, onCancelListener);
        if (dialogO == null) {
            return false;
        }
        w(activity, dialogO, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public void s(Context context, int i) {
        x(context, i, null, f(context, i, 0, "n"));
    }

    final Dialog t(Context context, int i, com.google.android.gms.common.internal.e0 e0Var, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(com.google.android.gms.common.internal.b0.d(context, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strC = com.google.android.gms.common.internal.b0.c(context, i);
        if (strC != null) {
            builder.setPositiveButton(strC, e0Var);
        }
        String strG = com.google.android.gms.common.internal.b0.g(context, i);
        if (strG != null) {
            builder.setTitle(strG);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i)), new IllegalArgumentException());
        return builder.create();
    }

    public final Dialog u(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(com.google.android.gms.common.internal.b0.d(activity, 18));
        builder.setPositiveButton(BuildConfig.FLAVOR, (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        w(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return alertDialogCreate;
    }

    public final q1 v(Context context, p1 p1Var) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        q1 q1Var = new q1(p1Var);
        context.registerReceiver(q1Var, intentFilter);
        q1Var.a(context);
        if (l(context, "com.google.android.gms")) {
            return q1Var;
        }
        p1Var.a();
        q1Var.b();
        return null;
    }

    final void w(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof androidx.fragment.app.c) {
                i.A(dialog, onCancelListener).show(((androidx.fragment.app.c) activity).getSupportFragmentManager(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        b.a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    @TargetApi(20)
    final void x(Context context, int i, String str, PendingIntent pendingIntent) {
        int i2;
        String str2;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i), null), new IllegalArgumentException());
        if (i == 18) {
            y(context);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strF = com.google.android.gms.common.internal.b0.f(context, i);
        String strE = com.google.android.gms.common.internal.b0.e(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        com.google.android.gms.common.internal.p.k(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        androidx.core.app.i.e eVar = new androidx.core.app.i.e(context);
        eVar.q(true);
        eVar.f(true);
        eVar.k(strF);
        androidx.core.app.i.c cVar = new androidx.core.app.i.c();
        cVar.g(strE);
        eVar.w(cVar);
        if (j.c(context)) {
            com.google.android.gms.common.internal.p.n(m.e());
            eVar.u(context.getApplicationInfo().icon);
            eVar.s(2);
            if (j.d(context)) {
                eVar.a(b.d.a.c.b.a.f2433a, resources.getString(b.d.a.c.b.b.o), pendingIntent);
            } else {
                eVar.i(pendingIntent);
            }
        } else {
            eVar.u(R.drawable.stat_sys_warning);
            eVar.x(resources.getString(b.d.a.c.b.b.h));
            eVar.A(System.currentTimeMillis());
            eVar.i(pendingIntent);
            eVar.j(strE);
        }
        if (m.h()) {
            com.google.android.gms.common.internal.p.n(m.h());
            synchronized (f4967d) {
                str2 = this.f4969c;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String strB = com.google.android.gms.common.internal.b0.b(context);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", strB, 4));
                } else if (!strB.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(strB);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            eVar.g(str2);
        }
        Notification notificationB = eVar.b();
        if (i == 1 || i == 2 || i == 3) {
            f.f4978b.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationB);
    }

    final void y(Context context) {
        new n(this, context).sendEmptyMessageDelayed(1, 120000L);
    }

    public final boolean z(Activity activity, com.google.android.gms.common.api.internal.i iVar, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogT = t(activity, i, com.google.android.gms.common.internal.e0.c(iVar, d(activity, i, "d"), 2), onCancelListener);
        if (dialogT == null) {
            return false;
        }
        w(activity, dialogT, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }
}
