package com.orm;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.orm.dsl.Column;
import com.orm.dsl.MultiUnique;
import com.orm.dsl.NotNull;
import com.orm.dsl.Unique;
import com.orm.util.MigrationFileParser;
import com.orm.util.NamingHelper;
import com.orm.util.NumberComparator;
import com.orm.util.QueryBuilder;
import com.orm.util.ReflectionUtil;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class SchemaGenerator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f11283a;

    public SchemaGenerator(Context context) {
        this.f11283a = context;
    }

    private void a(Class<?> cls, SQLiteDatabase sQLiteDatabase) {
        List<Field> listF = ReflectionUtil.f(cls);
        String strA = NamingHelper.a(cls);
        ArrayList<String> arrayListH = h(sQLiteDatabase, strA);
        ArrayList<String> arrayList = new ArrayList();
        for (Field field : listF) {
            String strB = NamingHelper.b(field);
            String strB2 = QueryBuilder.b(field.getType());
            if (field.isAnnotationPresent(Column.class)) {
                strB = ((Column) field.getAnnotation(Column.class)).name();
            }
            if (!arrayListH.contains(strB)) {
                StringBuilder sb = new StringBuilder("ALTER TABLE ");
                sb.append(strA);
                sb.append(" ADD COLUMN ");
                sb.append(strB);
                sb.append(" ");
                sb.append(strB2);
                if (field.isAnnotationPresent(NotNull.class)) {
                    if (strB2.endsWith(" NULL")) {
                        sb.delete(sb.length() - 5, sb.length());
                    }
                    sb.append(" NOT NULL");
                }
                arrayList.add(sb.toString());
            }
        }
        for (String str : arrayList) {
            Log.i(SugarRecord.SUGAR, str);
            sQLiteDatabase.execSQL(str);
        }
    }

    private void c(Class<?> cls, SQLiteDatabase sQLiteDatabase) {
        String strD = d(cls);
        if (strD.isEmpty()) {
            return;
        }
        try {
            sQLiteDatabase.execSQL(strD);
        } catch (SQLException e2) {
            e2.printStackTrace();
        }
    }

    private void f(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f11283a.getAssets().open("sugar_upgrades/" + str)));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                } else {
                    sb.append(line);
                }
            }
            for (String str2 : new MigrationFileParser(sb.toString()).a()) {
                Log.i("Sugar script", str2);
                if (!str2.isEmpty()) {
                    sQLiteDatabase.execSQL(str2);
                }
            }
        } catch (IOException e2) {
            Log.e(SugarRecord.SUGAR, e2.getMessage());
        }
        Log.i(SugarRecord.SUGAR, "Script executed");
    }

    private boolean g(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        boolean z = false;
        try {
            List<String> listAsList = Arrays.asList(this.f11283a.getAssets().list("sugar_upgrades"));
            Collections.sort(listAsList, new NumberComparator());
            for (String str : listAsList) {
                Log.i(SugarRecord.SUGAR, "filename : " + str);
                try {
                    int iIntValue = Integer.valueOf(str.replace(".sql", BuildConfig.FLAVOR)).intValue();
                    if (iIntValue > i && iIntValue <= i2) {
                        f(sQLiteDatabase, str);
                        z = true;
                    }
                } catch (NumberFormatException unused) {
                    Log.i(SugarRecord.SUGAR, "not a sugar script. ignored." + str);
                }
            }
        } catch (IOException e2) {
            Log.e(SugarRecord.SUGAR, e2.getMessage());
        }
        return z;
    }

    private ArrayList<String> h(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorQuery = sQLiteDatabase.query(str, null, null, null, null, null, null);
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i = 0; i < cursorQuery.getColumnCount(); i++) {
            arrayList.add(cursorQuery.getColumnName(i));
        }
        cursorQuery.close();
        return arrayList;
    }

    public void b(SQLiteDatabase sQLiteDatabase) {
        Iterator<Class> it = ReflectionUtil.e(this.f11283a).iterator();
        while (it.hasNext()) {
            c(it.next(), sQLiteDatabase);
        }
    }

    protected String d(Class<?> cls) {
        Log.i(SugarRecord.SUGAR, "Create table if not exists");
        List<Field> listF = ReflectionUtil.f(cls);
        String strA = NamingHelper.a(cls);
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS ");
        sb.append(strA);
        sb.append(" ( ID INTEGER PRIMARY KEY AUTOINCREMENT ");
        for (Field field : listF) {
            String strB = NamingHelper.b(field);
            String strB2 = QueryBuilder.b(field.getType());
            if (strB2 != null && !strB.equalsIgnoreCase("Id")) {
                if (field.isAnnotationPresent(Column.class)) {
                    Column column = (Column) field.getAnnotation(Column.class);
                    String strName = column.name();
                    sb.append(", ");
                    sb.append(strName);
                    sb.append(" ");
                    sb.append(strB2);
                    if (column.notNull()) {
                        if (strB2.endsWith(" NULL")) {
                            sb.delete(sb.length() - 5, sb.length());
                        }
                        sb.append(" NOT NULL");
                    }
                    if (column.unique()) {
                        sb.append(" UNIQUE");
                    }
                } else {
                    sb.append(", ");
                    sb.append(strB);
                    sb.append(" ");
                    sb.append(strB2);
                    if (field.isAnnotationPresent(NotNull.class)) {
                        if (strB2.endsWith(" NULL")) {
                            sb.delete(sb.length() - 5, sb.length());
                        }
                        sb.append(" NOT NULL");
                    }
                    if (field.isAnnotationPresent(Unique.class)) {
                        sb.append(" UNIQUE");
                    }
                }
            }
        }
        if (cls.isAnnotationPresent(MultiUnique.class)) {
            String strValue = ((MultiUnique) cls.getAnnotation(MultiUnique.class)).value();
            sb.append(", UNIQUE(");
            String[] strArrSplit = strValue.split(",");
            for (int i = 0; i < strArrSplit.length; i++) {
                sb.append(NamingHelper.c(strArrSplit[i]));
                if (i < strArrSplit.length - 1) {
                    sb.append(",");
                }
            }
            sb.append(") ON CONFLICT REPLACE");
        }
        sb.append(" ) ");
        Log.i(SugarRecord.SUGAR, "Creating table " + strA);
        return sb.toString();
    }

    public void e(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        for (Class cls : ReflectionUtil.e(this.f11283a)) {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery(String.format("select count(*) from sqlite_master where type='table' and name='%s';", NamingHelper.a(cls)), null);
            if (cursorRawQuery.moveToFirst() && cursorRawQuery.getInt(0) == 0) {
                c(cls, sQLiteDatabase);
            } else {
                a(cls, sQLiteDatabase);
            }
        }
        g(sQLiteDatabase, i, i2);
    }
}
