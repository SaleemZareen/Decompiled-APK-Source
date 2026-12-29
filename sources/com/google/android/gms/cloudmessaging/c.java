package com.google.android.gms.cloudmessaging;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@16.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private static int h;
    private static PendingIntent i;
    private static final Executor j = a0.f4706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f4709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f4710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f4711d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Messenger f4713f;
    private zza g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.e.g<String, com.google.android.gms.tasks.k<Bundle>> f4708a = new a.e.g<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Messenger f4712e = new Messenger(new z(this, Looper.getMainLooper()));

    public c(Context context) {
        this.f4709b = context;
        this.f4710c = new s(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f4711d = scheduledThreadPoolExecutor;
    }

    static final /* synthetic */ Bundle b(com.google.android.gms.tasks.j jVar) throws Exception {
        if (jVar.s()) {
            return (Bundle) jVar.o();
        }
        if (Log.isLoggable("Rpc", 3)) {
            String strValueOf = String.valueOf(jVar.n());
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 22);
            sb.append("Error making request: ");
            sb.append(strValueOf);
            Log.d("Rpc", sb.toString());
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", jVar.n());
    }

    static final /* synthetic */ com.google.android.gms.tasks.j c(Bundle bundle) throws Exception {
        return l(bundle) ? com.google.android.gms.tasks.m.f(null) : com.google.android.gms.tasks.m.f(bundle);
    }

    private static synchronized String e() {
        int i2;
        i2 = h;
        h = i2 + 1;
        return Integer.toString(i2);
    }

    private static synchronized void f(Context context, Intent intent) {
        if (i == null) {
            Intent intent2 = new Intent();
            intent2.setPackage("com.google.example.invalidpackage");
            i = PendingIntent.getBroadcast(context, 0, intent2, 0);
        }
        intent.putExtra("app", i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new zza.a());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof zza) {
                        this.g = (zza) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        this.f4713f = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (!"com.google.android.c2dm.intent.REGISTRATION".equals(action)) {
                    if (Log.isLoggable("Rpc", 3)) {
                        String strValueOf = String.valueOf(action);
                        Log.d("Rpc", strValueOf.length() != 0 ? "Unexpected response action: ".concat(strValueOf) : new String("Unexpected response action: "));
                        return;
                    }
                    return;
                }
                String stringExtra = intent2.getStringExtra("registration_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("unregistered");
                }
                if (stringExtra != null) {
                    Matcher matcher = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)").matcher(stringExtra);
                    if (!matcher.matches()) {
                        if (Log.isLoggable("Rpc", 3)) {
                            String strValueOf2 = String.valueOf(stringExtra);
                            Log.d("Rpc", strValueOf2.length() != 0 ? "Unexpected response string: ".concat(strValueOf2) : new String("Unexpected response string: "));
                            return;
                        }
                        return;
                    }
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    if (strGroup != null) {
                        Bundle extras = intent2.getExtras();
                        extras.putString("registration_id", strGroup2);
                        j(strGroup, extras);
                        return;
                    }
                    return;
                }
                String stringExtra2 = intent2.getStringExtra("error");
                if (stringExtra2 == null) {
                    String strValueOf3 = String.valueOf(intent2.getExtras());
                    StringBuilder sb = new StringBuilder(String.valueOf(strValueOf3).length() + 49);
                    sb.append("Unexpected response, no error or registration id ");
                    sb.append(strValueOf3);
                    Log.w("Rpc", sb.toString());
                    return;
                }
                if (Log.isLoggable("Rpc", 3)) {
                    String strValueOf4 = String.valueOf(stringExtra2);
                    Log.d("Rpc", strValueOf4.length() != 0 ? "Received InstanceID error ".concat(strValueOf4) : new String("Received InstanceID error "));
                }
                if (!stringExtra2.startsWith("|")) {
                    synchronized (this.f4708a) {
                        for (int i2 = 0; i2 < this.f4708a.size(); i2++) {
                            j(this.f4708a.i(i2), intent2.getExtras());
                        }
                    }
                    return;
                }
                String[] strArrSplit = stringExtra2.split("\\|");
                if (strArrSplit.length <= 2 || !"ID".equals(strArrSplit[1])) {
                    String strValueOf5 = String.valueOf(stringExtra2);
                    Log.w("Rpc", strValueOf5.length() != 0 ? "Unexpected structured response ".concat(strValueOf5) : new String("Unexpected structured response "));
                    return;
                }
                String str = strArrSplit[2];
                String strSubstring = strArrSplit[3];
                if (strSubstring.startsWith(":")) {
                    strSubstring = strSubstring.substring(1);
                }
                j(str, intent2.putExtra("error", strSubstring).getExtras());
                return;
            }
        }
        Log.w("Rpc", "Dropping invalid message");
    }

    static final /* synthetic */ void i(com.google.android.gms.tasks.k kVar) {
        if (kVar.d(new IOException("TIMEOUT"))) {
            Log.w("Rpc", "No response");
        }
    }

    private final void j(String str, Bundle bundle) {
        synchronized (this.f4708a) {
            com.google.android.gms.tasks.k<Bundle> kVarRemove = this.f4708a.remove(str);
            if (kVarRemove != null) {
                kVarRemove.c(bundle);
            } else {
                String strValueOf = String.valueOf(str);
                Log.w("Rpc", strValueOf.length() != 0 ? "Missing callback for ".concat(strValueOf) : new String("Missing callback for "));
            }
        }
    }

    private static boolean l(Bundle bundle) {
        return bundle != null && bundle.containsKey("google.messenger");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cf  */
    private final com.google.android.gms.tasks.j<Bundle> m(Bundle bundle) {
        final String strE = e();
        final com.google.android.gms.tasks.k<Bundle> kVar = new com.google.android.gms.tasks.k<>();
        synchronized (this.f4708a) {
            this.f4708a.put(strE, kVar);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f4710c.a() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        f(this.f4709b, intent);
        StringBuilder sb = new StringBuilder(String.valueOf(strE).length() + 5);
        sb.append("|ID|");
        sb.append(strE);
        sb.append("|");
        intent.putExtra("kid", sb.toString());
        if (Log.isLoggable("Rpc", 3)) {
            String strValueOf = String.valueOf(intent.getExtras());
            StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf).length() + 8);
            sb2.append("Sending ");
            sb2.append(strValueOf);
            Log.d("Rpc", sb2.toString());
        }
        intent.putExtra("google.messenger", this.f4712e);
        if (this.f4713f != null || this.g != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f4713f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.g.b(messageObtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
                if (this.f4710c.a() == 2) {
                    this.f4709b.sendBroadcast(intent);
                } else {
                    this.f4709b.startService(intent);
                }
            }
        } else if (this.f4710c.a() == 2) {
            this.f4709b.sendBroadcast(intent);
        } else {
            this.f4709b.startService(intent);
        }
        final ScheduledFuture<?> scheduledFutureSchedule = this.f4711d.schedule(new Runnable(kVar) { // from class: com.google.android.gms.cloudmessaging.v

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final com.google.android.gms.tasks.k f4742f;

            {
                this.f4742f = kVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                c.i(this.f4742f);
            }
        }, 30L, TimeUnit.SECONDS);
        kVar.a().c(j, new com.google.android.gms.tasks.e(this, strE, scheduledFutureSchedule) { // from class: com.google.android.gms.cloudmessaging.y

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final c f4746a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f4747b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final ScheduledFuture f4748c;

            {
                this.f4746a = this;
                this.f4747b = strE;
                this.f4748c = scheduledFutureSchedule;
            }

            @Override // com.google.android.gms.tasks.e
            public final void onComplete(com.google.android.gms.tasks.j jVar) {
                this.f4746a.k(this.f4747b, this.f4748c, jVar);
            }
        });
        return kVar.a();
    }

    public com.google.android.gms.tasks.j<Bundle> a(final Bundle bundle) {
        if (this.f4710c.c() >= 12000000) {
            return g.c(this.f4709b).f(1, bundle).k(j, u.f4741a);
        }
        return !(this.f4710c.a() != 0) ? com.google.android.gms.tasks.m.e(new IOException("MISSING_INSTANCEID_SERVICE")) : m(bundle).m(j, new com.google.android.gms.tasks.c(this, bundle) { // from class: com.google.android.gms.cloudmessaging.w

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final c f4743a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Bundle f4744b;

            {
                this.f4743a = this;
                this.f4744b = bundle;
            }

            @Override // com.google.android.gms.tasks.c
            public final Object then(com.google.android.gms.tasks.j jVar) {
                return this.f4743a.d(this.f4744b, jVar);
            }
        });
    }

    final /* synthetic */ com.google.android.gms.tasks.j d(Bundle bundle, com.google.android.gms.tasks.j jVar) throws Exception {
        return (jVar.s() && l((Bundle) jVar.o())) ? m(bundle).u(j, x.f4745a) : jVar;
    }

    final /* synthetic */ void k(String str, ScheduledFuture scheduledFuture, com.google.android.gms.tasks.j jVar) {
        synchronized (this.f4708a) {
            this.f4708a.remove(str);
        }
        scheduledFuture.cancel(false);
    }
}
