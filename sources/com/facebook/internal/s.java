package com.facebook.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: NativeProtocol.java */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3851a = "com.facebook.internal.s";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<f> f3852b = f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<f> f3853c = e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicBoolean f3854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List<Integer> f3855e;

    /* JADX INFO: compiled from: NativeProtocol.java */
    static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Iterator it = s.f3852b.iterator();
                while (it.hasNext()) {
                    ((f) it.next()).b(true);
                }
                s.f3854d.set(false);
            } catch (Throwable th) {
                s.f3854d.set(false);
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: NativeProtocol.java */
    private static class b extends f {
        private b() {
            super(null);
        }

        @Override // com.facebook.internal.s.f
        protected String d() {
            return null;
        }

        @Override // com.facebook.internal.s.f
        protected String e() {
            return "com.facebook.arstudio.player";
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: NativeProtocol.java */
    private static class c extends f {
        private c() {
            super(null);
        }

        @Override // com.facebook.internal.s.f
        protected String d() {
            return "com.facebook.lite.platform.LoginGDPDialogActivity";
        }

        @Override // com.facebook.internal.s.f
        protected String e() {
            return "com.facebook.lite";
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: NativeProtocol.java */
    private static class d extends f {
        private d() {
            super(null);
        }

        @Override // com.facebook.internal.s.f
        protected String d() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // com.facebook.internal.s.f
        protected String e() {
            return "com.facebook.katana";
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: NativeProtocol.java */
    private static class e extends f {
        private e() {
            super(null);
        }

        @Override // com.facebook.internal.s.f
        protected String d() {
            return null;
        }

        @Override // com.facebook.internal.s.f
        protected String e() {
            return "com.facebook.orca";
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: NativeProtocol.java */
    private static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TreeSet<Integer> f3856a;

        private f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:8:0x000d A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000d), top: B:14:0x0003 }] */
        public synchronized void b(boolean z) {
            if (z) {
                this.f3856a = s.o(this);
            } else {
                TreeSet<Integer> treeSet = this.f3856a;
                if (treeSet == null || treeSet.isEmpty()) {
                    this.f3856a = s.o(this);
                }
            }
        }

        public TreeSet<Integer> c() {
            TreeSet<Integer> treeSet = this.f3856a;
            if (treeSet == null || treeSet.isEmpty()) {
                b(false);
            }
            return this.f3856a;
        }

        protected abstract String d();

        protected abstract String e();

        /* synthetic */ f(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: NativeProtocol.java */
    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3857a;

        private g() {
        }

        public static g a(f fVar, int i) {
            g gVar = new g();
            gVar.f3857a = i;
            return gVar;
        }

        public static g b() {
            g gVar = new g();
            gVar.f3857a = -1;
            return gVar;
        }

        public int c() {
            return this.f3857a;
        }
    }

    /* JADX INFO: compiled from: NativeProtocol.java */
    private static class h extends f {
        private h() {
            super(null);
        }

        @Override // com.facebook.internal.s.f
        protected String d() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // com.facebook.internal.s.f
        protected String e() {
            return "com.facebook.wakizashi";
        }

        /* synthetic */ h(a aVar) {
            this();
        }
    }

    static {
        d();
        f3854d = new AtomicBoolean(false);
        f3855e = Arrays.asList(20170417, 20160327, 20141218, 20141107, 20141028, 20141001, 20140701, 20140324, 20140204, 20131107, 20130618, 20130502, 20121101);
    }

    private static Map<String, List<f>> d() {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new e(null));
        List<f> list = f3852b;
        map.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", list);
        map.put("com.facebook.platform.action.request.FEED_DIALOG", list);
        map.put("com.facebook.platform.action.request.LIKE_DIALOG", list);
        map.put("com.facebook.platform.action.request.APPINVITES_DIALOG", list);
        map.put("com.facebook.platform.action.request.MESSAGE_DIALOG", arrayList);
        map.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", arrayList);
        map.put("com.facebook.platform.action.request.CAMERA_EFFECT", f3853c);
        map.put("com.facebook.platform.action.request.SHARE_STORY", list);
        return map;
    }

    private static List<f> e() {
        ArrayList arrayList = new ArrayList(f());
        arrayList.add(0, new b(null));
        return arrayList;
    }

    private static List<f> f() {
        ArrayList arrayList = new ArrayList();
        a aVar = null;
        arrayList.add(new d(aVar));
        arrayList.add(new h(aVar));
        return arrayList;
    }

    private static Uri g(f fVar) {
        return Uri.parse("content://" + fVar.e() + ".provider.PlatformProvider/versions");
    }

    public static int h(TreeSet<Integer> treeSet, int i, int[] iArr) {
        int length = iArr.length - 1;
        Iterator<Integer> itDescendingIterator = treeSet.descendingIterator();
        int iMax = -1;
        while (itDescendingIterator.hasNext()) {
            int iIntValue = itDescendingIterator.next().intValue();
            iMax = Math.max(iMax, iIntValue);
            while (length >= 0 && iArr[length] > iIntValue) {
                length--;
            }
            if (length < 0) {
                return -1;
            }
            if (iArr[length] == iIntValue) {
                if (length % 2 == 0) {
                    return Math.min(iMax, i);
                }
                return -1;
            }
        }
        return -1;
    }

    public static Bundle i(FacebookException facebookException) {
        if (facebookException == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("error_description", facebookException.toString());
        if (facebookException instanceof FacebookOperationCanceledException) {
            bundle.putString("error_type", "UserCanceled");
        }
        return bundle;
    }

    public static Intent j(Context context, String str, Collection<String> collection, String str2, boolean z, boolean z2, com.facebook.login.a aVar, String str3, String str4) {
        c cVar = new c(null);
        return y(context, k(cVar, str, collection, str2, z, z2, aVar, str3, str4), cVar);
    }

    private static Intent k(f fVar, String str, Collection<String> collection, String str2, boolean z, boolean z2, com.facebook.login.a aVar, String str3, String str4) {
        String strD = fVar.d();
        if (strD == null) {
            return null;
        }
        Intent intentPutExtra = new Intent().setClassName(fVar.e(), strD).putExtra("client_id", str);
        intentPutExtra.putExtra("facebook_sdk_version", com.facebook.h.r());
        if (!x.P(collection)) {
            intentPutExtra.putExtra("scope", TextUtils.join(",", collection));
        }
        if (!x.O(str2)) {
            intentPutExtra.putExtra("e2e", str2);
        }
        intentPutExtra.putExtra("state", str3);
        intentPutExtra.putExtra("response_type", "token,signed_request,graph_domain");
        intentPutExtra.putExtra("return_scopes", "true");
        if (z2) {
            intentPutExtra.putExtra("default_audience", aVar.a());
        }
        intentPutExtra.putExtra("legacy_override", com.facebook.h.o());
        intentPutExtra.putExtra("auth_type", str4);
        return intentPutExtra;
    }

    public static Intent l(Context context) {
        for (f fVar : f3852b) {
            Intent intentZ = z(context, new Intent("com.facebook.platform.PLATFORM_SERVICE").setPackage(fVar.e()).addCategory("android.intent.category.DEFAULT"), fVar);
            if (intentZ != null) {
                return intentZ;
            }
        }
        return null;
    }

    public static Intent m(Intent intent, Bundle bundle, FacebookException facebookException) {
        UUID uuidP = p(intent);
        if (uuidP == null) {
            return null;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", v(intent));
        Bundle bundle2 = new Bundle();
        bundle2.putString("action_id", uuidP.toString());
        if (facebookException != null) {
            bundle2.putBundle("error", i(facebookException));
        }
        intent2.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle2);
        if (bundle != null) {
            intent2.putExtra("com.facebook.platform.protocol.RESULT_ARGS", bundle);
        }
        return intent2;
    }

    public static Intent n(Context context, String str, Collection<String> collection, String str2, boolean z, boolean z2, com.facebook.login.a aVar, String str3, String str4) {
        for (f fVar : f3852b) {
            Intent intentY = y(context, k(fVar, str, collection, str2, z, z2, aVar, str3, str4), fVar);
            if (intentY != null) {
                return intentY;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TreeSet<Integer> o(f fVar) {
        ProviderInfo providerInfoResolveContentProvider;
        TreeSet<Integer> treeSet = new TreeSet<>();
        ContentResolver contentResolver = com.facebook.h.e().getContentResolver();
        String[] strArr = {"version"};
        Uri uriG = g(fVar);
        Cursor cursorQuery = null;
        try {
            try {
                providerInfoResolveContentProvider = com.facebook.h.e().getPackageManager().resolveContentProvider(fVar.e() + ".provider.PlatformProvider", 0);
            } catch (RuntimeException e2) {
                Log.e(f3851a, "Failed to query content resolver.", e2);
                providerInfoResolveContentProvider = null;
            }
            if (providerInfoResolveContentProvider != null) {
                try {
                    cursorQuery = contentResolver.query(uriG, strArr, null, null, null);
                } catch (IllegalArgumentException | NullPointerException | SecurityException unused) {
                    Log.e(f3851a, "Failed to query content resolver.");
                }
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        treeSet.add(Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("version"))));
                    }
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return treeSet;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public static UUID p(Intent intent) {
        String stringExtra;
        if (intent == null) {
            return null;
        }
        if (w(v(intent))) {
            Bundle bundleExtra = intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
            stringExtra = bundleExtra != null ? bundleExtra.getString("action_id") : null;
        } else {
            stringExtra = intent.getStringExtra("com.facebook.platform.protocol.CALL_ID");
        }
        if (stringExtra == null) {
            return null;
        }
        try {
            return UUID.fromString(stringExtra);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static FacebookException q(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        String string = bundle.getString("error_type");
        if (string == null) {
            string = bundle.getString("com.facebook.platform.status.ERROR_TYPE");
        }
        String string2 = bundle.getString("error_description");
        if (string2 == null) {
            string2 = bundle.getString("com.facebook.platform.status.ERROR_DESCRIPTION");
        }
        return (string == null || !string.equalsIgnoreCase("UserCanceled")) ? new FacebookException(string2) : new FacebookOperationCanceledException(string2);
    }

    private static g r(List<f> list, int[] iArr) {
        x();
        if (list == null) {
            return g.b();
        }
        for (f fVar : list) {
            int iH = h(fVar.c(), t(), iArr);
            if (iH != -1) {
                return g.a(fVar, iH);
            }
        }
        return g.b();
    }

    public static int s(int i) {
        return r(f3852b, new int[]{i}).c();
    }

    public static final int t() {
        return f3855e.get(0).intValue();
    }

    public static Bundle u(Intent intent) {
        return !w(v(intent)) ? intent.getExtras() : intent.getBundleExtra("com.facebook.platform.protocol.METHOD_ARGS");
    }

    public static int v(Intent intent) {
        return intent.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
    }

    public static boolean w(int i) {
        return f3855e.contains(Integer.valueOf(i)) && i >= 20140701;
    }

    public static void x() {
        if (f3854d.compareAndSet(false, true)) {
            com.facebook.h.m().execute(new a());
        }
    }

    static Intent y(Context context, Intent intent, f fVar) {
        ResolveInfo resolveInfoResolveActivity;
        if (intent == null || (resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 0)) == null || !com.facebook.internal.h.b(context, resolveInfoResolveActivity.activityInfo.packageName)) {
            return null;
        }
        return intent;
    }

    static Intent z(Context context, Intent intent, f fVar) {
        ResolveInfo resolveInfoResolveService;
        if (intent == null || (resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0)) == null || !com.facebook.internal.h.b(context, resolveInfoResolveService.serviceInfo.packageName)) {
            return null;
        }
        return intent;
    }
}
