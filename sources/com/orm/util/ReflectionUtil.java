package com.orm.util;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.util.Log;
import com.orm.SugarRecord;
import com.orm.dsl.Ignore;
import com.orm.dsl.Table;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public class ReflectionUtil {
    public static void a(ContentValues contentValues, Field field, Object obj, Map<Object, Long> map) {
        field.setAccessible(true);
        Class<?> type = field.getType();
        try {
            String strB = NamingHelper.b(field);
            Object obj2 = field.get(obj);
            if (type.isAnnotationPresent(Table.class)) {
                try {
                    Field declaredField = type.getDeclaredField("id");
                    declaredField.setAccessible(true);
                    contentValues.put(strB, declaredField != null ? String.valueOf(declaredField.get(obj2)) : "0");
                    return;
                } catch (NoSuchFieldException unused) {
                    if (map.containsKey(obj2)) {
                        contentValues.put(strB, map.get(obj2));
                        return;
                    }
                    return;
                }
            }
            if (SugarRecord.class.isAssignableFrom(type)) {
                contentValues.put(strB, obj2 != null ? String.valueOf(((SugarRecord) obj2).getId()) : "0");
                return;
            }
            if (!type.equals(Short.class) && !type.equals(Short.TYPE)) {
                if (!type.equals(Integer.class) && !type.equals(Integer.TYPE)) {
                    if (!type.equals(Long.class) && !type.equals(Long.TYPE)) {
                        if (!type.equals(Float.class) && !type.equals(Float.TYPE)) {
                            if (!type.equals(Double.class) && !type.equals(Double.TYPE)) {
                                if (!type.equals(Boolean.class) && !type.equals(Boolean.TYPE)) {
                                    if (type.equals(BigDecimal.class)) {
                                        try {
                                            contentValues.put(strB, field.get(obj).toString());
                                            return;
                                        } catch (NullPointerException unused2) {
                                            contentValues.putNull(strB);
                                            return;
                                        }
                                    }
                                    if (Timestamp.class.equals(type)) {
                                        try {
                                            contentValues.put(strB, Long.valueOf(((Timestamp) field.get(obj)).getTime()));
                                            return;
                                        } catch (NullPointerException unused3) {
                                            contentValues.put(strB, (Long) null);
                                            return;
                                        }
                                    }
                                    if (Date.class.equals(type)) {
                                        try {
                                            contentValues.put(strB, Long.valueOf(((Date) field.get(obj)).getTime()));
                                            return;
                                        } catch (NullPointerException unused4) {
                                            contentValues.put(strB, (Long) null);
                                            return;
                                        }
                                    }
                                    if (Calendar.class.equals(type)) {
                                        try {
                                            contentValues.put(strB, Long.valueOf(((Calendar) field.get(obj)).getTimeInMillis()));
                                            return;
                                        } catch (NullPointerException unused5) {
                                            contentValues.put(strB, (Long) null);
                                            return;
                                        }
                                    } else {
                                        if (type.equals(byte[].class)) {
                                            if (obj2 == null) {
                                                contentValues.put(strB, BuildConfig.FLAVOR.getBytes());
                                                return;
                                            } else {
                                                contentValues.put(strB, (byte[]) obj2);
                                                return;
                                            }
                                        }
                                        if (obj2 == null) {
                                            contentValues.putNull(strB);
                                            return;
                                        } else if (type.isEnum()) {
                                            contentValues.put(strB, ((Enum) obj2).name());
                                            return;
                                        } else {
                                            contentValues.put(strB, String.valueOf(obj2));
                                            return;
                                        }
                                    }
                                }
                                contentValues.put(strB, (Boolean) obj2);
                                return;
                            }
                            contentValues.put(strB, (Double) obj2);
                            return;
                        }
                        contentValues.put(strB, (Float) obj2);
                        return;
                    }
                    contentValues.put(strB, (Long) obj2);
                    return;
                }
                contentValues.put(strB, (Integer) obj2);
                return;
            }
            contentValues.put(strB, (Short) obj2);
            return;
        } catch (IllegalAccessException e2) {
            Log.e(SugarRecord.SUGAR, e2.getMessage());
        }
        Log.e(SugarRecord.SUGAR, e2.getMessage());
    }

    private static List<String> b(Context context) throws PackageManager.NameNotFoundException, IOException {
        String strD = ManifestHelper.d(context);
        ArrayList arrayList = new ArrayList();
        try {
            for (String str : MultiDexHelper.a(context)) {
                if (str.startsWith(strD)) {
                    arrayList.add(str);
                }
            }
        } catch (NullPointerException unused) {
            Enumeration<URL> resources = Thread.currentThread().getContextClassLoader().getResources(BuildConfig.FLAVOR);
            while (resources.hasMoreElements()) {
                ArrayList<String> arrayList2 = new ArrayList();
                String file = resources.nextElement().getFile();
                if (file.contains("bin") || file.contains("classes") || file.contains("retrolambda")) {
                    for (File file2 : new File(file).listFiles()) {
                        g(file2, arrayList2, BuildConfig.FLAVOR);
                    }
                    for (String str2 : arrayList2) {
                        if (str2.startsWith(strD)) {
                            arrayList.add(str2);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private static List<Field> c(List<Field> list, Class<?> cls) {
        Collections.addAll(list, cls.getDeclaredFields());
        return cls.getSuperclass() != null ? c(list, cls.getSuperclass()) : list;
    }

    private static Class d(String str, Context context) {
        String message;
        Class<?> cls;
        try {
            cls = Class.forName(str, true, context.getClass().getClassLoader());
        } catch (Throwable th) {
            if (th.getMessage() == null) {
                message = "getDomainClass " + str + " error";
            } else {
                message = th.getMessage();
            }
            Log.e(SugarRecord.SUGAR, message);
            cls = null;
        }
        if (cls == null || (((!SugarRecord.class.isAssignableFrom(cls) || SugarRecord.class.equals(cls)) && !cls.isAnnotationPresent(Table.class)) || Modifier.isAbstract(cls.getModifiers()))) {
            return null;
        }
        Log.i(SugarRecord.SUGAR, "domain class : " + cls.getSimpleName());
        return cls;
    }

    public static List<Class> e(Context context) {
        ArrayList arrayList = new ArrayList();
        try {
            Iterator<String> it = b(context).iterator();
            while (it.hasNext()) {
                Class clsD = d(it.next(), context);
                if (clsD != null) {
                    arrayList.add(clsD);
                }
            }
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e(SugarRecord.SUGAR, e2.getMessage());
        } catch (IOException e3) {
            Log.e(SugarRecord.SUGAR, e3.getMessage());
        }
        return arrayList;
    }

    public static List<Field> f(Class cls) {
        List<Field> listA = SugarConfig.a(cls);
        if (listA != null) {
            return listA;
        }
        Log.d(SugarRecord.SUGAR, "Fetching properties");
        ArrayList<Field> arrayList = new ArrayList();
        c(arrayList, cls);
        ArrayList arrayList2 = new ArrayList();
        for (Field field : arrayList) {
            if (!field.isAnnotationPresent(Ignore.class) && !Modifier.isStatic(field.getModifiers()) && !Modifier.isTransient(field.getModifiers())) {
                arrayList2.add(field);
            }
        }
        SugarConfig.b(cls, arrayList2);
        return arrayList2;
    }

    private static void g(File file, List<String> list, String str) {
        if (!file.isDirectory()) {
            String name = file.getName();
            if (name.endsWith(".class")) {
                name = name.substring(0, name.length() - 6);
            }
            if (BuildConfig.FLAVOR.equals(str)) {
                list.add(name);
                return;
            }
            list.add(str + "." + name);
            return;
        }
        for (File file2 : file.listFiles()) {
            if (BuildConfig.FLAVOR.equals(str)) {
                g(file2, list, file.getName());
            } else {
                g(file2, list, str + "." + file.getName());
            }
        }
    }

    public static void h(Cursor cursor, Field field, Object obj) {
        field.setAccessible(true);
        try {
            Class<?> type = field.getType();
            String strB = NamingHelper.b(field);
            int columnIndex = cursor.getColumnIndex(strB);
            if (columnIndex < 0) {
                Log.e("SUGAR", "Invalid colName, you should upgrade database");
                return;
            }
            if (cursor.isNull(columnIndex)) {
                return;
            }
            if (strB.equalsIgnoreCase("id")) {
                field.set(obj, Long.valueOf(cursor.getLong(columnIndex)));
                return;
            }
            if (!type.equals(Long.TYPE) && !type.equals(Long.class)) {
                Object bigDecimal = null;
                if (type.equals(String.class)) {
                    String string = cursor.getString(columnIndex);
                    if (string == null || !string.equals("null")) {
                        bigDecimal = string;
                    }
                    field.set(obj, bigDecimal);
                    return;
                }
                if (!type.equals(Double.TYPE) && !type.equals(Double.class)) {
                    if (!type.equals(Boolean.TYPE) && !type.equals(Boolean.class)) {
                        if (!type.equals(Integer.TYPE) && !type.equals(Integer.class)) {
                            if (!type.equals(Float.TYPE) && !type.equals(Float.class)) {
                                if (!type.equals(Short.TYPE) && !type.equals(Short.class)) {
                                    if (type.equals(BigDecimal.class)) {
                                        String string2 = cursor.getString(columnIndex);
                                        if (string2 == null || !string2.equals("null")) {
                                            bigDecimal = new BigDecimal(string2);
                                        }
                                        field.set(obj, bigDecimal);
                                        return;
                                    }
                                    if (type.equals(Timestamp.class)) {
                                        field.set(obj, new Timestamp(cursor.getLong(columnIndex)));
                                        return;
                                    }
                                    if (type.equals(Date.class)) {
                                        field.set(obj, new Date(cursor.getLong(columnIndex)));
                                        return;
                                    }
                                    if (type.equals(Calendar.class)) {
                                        long j = cursor.getLong(columnIndex);
                                        Calendar calendar = Calendar.getInstance();
                                        calendar.setTimeInMillis(j);
                                        field.set(obj, calendar);
                                        return;
                                    }
                                    if (type.equals(byte[].class)) {
                                        if (cursor.getBlob(columnIndex) == null) {
                                            field.set(obj, BuildConfig.FLAVOR.getBytes());
                                            return;
                                        } else {
                                            field.set(obj, cursor.getBlob(columnIndex));
                                            return;
                                        }
                                    }
                                    if (!Enum.class.isAssignableFrom(type)) {
                                        Log.e(SugarRecord.SUGAR, "Class cannot be read from Sqlite3 database. Please check the type of field " + field.getName() + "(" + field.getType().getName() + ")");
                                        return;
                                    }
                                    try {
                                        field.set(obj, field.getType().getMethod("valueOf", String.class).invoke(field.getType(), cursor.getString(columnIndex)));
                                        return;
                                    } catch (Exception unused) {
                                        Log.e(SugarRecord.SUGAR, "Enum cannot be read from Sqlite3 database. Please check the type of field " + field.getName());
                                        return;
                                    }
                                }
                                field.set(obj, Short.valueOf(cursor.getShort(columnIndex)));
                                return;
                            }
                            field.set(obj, Float.valueOf(cursor.getFloat(columnIndex)));
                            return;
                        }
                        field.set(obj, Integer.valueOf(cursor.getInt(columnIndex)));
                        return;
                    }
                    field.set(obj, Boolean.valueOf(cursor.getString(columnIndex).equals("1")));
                    return;
                }
                field.set(obj, Double.valueOf(cursor.getDouble(columnIndex)));
                return;
            }
            field.set(obj, Long.valueOf(cursor.getLong(columnIndex)));
        } catch (IllegalAccessException e2) {
            Log.e("field set error", e2.getMessage());
        } catch (IllegalArgumentException e3) {
            Log.e("field set error", e3.getMessage());
        }
    }
}
