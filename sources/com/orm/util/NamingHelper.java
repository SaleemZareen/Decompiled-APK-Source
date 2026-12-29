package com.orm.util;

import com.orm.dsl.Column;
import com.orm.dsl.Table;
import java.lang.reflect.Field;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public class NamingHelper {
    public static String a(Class<?> cls) {
        if (!cls.isAnnotationPresent(Table.class)) {
            return c(cls.getSimpleName());
        }
        Table table = (Table) cls.getAnnotation(Table.class);
        return BuildConfig.FLAVOR.equals(table.name()) ? c(cls.getSimpleName()) : table.name();
    }

    public static String b(Field field) {
        return field.isAnnotationPresent(Column.class) ? ((Column) field.getAnnotation(Column.class)).name() : c(field.getName());
    }

    public static String c(String str) {
        if (str.equalsIgnoreCase("_id")) {
            return "_id";
        }
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        int i = 0;
        while (i < charArray.length) {
            char c2 = i > 0 ? charArray[i - 1] : (char) 0;
            char c3 = charArray[i];
            char c4 = i < charArray.length - 1 ? charArray[i + 1] : (char) 0;
            if ((i == 0) || Character.isLowerCase(c3) || Character.isDigit(c3)) {
                sb.append(Character.toUpperCase(c3));
            } else if (Character.isUpperCase(c3)) {
                if (!Character.isLetterOrDigit(c2)) {
                    sb.append(c3);
                } else if (Character.isLowerCase(c2)) {
                    sb.append('_');
                    sb.append(c3);
                } else if (c4 <= 0 || !Character.isLowerCase(c4)) {
                    sb.append(c3);
                } else {
                    sb.append('_');
                    sb.append(c3);
                }
            }
            i++;
        }
        return sb.toString();
    }
}
