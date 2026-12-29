package androidx.core.app;

import android.app.Notification;
import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: NotificationCompatBuilder.java */
/* JADX INFO: loaded from: classes.dex */
class j implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Notification.Builder f1480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i.e f1481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RemoteViews f1482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RemoteViews f1483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<Bundle> f1484e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f1485f = new Bundle();
    private int g;
    private RemoteViews h;

    j(i.e eVar) {
        ArrayList<String> arrayList;
        this.f1481b = eVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            this.f1480a = new Notification.Builder(eVar.f1470a, eVar.I);
        } else {
            this.f1480a = new Notification.Builder(eVar.f1470a);
        }
        Notification notification = eVar.P;
        this.f1480a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.h).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f1473d).setContentText(eVar.f1474e).setContentInfo(eVar.j).setContentIntent(eVar.f1475f).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.g, (notification.flags & 128) != 0).setLargeIcon(eVar.i).setNumber(eVar.k).setProgress(eVar.r, eVar.s, eVar.t);
        if (i < 21) {
            this.f1480a.setSound(notification.sound, notification.audioStreamType);
        }
        if (i >= 16) {
            this.f1480a.setSubText(eVar.p).setUsesChronometer(eVar.n).setPriority(eVar.l);
            Iterator<i.a> it = eVar.f1471b.iterator();
            while (it.hasNext()) {
                b(it.next());
            }
            Bundle bundle = eVar.B;
            if (bundle != null) {
                this.f1485f.putAll(bundle);
            }
            if (Build.VERSION.SDK_INT < 20) {
                if (eVar.x) {
                    this.f1485f.putBoolean("android.support.localOnly", true);
                }
                String str = eVar.u;
                if (str != null) {
                    this.f1485f.putString("android.support.groupKey", str);
                    if (eVar.v) {
                        this.f1485f.putBoolean("android.support.isGroupSummary", true);
                    } else {
                        this.f1485f.putBoolean("android.support.useSideChannel", true);
                    }
                }
                String str2 = eVar.w;
                if (str2 != null) {
                    this.f1485f.putString("android.support.sortKey", str2);
                }
            }
            this.f1482c = eVar.F;
            this.f1483d = eVar.G;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 19) {
            this.f1480a.setShowWhen(eVar.m);
            if (i2 < 21 && (arrayList = eVar.R) != null && !arrayList.isEmpty()) {
                Bundle bundle2 = this.f1485f;
                ArrayList<String> arrayList2 = eVar.R;
                bundle2.putStringArray("android.people", (String[]) arrayList2.toArray(new String[arrayList2.size()]));
            }
        }
        if (i2 >= 20) {
            this.f1480a.setLocalOnly(eVar.x).setGroup(eVar.u).setGroupSummary(eVar.v).setSortKey(eVar.w);
            this.g = eVar.M;
        }
        if (i2 >= 21) {
            this.f1480a.setCategory(eVar.A).setColor(eVar.C).setVisibility(eVar.D).setPublicVersion(eVar.E).setSound(notification.sound, notification.audioAttributes);
            Iterator<String> it2 = eVar.R.iterator();
            while (it2.hasNext()) {
                this.f1480a.addPerson(it2.next());
            }
            this.h = eVar.H;
            if (eVar.f1472c.size() > 0) {
                Bundle bundle3 = eVar.c().getBundle("android.car.EXTENSIONS");
                bundle3 = bundle3 == null ? new Bundle() : bundle3;
                Bundle bundle4 = new Bundle();
                for (int i3 = 0; i3 < eVar.f1472c.size(); i3++) {
                    bundle4.putBundle(Integer.toString(i3), k.b(eVar.f1472c.get(i3)));
                }
                bundle3.putBundle("invisible_actions", bundle4);
                eVar.c().putBundle("android.car.EXTENSIONS", bundle3);
                this.f1485f.putBundle("android.car.EXTENSIONS", bundle3);
            }
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 24) {
            this.f1480a.setExtras(eVar.B).setRemoteInputHistory(eVar.q);
            RemoteViews remoteViews = eVar.F;
            if (remoteViews != null) {
                this.f1480a.setCustomContentView(remoteViews);
            }
            RemoteViews remoteViews2 = eVar.G;
            if (remoteViews2 != null) {
                this.f1480a.setCustomBigContentView(remoteViews2);
            }
            RemoteViews remoteViews3 = eVar.H;
            if (remoteViews3 != null) {
                this.f1480a.setCustomHeadsUpContentView(remoteViews3);
            }
        }
        if (i4 >= 26) {
            this.f1480a.setBadgeIconType(eVar.J).setShortcutId(eVar.K).setTimeoutAfter(eVar.L).setGroupAlertBehavior(eVar.M);
            if (eVar.z) {
                this.f1480a.setColorized(eVar.y);
            }
            if (!TextUtils.isEmpty(eVar.I)) {
                this.f1480a.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i4 >= 29) {
            this.f1480a.setAllowSystemGeneratedContextualActions(eVar.N);
            this.f1480a.setBubbleMetadata(i.d.b(eVar.O));
        }
        if (eVar.Q) {
            if (this.f1481b.v) {
                this.g = 2;
            } else {
                this.g = 1;
            }
            this.f1480a.setVibrate(null);
            this.f1480a.setSound(null);
            int i5 = notification.defaults & (-2);
            notification.defaults = i5;
            int i6 = i5 & (-3);
            notification.defaults = i6;
            this.f1480a.setDefaults(i6);
            if (i4 >= 26) {
                if (TextUtils.isEmpty(this.f1481b.u)) {
                    this.f1480a.setGroup("silent");
                }
                this.f1480a.setGroupAlertBehavior(this.g);
            }
        }
    }

    private void b(i.a aVar) {
        int i = Build.VERSION.SDK_INT;
        if (i < 20) {
            if (i >= 16) {
                this.f1484e.add(k.f(this.f1480a, aVar));
                return;
            }
            return;
        }
        IconCompat iconCompatE = aVar.e();
        Notification.Action.Builder builder = i >= 23 ? new Notification.Action.Builder(iconCompatE != null ? iconCompatE.n() : null, aVar.i(), aVar.a()) : new Notification.Action.Builder(iconCompatE != null ? iconCompatE.c() : 0, aVar.i(), aVar.a());
        if (aVar.f() != null) {
            for (RemoteInput remoteInput : l.b(aVar.f())) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle = aVar.d() != null ? new Bundle(aVar.d()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            builder.setAllowGeneratedReplies(aVar.b());
        }
        bundle.putInt("android.support.action.semanticAction", aVar.g());
        if (i2 >= 28) {
            builder.setSemanticAction(aVar.g());
        }
        if (i2 >= 29) {
            builder.setContextual(aVar.j());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.h());
        builder.addExtras(bundle);
        this.f1480a.addAction(builder.build());
    }

    private void e(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        int i = notification.defaults & (-2);
        notification.defaults = i;
        notification.defaults = i & (-3);
    }

    @Override // androidx.core.app.h
    public Notification.Builder a() {
        return this.f1480a;
    }

    public Notification c() {
        Bundle bundleA;
        RemoteViews remoteViewsE;
        RemoteViews remoteViewsC;
        i.f fVar = this.f1481b.o;
        if (fVar != null) {
            fVar.b(this);
        }
        RemoteViews remoteViewsD = fVar != null ? fVar.d(this) : null;
        Notification notificationD = d();
        if (remoteViewsD != null) {
            notificationD.contentView = remoteViewsD;
        } else {
            RemoteViews remoteViews = this.f1481b.F;
            if (remoteViews != null) {
                notificationD.contentView = remoteViews;
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 16 && fVar != null && (remoteViewsC = fVar.c(this)) != null) {
            notificationD.bigContentView = remoteViewsC;
        }
        if (i >= 21 && fVar != null && (remoteViewsE = this.f1481b.o.e(this)) != null) {
            notificationD.headsUpContentView = remoteViewsE;
        }
        if (i >= 16 && fVar != null && (bundleA = i.a(notificationD)) != null) {
            fVar.a(bundleA);
        }
        return notificationD;
    }

    protected Notification d() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            return this.f1480a.build();
        }
        if (i >= 24) {
            Notification notificationBuild = this.f1480a.build();
            if (this.g != 0) {
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) != 0 && this.g == 2) {
                    e(notificationBuild);
                }
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) == 0 && this.g == 1) {
                    e(notificationBuild);
                }
            }
            return notificationBuild;
        }
        if (i >= 21) {
            this.f1480a.setExtras(this.f1485f);
            Notification notificationBuild2 = this.f1480a.build();
            RemoteViews remoteViews = this.f1482c;
            if (remoteViews != null) {
                notificationBuild2.contentView = remoteViews;
            }
            RemoteViews remoteViews2 = this.f1483d;
            if (remoteViews2 != null) {
                notificationBuild2.bigContentView = remoteViews2;
            }
            RemoteViews remoteViews3 = this.h;
            if (remoteViews3 != null) {
                notificationBuild2.headsUpContentView = remoteViews3;
            }
            if (this.g != 0) {
                if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & 512) != 0 && this.g == 2) {
                    e(notificationBuild2);
                }
                if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & 512) == 0 && this.g == 1) {
                    e(notificationBuild2);
                }
            }
            return notificationBuild2;
        }
        if (i >= 20) {
            this.f1480a.setExtras(this.f1485f);
            Notification notificationBuild3 = this.f1480a.build();
            RemoteViews remoteViews4 = this.f1482c;
            if (remoteViews4 != null) {
                notificationBuild3.contentView = remoteViews4;
            }
            RemoteViews remoteViews5 = this.f1483d;
            if (remoteViews5 != null) {
                notificationBuild3.bigContentView = remoteViews5;
            }
            if (this.g != 0) {
                if (notificationBuild3.getGroup() != null && (notificationBuild3.flags & 512) != 0 && this.g == 2) {
                    e(notificationBuild3);
                }
                if (notificationBuild3.getGroup() != null && (notificationBuild3.flags & 512) == 0 && this.g == 1) {
                    e(notificationBuild3);
                }
            }
            return notificationBuild3;
        }
        if (i >= 19) {
            SparseArray<Bundle> sparseArrayA = k.a(this.f1484e);
            if (sparseArrayA != null) {
                this.f1485f.putSparseParcelableArray("android.support.actionExtras", sparseArrayA);
            }
            this.f1480a.setExtras(this.f1485f);
            Notification notificationBuild4 = this.f1480a.build();
            RemoteViews remoteViews6 = this.f1482c;
            if (remoteViews6 != null) {
                notificationBuild4.contentView = remoteViews6;
            }
            RemoteViews remoteViews7 = this.f1483d;
            if (remoteViews7 != null) {
                notificationBuild4.bigContentView = remoteViews7;
            }
            return notificationBuild4;
        }
        if (i < 16) {
            return this.f1480a.getNotification();
        }
        Notification notificationBuild5 = this.f1480a.build();
        Bundle bundleA = i.a(notificationBuild5);
        Bundle bundle = new Bundle(this.f1485f);
        for (String str : this.f1485f.keySet()) {
            if (bundleA.containsKey(str)) {
                bundle.remove(str);
            }
        }
        bundleA.putAll(bundle);
        SparseArray<Bundle> sparseArrayA2 = k.a(this.f1484e);
        if (sparseArrayA2 != null) {
            i.a(notificationBuild5).putSparseParcelableArray("android.support.actionExtras", sparseArrayA2);
        }
        RemoteViews remoteViews8 = this.f1482c;
        if (remoteViews8 != null) {
            notificationBuild5.contentView = remoteViews8;
        }
        RemoteViews remoteViews9 = this.f1483d;
        if (remoteViews9 != null) {
            notificationBuild5.bigContentView = remoteViews9;
        }
        return notificationBuild5;
    }
}
