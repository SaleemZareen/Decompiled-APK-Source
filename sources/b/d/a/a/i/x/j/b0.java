package b.d.a.a.i.x.j;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: SQLiteEventStore.java */
/* JADX INFO: loaded from: classes.dex */
public class b0 implements b.d.a.a.i.x.j.c, com.google.android.datatransport.runtime.synchronization.a {
    private static final b.d.a.a.b j = b.d.a.a.b.b("proto");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h0 f2375f;
    private final b.d.a.a.i.y.a g;
    private final b.d.a.a.i.y.a h;
    private final b.d.a.a.i.x.j.d i;

    /* JADX INFO: compiled from: SQLiteEventStore.java */
    interface b<T, U> {
        U apply(T t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SQLiteEventStore.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f2376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f2377b;

        private c(String str, String str2) {
            this.f2376a = str;
            this.f2377b = str2;
        }
    }

    /* JADX INFO: compiled from: SQLiteEventStore.java */
    interface d<T> {
        T a();
    }

    b0(b.d.a.a.i.y.a aVar, b.d.a.a.i.y.a aVar2, b.d.a.a.i.x.j.d dVar, h0 h0Var) {
        this.f2375f = h0Var;
        this.g = aVar;
        this.h = aVar2;
        this.i = dVar;
    }

    static /* synthetic */ List D(SQLiteDatabase sQLiteDatabase) {
        return (List) b0(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), t.a());
    }

    static /* synthetic */ List E(b0 b0Var, b.d.a.a.i.m mVar, SQLiteDatabase sQLiteDatabase) {
        List<i> listQ = b0Var.Q(sQLiteDatabase, mVar);
        b0Var.m(listQ, b0Var.R(sQLiteDatabase, listQ));
        return listQ;
    }

    static /* synthetic */ Object F(b0 b0Var, List list, b.d.a.a.i.m mVar, Cursor cursor) {
        while (cursor.moveToNext()) {
            long j2 = cursor.getLong(0);
            boolean z = cursor.getInt(7) != 0;
            b.d.a.a.i.h.a aVarA = b.d.a.a.i.h.a();
            aVarA.j(cursor.getString(1));
            aVarA.i(cursor.getLong(2));
            aVarA.k(cursor.getLong(3));
            if (z) {
                aVarA.h(new b.d.a.a.i.g(W(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarA.h(new b.d.a.a.i.g(W(cursor.getString(4)), b0Var.T(j2)));
            }
            if (!cursor.isNull(6)) {
                aVarA.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(i.a(j2, mVar, aVarA.d()));
        }
        return null;
    }

    static /* synthetic */ Object I(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j2 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j2));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j2), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    static /* synthetic */ Long K(b0 b0Var, b.d.a.a.i.m mVar, b.d.a.a.i.h hVar, SQLiteDatabase sQLiteDatabase) {
        if (b0Var.k()) {
            return -1L;
        }
        long jD = b0Var.d(sQLiteDatabase, mVar);
        int iE = b0Var.i.e();
        byte[] bArrA = hVar.e().a();
        boolean z = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jD));
        contentValues.put("transport_name", hVar.j());
        contentValues.put("timestamp_ms", Long.valueOf(hVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(hVar.k()));
        contentValues.put("payload_encoding", hVar.e().b().a());
        contentValues.put("code", hVar.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z));
        contentValues.put("payload", z ? bArrA : new byte[0]);
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z) {
            double length = bArrA.length;
            double d2 = iE;
            Double.isNaN(length);
            Double.isNaN(d2);
            int iCeil = (int) Math.ceil(length / d2);
            for (int i = 1; i <= iCeil; i++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, (i - 1) * iE, Math.min(i * iE, bArrA.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry<String, String> entry : hVar.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", entry.getKey());
            contentValues3.put("value", entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    static /* synthetic */ byte[] M(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            byte[] bArr2 = (byte[]) arrayList.get(i);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    static /* synthetic */ Object N(String str, SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement(str).execute();
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    static /* synthetic */ Object P(long j2, b.d.a.a.i.m mVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j2));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{mVar.b(), String.valueOf(b.d.a.a.i.z.a.a(mVar.d()))}) < 1) {
            contentValues.put("backend_name", mVar.b());
            contentValues.put("priority", Integer.valueOf(b.d.a.a.i.z.a.a(mVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    private List<i> Q(SQLiteDatabase sQLiteDatabase, b.d.a.a.i.m mVar) {
        ArrayList arrayList = new ArrayList();
        Long lI = i(sQLiteDatabase, mVar);
        if (lI == null) {
            return arrayList;
        }
        b0(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lI.toString()}, null, null, null, String.valueOf(this.i.d())), n.a(this, arrayList, mVar));
        return arrayList;
    }

    private Map<Long, Set<c>> R(SQLiteDatabase sQLiteDatabase, List<i> list) {
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).c());
            if (i < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        b0(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), p.a(map));
        return map;
    }

    private static byte[] S(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private byte[] T(long j2) {
        return (byte[]) b0(f().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j2)}, null, null, "sequence_num"), o.a());
    }

    private <T> T V(d<T> dVar, b<Throwable, T> bVar) {
        long jA = this.h.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e2) {
                if (this.h.a() >= ((long) this.i.b()) + jA) {
                    return bVar.apply(e2);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    private static b.d.a.a.b W(String str) {
        return str == null ? j : b.d.a.a.b.b(str);
    }

    private static String a0(Iterable<i> iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator<i> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(it.next().c());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    private void b(SQLiteDatabase sQLiteDatabase) {
        V(q.b(sQLiteDatabase), r.a());
    }

    static <T> T b0(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    private long d(SQLiteDatabase sQLiteDatabase, b.d.a.a.i.m mVar) {
        Long lI = i(sQLiteDatabase, mVar);
        if (lI != null) {
            return lI.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", mVar.b());
        contentValues.put("priority", Integer.valueOf(b.d.a.a.i.z.a.a(mVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (mVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(mVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    private long g() {
        return f().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    private long h() {
        return f().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    private Long i(SQLiteDatabase sQLiteDatabase, b.d.a.a.i.m mVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(mVar.b(), String.valueOf(b.d.a.a.i.z.a.a(mVar.d()))));
        if (mVar.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(mVar.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) b0(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), x.a());
    }

    private boolean k() {
        return g() * h() >= this.i.f();
    }

    private List<i> m(List<i> list, Map<Long, Set<c>> map) {
        ListIterator<i> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            i next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.c()))) {
                b.d.a.a.i.h.a aVarL = next.b().l();
                for (c cVar : map.get(Long.valueOf(next.c()))) {
                    aVarL.c(cVar.f2376a, cVar.f2377b);
                }
                listIterator.set(i.a(next.c(), next.d(), aVarL.d()));
            }
        }
        return list;
    }

    static /* synthetic */ Object o(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    static /* synthetic */ Object p(Throwable th) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th);
    }

    static /* synthetic */ SQLiteDatabase s(Throwable th) {
        throw new SynchronizationException("Timed out while trying to open db.", th);
    }

    static /* synthetic */ Long u(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    static /* synthetic */ Long v(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    static /* synthetic */ Boolean x(b0 b0Var, b.d.a.a.i.m mVar, SQLiteDatabase sQLiteDatabase) {
        Long lI = b0Var.i(sQLiteDatabase, mVar);
        return lI == null ? Boolean.FALSE : (Boolean) b0(b0Var.f().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lI.toString()}), u.a());
    }

    static /* synthetic */ List y(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            b.d.a.a.i.m.a aVarA = b.d.a.a.i.m.a();
            aVarA.b(cursor.getString(1));
            aVarA.d(b.d.a.a.i.z.a.b(cursor.getInt(2)));
            aVarA.c(S(cursor.getString(3)));
            arrayList.add(aVarA.a());
        }
        return arrayList;
    }

    @Override // b.d.a.a.i.x.j.c
    public int B() {
        return ((Integer) j(m.a(this.g.a() - this.i.c()))).intValue();
    }

    @Override // b.d.a.a.i.x.j.c
    public void G(Iterable<i> iterable) {
        if (iterable.iterator().hasNext()) {
            f().compileStatement("DELETE FROM events WHERE _id in " + a0(iterable)).execute();
        }
    }

    @Override // b.d.a.a.i.x.j.c
    public i H0(b.d.a.a.i.m mVar, b.d.a.a.i.h hVar) {
        b.d.a.a.i.v.a.b("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", mVar.d(), hVar.j(), mVar.b());
        long jLongValue = ((Long) j(w.a(this, mVar, hVar))).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return i.a(jLongValue, mVar, hVar);
    }

    @Override // b.d.a.a.i.x.j.c
    public Iterable<b.d.a.a.i.m> J0() {
        return (Iterable) j(l.a());
    }

    @Override // b.d.a.a.i.x.j.c
    public long Z0(b.d.a.a.i.m mVar) {
        return ((Long) b0(f().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{mVar.b(), String.valueOf(b.d.a.a.i.z.a.a(mVar.d()))}), z.a())).longValue();
    }

    @Override // com.google.android.datatransport.runtime.synchronization.a
    public <T> T a(com.google.android.datatransport.runtime.synchronization.a.InterfaceC0171a<T> interfaceC0171a) {
        SQLiteDatabase sQLiteDatabaseF = f();
        b(sQLiteDatabaseF);
        try {
            T tJ = interfaceC0171a.j();
            sQLiteDatabaseF.setTransactionSuccessful();
            return tJ;
        } finally {
            sQLiteDatabaseF.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f2375f.close();
    }

    SQLiteDatabase f() {
        h0 h0Var = this.f2375f;
        h0Var.getClass();
        return (SQLiteDatabase) V(s.b(h0Var), v.a());
    }

    @Override // b.d.a.a.i.x.j.c
    public Iterable<i> f0(b.d.a.a.i.m mVar) {
        return (Iterable) j(k.a(this, mVar));
    }

    <T> T j(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase sQLiteDatabaseF = f();
        sQLiteDatabaseF.beginTransaction();
        try {
            T tApply = bVar.apply(sQLiteDatabaseF);
            sQLiteDatabaseF.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseF.endTransaction();
        }
    }

    @Override // b.d.a.a.i.x.j.c
    public boolean l1(b.d.a.a.i.m mVar) {
        return ((Boolean) j(a0.a(this, mVar))).booleanValue();
    }

    @Override // b.d.a.a.i.x.j.c
    public void t1(Iterable<i> iterable) {
        if (iterable.iterator().hasNext()) {
            j(y.a("UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + a0(iterable)));
        }
    }

    @Override // b.d.a.a.i.x.j.c
    public void u0(b.d.a.a.i.m mVar, long j2) {
        j(j.a(j2, mVar));
    }
}
