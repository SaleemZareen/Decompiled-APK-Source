package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: NotificationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f1461a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IconCompat f1462b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final l[] f1463c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final l[] f1464d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f1465e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f1466f;
        private final int g;
        private final boolean h;

        @Deprecated
        public int i;
        public CharSequence j;
        public PendingIntent k;

        public a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i != 0 ? IconCompat.b(null, BuildConfig.FLAVOR, i) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.k;
        }

        public boolean b() {
            return this.f1465e;
        }

        public l[] c() {
            return this.f1464d;
        }

        public Bundle d() {
            return this.f1461a;
        }

        public IconCompat e() {
            int i;
            if (this.f1462b == null && (i = this.i) != 0) {
                this.f1462b = IconCompat.b(null, BuildConfig.FLAVOR, i);
            }
            return this.f1462b;
        }

        public l[] f() {
            return this.f1463c;
        }

        public int g() {
            return this.g;
        }

        public boolean h() {
            return this.f1466f;
        }

        public CharSequence i() {
            return this.j;
        }

        public boolean j() {
            return this.h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, l[] lVarArr, l[] lVarArr2, boolean z, int i, boolean z2, boolean z3) {
            this.f1466f = true;
            this.f1462b = iconCompat;
            if (iconCompat != null && iconCompat.g() == 2) {
                this.i = iconCompat.c();
            }
            this.j = e.d(charSequence);
            this.k = pendingIntent;
            this.f1461a = bundle == null ? new Bundle() : bundle;
            this.f1463c = lVarArr;
            this.f1464d = lVarArr2;
            this.f1465e = z;
            this.g = i;
            this.f1466f = z2;
            this.h = z3;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class b extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f1467e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Bitmap f1468f;
        private boolean g;

        @Override // androidx.core.app.i.f
        public void b(h hVar) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.BigPictureStyle bigPictureStyleBigPicture = new Notification.BigPictureStyle(hVar.a()).setBigContentTitle(this.f1477b).bigPicture(this.f1467e);
                if (this.g) {
                    bigPictureStyleBigPicture.bigLargeIcon(this.f1468f);
                }
                if (this.f1479d) {
                    bigPictureStyleBigPicture.setSummaryText(this.f1478c);
                }
            }
        }

        public b g(Bitmap bitmap) {
            this.f1468f = bitmap;
            this.g = true;
            return this;
        }

        public b h(Bitmap bitmap) {
            this.f1467e = bitmap;
            return this;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class c extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CharSequence f1469e;

        @Override // androidx.core.app.i.f
        public void b(h hVar) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(hVar.a()).setBigContentTitle(this.f1477b).bigText(this.f1469e);
                if (this.f1479d) {
                    bigTextStyleBigText.setSummaryText(this.f1478c);
                }
            }
        }

        public c g(CharSequence charSequence) {
            this.f1469e = e.d(charSequence);
            return this;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static final class d {
        public static Notification.BubbleMetadata b(d dVar) {
            if (dVar == null) {
                return null;
            }
            new Notification.BubbleMetadata.Builder();
            dVar.a();
            throw null;
        }

        public boolean a() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected e f1476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        CharSequence f1477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f1478c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f1479d = false;

        public void a(Bundle bundle) {
        }

        public abstract void b(h hVar);

        public RemoteViews c(h hVar) {
            return null;
        }

        public RemoteViews d(h hVar) {
            return null;
        }

        public RemoteViews e(h hVar) {
            return null;
        }

        public void f(e eVar) {
            if (this.f1476a != eVar) {
                this.f1476a = eVar;
                if (eVar != null) {
                    eVar.w(this);
                }
            }
        }
    }

    public static Bundle a(Notification notification) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            return notification.extras;
        }
        if (i >= 16) {
            return k.c(notification);
        }
        return null;
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class e {
        String A;
        Bundle B;
        int C;
        int D;
        Notification E;
        RemoteViews F;
        RemoteViews G;
        RemoteViews H;
        String I;
        int J;
        String K;
        long L;
        int M;
        boolean N;
        d O;
        Notification P;
        boolean Q;

        @Deprecated
        public ArrayList<String> R;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f1470a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<a> f1471b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ArrayList<a> f1472c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        CharSequence f1473d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CharSequence f1474e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        PendingIntent f1475f;
        PendingIntent g;
        RemoteViews h;
        Bitmap i;
        CharSequence j;
        int k;
        int l;
        boolean m;
        boolean n;
        f o;
        CharSequence p;
        CharSequence[] q;
        int r;
        int s;
        boolean t;
        String u;
        boolean v;
        String w;
        boolean x;
        boolean y;
        boolean z;

        public e(Context context, String str) {
            this.f1471b = new ArrayList<>();
            this.f1472c = new ArrayList<>();
            this.m = true;
            this.x = false;
            this.C = 0;
            this.D = 0;
            this.J = 0;
            this.M = 0;
            Notification notification = new Notification();
            this.P = notification;
            this.f1470a = context;
            this.I = str;
            notification.when = System.currentTimeMillis();
            this.P.audioStreamType = -1;
            this.l = 0;
            this.R = new ArrayList<>();
            this.N = true;
        }

        protected static CharSequence d(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private Bitmap e(Bitmap bitmap) {
            if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
                return bitmap;
            }
            Resources resources = this.f1470a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(a.h.b.f308b);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(a.h.b.f307a);
            if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
                return bitmap;
            }
            double d2 = dimensionPixelSize;
            double dMax = Math.max(1, bitmap.getWidth());
            Double.isNaN(d2);
            Double.isNaN(dMax);
            double d3 = d2 / dMax;
            double d4 = dimensionPixelSize2;
            double dMax2 = Math.max(1, bitmap.getHeight());
            Double.isNaN(d4);
            Double.isNaN(dMax2);
            double dMin = Math.min(d3, d4 / dMax2);
            double width = bitmap.getWidth();
            Double.isNaN(width);
            int iCeil = (int) Math.ceil(width * dMin);
            double height = bitmap.getHeight();
            Double.isNaN(height);
            return Bitmap.createScaledBitmap(bitmap, iCeil, (int) Math.ceil(height * dMin), true);
        }

        private void n(int i, boolean z) {
            if (z) {
                Notification notification = this.P;
                notification.flags = i | notification.flags;
            } else {
                Notification notification2 = this.P;
                notification2.flags = (i ^ (-1)) & notification2.flags;
            }
        }

        public e A(long j) {
            this.P.when = j;
            return this;
        }

        public e a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f1471b.add(new a(i, charSequence, pendingIntent));
            return this;
        }

        public Notification b() {
            return new j(this).c();
        }

        public Bundle c() {
            if (this.B == null) {
                this.B = new Bundle();
            }
            return this.B;
        }

        public e f(boolean z) {
            n(16, z);
            return this;
        }

        public e g(String str) {
            this.I = str;
            return this;
        }

        public e h(int i) {
            this.C = i;
            return this;
        }

        public e i(PendingIntent pendingIntent) {
            this.f1475f = pendingIntent;
            return this;
        }

        public e j(CharSequence charSequence) {
            this.f1474e = d(charSequence);
            return this;
        }

        public e k(CharSequence charSequence) {
            this.f1473d = d(charSequence);
            return this;
        }

        public e l(int i) {
            Notification notification = this.P;
            notification.defaults = i;
            if ((i & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public e m(PendingIntent pendingIntent) {
            this.P.deleteIntent = pendingIntent;
            return this;
        }

        public e o(Bitmap bitmap) {
            this.i = e(bitmap);
            return this;
        }

        public e p(int i, int i2, int i3) {
            Notification notification = this.P;
            notification.ledARGB = i;
            notification.ledOnMS = i2;
            notification.ledOffMS = i3;
            notification.flags = ((i2 == 0 || i3 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public e q(boolean z) {
            this.x = z;
            return this;
        }

        public e r(int i) {
            this.k = i;
            return this;
        }

        public e s(int i) {
            this.l = i;
            return this;
        }

        public e t(boolean z) {
            this.m = z;
            return this;
        }

        public e u(int i) {
            this.P.icon = i;
            return this;
        }

        public e v(Uri uri) {
            Notification notification = this.P;
            notification.sound = uri;
            notification.audioStreamType = -1;
            if (Build.VERSION.SDK_INT >= 21) {
                notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            }
            return this;
        }

        public e w(f fVar) {
            if (this.o != fVar) {
                this.o = fVar;
                if (fVar != null) {
                    fVar.f(this);
                }
            }
            return this;
        }

        public e x(CharSequence charSequence) {
            this.P.tickerText = d(charSequence);
            return this;
        }

        public e y(long[] jArr) {
            this.P.vibrate = jArr;
            return this;
        }

        public e z(int i) {
            this.D = i;
            return this;
        }

        @Deprecated
        public e(Context context) {
            this(context, null);
        }
    }
}
