package com.orm;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.Log;
import com.orm.dsl.Table;
import com.orm.dsl.Unique;
import com.orm.util.NamingHelper;
import com.orm.util.QueryBuilder;
import com.orm.util.ReflectionUtil;
import com.orm.util.SugarCursor;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public class SugarRecord {
    public static final String SUGAR = "Sugar";
    private Long id = null;

    static class a<E> implements Iterator<E> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Class<E> f11288f;
        Cursor g;

        public a(Class<E> cls, Cursor cursor) {
            this.f11288f = cls;
            this.g = cursor;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Cursor cursor = this.g;
            return (cursor == null || cursor.isClosed() || this.g.isAfterLast()) ? false : true;
        }

        @Override // java.util.Iterator
        public E next() {
            Cursor cursor = this.g;
            if (cursor == null || cursor.isAfterLast()) {
                throw new NoSuchElementException();
            }
            if (this.g.isBeforeFirst()) {
                this.g.moveToFirst();
            }
            E eNewInstance = null;
            try {
                eNewInstance = this.f11288f.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                SugarRecord.inflate(this.g, eNewInstance, SugarContext.c().b());
            } catch (Exception e2) {
                e2.printStackTrace();
            } finally {
                this.g.moveToNext();
                if (this.g.isAfterLast()) {
                    this.g.close();
                }
            }
            return eNewInstance;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public static <T> long count(Class<?> cls) {
        return count(cls, null, null, null, null, null);
    }

    public static <T> int deleteAll(Class<T> cls) {
        return deleteAll(cls, null, new String[0]);
    }

    public static <T> int deleteInTx(T... tArr) {
        return deleteInTx(Arrays.asList(tArr));
    }

    public static void executeQuery(String str, String... strArr) {
        getSugarDataBase().execSQL(str, strArr);
    }

    public static <T> List<T> find(Class<T> cls, String str, String... strArr) {
        return find(cls, str, strArr, null, null, null);
    }

    public static <T> Iterator<T> findAll(Class<T> cls) {
        return findAsIterator(cls, null, null, null, null, null);
    }

    public static <T> Iterator<T> findAsIterator(Class<T> cls, String str, String... strArr) {
        return findAsIterator(cls, str, strArr, null, null, null);
    }

    public static <T> T findById(Class<T> cls, Long l) {
        List listFind = find(cls, "id=?", new String[]{String.valueOf(l)}, null, null, "1");
        if (listFind.isEmpty()) {
            return null;
        }
        return (T) listFind.get(0);
    }

    public static <T> List<T> findWithQuery(Class<T> cls, String str, String... strArr) {
        return getEntitiesFromCursor(getSugarDataBase().rawQuery(str, strArr), cls);
    }

    public static <T> Iterator<T> findWithQueryAsIterator(Class<T> cls, String str, String... strArr) {
        return new a(cls, getSugarDataBase().rawQuery(str, strArr));
    }

    public static <T> T first(Class<T> cls) {
        List listFindWithQuery = findWithQuery(cls, "SELECT * FROM " + NamingHelper.a(cls) + " ORDER BY ID ASC LIMIT 1", new String[0]);
        if (listFindWithQuery.isEmpty()) {
            return null;
        }
        return (T) listFindWithQuery.get(0);
    }

    public static <T> Cursor getCursor(Class<T> cls, String str, String[] strArr, String str2, String str3, String str4) {
        return new SugarCursor(getSugarDataBase().query(NamingHelper.a(cls), null, str, strArr, str2, null, str3, str4));
    }

    public static <T> List<T> getEntitiesFromCursor(Cursor cursor, Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            try {
                try {
                    T tNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    inflate(cursor, tNewInstance, SugarContext.c().b());
                    arrayList.add(tNewInstance);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } catch (Throwable th) {
                cursor.close();
                throw th;
            }
        }
        cursor.close();
        return arrayList;
    }

    private static SQLiteDatabase getSugarDataBase() {
        return SugarContext.c().d().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void inflate(Cursor cursor, Object obj, Map<Object, Long> map) {
        List<Field> listF = ReflectionUtil.f(obj.getClass());
        if (!map.containsKey(obj)) {
            map.put(obj, Long.valueOf(cursor.getLong(cursor.getColumnIndex("ID"))));
        }
        for (Field field : listF) {
            field.setAccessible(true);
            Class<?> type = field.getType();
            if (isSugarEntity(type)) {
                try {
                    long j = cursor.getLong(cursor.getColumnIndex(NamingHelper.b(field)));
                    field.set(obj, j > 0 ? findById(type, Long.valueOf(j)) : null);
                } catch (IllegalAccessException e2) {
                    e2.printStackTrace();
                }
            } else {
                ReflectionUtil.h(cursor, field, obj);
            }
        }
    }

    public static boolean isSugarEntity(Class<?> cls) {
        return cls.isAnnotationPresent(Table.class) || SugarRecord.class.isAssignableFrom(cls);
    }

    public static <T> T last(Class<T> cls) {
        List listFindWithQuery = findWithQuery(cls, "SELECT * FROM " + NamingHelper.a(cls) + " ORDER BY ID DESC LIMIT 1", new String[0]);
        if (listFindWithQuery.isEmpty()) {
            return null;
        }
        return (T) listFindWithQuery.get(0);
    }

    public static <T> List<T> listAll(Class<T> cls) {
        return find(cls, null, null, null, null, null);
    }

    public static long save(Object obj) {
        return save(getSugarDataBase(), obj);
    }

    public static <T> void saveInTx(T... tArr) {
        saveInTx(Arrays.asList(tArr));
    }

    public static long update(Object obj) {
        return update(getSugarDataBase(), obj);
    }

    public static <T> void updateInTx(T... tArr) {
        updateInTx(Arrays.asList(tArr));
    }

    public boolean delete() {
        Long id = getId();
        Class<?> cls = getClass();
        if (id == null || id.longValue() <= 0) {
            Log.i(SUGAR, "Cannot delete object: " + cls.getSimpleName() + " - object has not been saved");
            return false;
        }
        Log.i(SUGAR, cls.getSimpleName() + " deleted : " + id);
        return getSugarDataBase().delete(NamingHelper.a(cls), "Id=?", new String[]{id.toString()}) == 1;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public static <T> long count(Class<?> cls, String str, String[] strArr) {
        return count(cls, str, strArr, null, null, null);
    }

    public static <T> int deleteAll(Class<T> cls, String str, String... strArr) {
        return getSugarDataBase().delete(NamingHelper.a(cls), str, strArr);
    }

    public static <T> int deleteInTx(Collection<T> collection) {
        SQLiteDatabase sugarDataBase = getSugarDataBase();
        try {
            sugarDataBase.beginTransaction();
            sugarDataBase.setLockingEnabled(false);
            Iterator<T> it = collection.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (delete(it.next())) {
                    i++;
                }
            }
            sugarDataBase.setTransactionSuccessful();
            return i;
        } catch (Exception e2) {
            Log.i(SUGAR, "Error in deleting in transaction " + e2.getMessage());
            return 0;
        } finally {
            sugarDataBase.endTransaction();
            sugarDataBase.setLockingEnabled(true);
        }
    }

    public static <T> List<T> find(Class<T> cls, String str, String[] strArr, String str2, String str3, String str4) {
        return getEntitiesFromCursor(getSugarDataBase().query(NamingHelper.a(cls), null, str, strArr, str2, null, str3, str4), cls);
    }

    public static <T> Iterator<T> findAsIterator(Class<T> cls, String str, String[] strArr, String str2, String str3, String str4) {
        return new a(cls, getSugarDataBase().query(NamingHelper.a(cls), null, str, strArr, str2, null, str3, str4));
    }

    public static <T> List<T> listAll(Class<T> cls, String str) {
        return find(cls, null, null, null, str, null);
    }

    static long save(SQLiteDatabase sQLiteDatabase, Object obj) {
        Map<Object, Long> mapB = SugarContext.c().b();
        List<Field> listF = ReflectionUtil.f(obj.getClass());
        ContentValues contentValues = new ContentValues(listF.size());
        Field field = null;
        for (Field field2 : listF) {
            ReflectionUtil.a(contentValues, field2, obj, mapB);
            if (field2.getName().equals("id")) {
                field = field2;
            }
        }
        if (isSugarEntity(obj.getClass()) && mapB.containsKey(obj)) {
            contentValues.put("id", mapB.get(obj));
        }
        long jInsertWithOnConflict = sQLiteDatabase.insertWithOnConflict(NamingHelper.a(obj.getClass()), null, contentValues, 5);
        if (obj.getClass().isAnnotationPresent(Table.class)) {
            if (field != null) {
                field.setAccessible(true);
                try {
                    field.set(obj, new Long(jInsertWithOnConflict));
                } catch (IllegalAccessException e2) {
                    e2.printStackTrace();
                }
            } else {
                mapB.put(obj, Long.valueOf(jInsertWithOnConflict));
            }
        } else if (SugarRecord.class.isAssignableFrom(obj.getClass())) {
            ((SugarRecord) obj).setId(Long.valueOf(jInsertWithOnConflict));
        }
        Log.i(SUGAR, obj.getClass().getSimpleName() + " saved : " + jInsertWithOnConflict);
        return jInsertWithOnConflict;
    }

    public static <T> void saveInTx(Collection<T> collection) {
        SQLiteDatabase sugarDataBase = getSugarDataBase();
        try {
            try {
                sugarDataBase.beginTransaction();
                sugarDataBase.setLockingEnabled(false);
                Iterator<T> it = collection.iterator();
                while (it.hasNext()) {
                    save(it.next());
                }
                sugarDataBase.setTransactionSuccessful();
            } catch (Exception e2) {
                Log.i(SUGAR, "Error in saving in transaction " + e2.getMessage());
            }
        } finally {
            sugarDataBase.endTransaction();
            sugarDataBase.setLockingEnabled(true);
        }
    }

    static long update(SQLiteDatabase sQLiteDatabase, Object obj) {
        Map<Object, Long> mapB = SugarContext.c().b();
        List<Field> listF = ReflectionUtil.f(obj.getClass());
        ContentValues contentValues = new ContentValues(listF.size());
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        for (Field field : listF) {
            if (field.isAnnotationPresent(Unique.class)) {
                try {
                    field.setAccessible(true);
                    String strB = NamingHelper.b(field);
                    Object obj2 = field.get(obj);
                    sb.append(strB);
                    sb.append(" = ?");
                    arrayList.add(String.valueOf(obj2));
                } catch (IllegalAccessException e2) {
                    e2.printStackTrace();
                }
            } else if (!field.getName().equals("id")) {
                ReflectionUtil.a(contentValues, field, obj, mapB);
            }
        }
        long jUpdate = sQLiteDatabase.update(NamingHelper.a(obj.getClass()), contentValues, sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
        return jUpdate == 0 ? save(sQLiteDatabase, obj) : jUpdate;
    }

    public static <T> void updateInTx(Collection<T> collection) {
        SQLiteDatabase sugarDataBase = getSugarDataBase();
        try {
            try {
                sugarDataBase.beginTransaction();
                sugarDataBase.setLockingEnabled(false);
                Iterator<T> it = collection.iterator();
                while (it.hasNext()) {
                    update(it.next());
                }
                sugarDataBase.setTransactionSuccessful();
            } catch (Exception e2) {
                Log.i(SUGAR, "Error in saving in transaction " + e2.getMessage());
            }
        } finally {
            sugarDataBase.endTransaction();
            sugarDataBase.setLockingEnabled(true);
        }
    }

    public static <T> long count(Class<?> cls, String str, String[] strArr, String str2, String str3, String str4) {
        try {
            SQLiteStatement sQLiteStatementCompileStatement = getSugarDataBase().compileStatement("SELECT count(*) FROM " + NamingHelper.a(cls) + (TextUtils.isEmpty(str) ? BuildConfig.FLAVOR : " where " + str));
            if (strArr != null) {
                for (int length = strArr.length; length != 0; length--) {
                    sQLiteStatementCompileStatement.bindString(length, strArr[length - 1]);
                }
            }
            try {
                return sQLiteStatementCompileStatement.simpleQueryForLong();
            } finally {
                sQLiteStatementCompileStatement.close();
            }
        } catch (SQLiteException e2) {
            e2.printStackTrace();
            return -1L;
        }
    }

    public static <T> T findById(Class<T> cls, Integer num) {
        return (T) findById(cls, Long.valueOf(num.intValue()));
    }

    public static <T> List<T> findById(Class<T> cls, String[] strArr) {
        return find(cls, "id IN (" + QueryBuilder.a(strArr.length) + ")", strArr);
    }

    public static boolean delete(Object obj) {
        Class<?> cls = obj.getClass();
        if (cls.isAnnotationPresent(Table.class)) {
            try {
                Field declaredField = cls.getDeclaredField("id");
                boolean z = true;
                declaredField.setAccessible(true);
                Long l = (Long) declaredField.get(obj);
                if (l != null && l.longValue() > 0) {
                    if (getSugarDataBase().delete(NamingHelper.a(cls), "Id=?", new String[]{l.toString()}) != 1) {
                        z = false;
                    }
                    Log.i(SUGAR, cls.getSimpleName() + " deleted : " + l);
                    return z;
                }
                Log.i(SUGAR, "Cannot delete object: " + obj.getClass().getSimpleName() + " - object has not been saved");
                return false;
            } catch (IllegalAccessException unused) {
                Log.i(SUGAR, "Cannot delete object: " + obj.getClass().getSimpleName() + " - can't access id");
                return false;
            } catch (NoSuchFieldException unused2) {
                Log.i(SUGAR, "Cannot delete object: " + obj.getClass().getSimpleName() + " - annotated object has no id");
                return false;
            }
        }
        if (SugarRecord.class.isAssignableFrom(cls)) {
            return ((SugarRecord) obj).delete();
        }
        Log.i(SUGAR, "Cannot delete object: " + obj.getClass().getSimpleName() + " - not persisted");
        return false;
    }

    void inflate(Cursor cursor) {
        inflate(cursor, this, SugarContext.c().b());
    }

    public long save() {
        return save(getSugarDataBase(), this);
    }

    public long update() {
        return update(getSugarDataBase(), this);
    }
}
